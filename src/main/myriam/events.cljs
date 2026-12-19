(ns myriam.events
  (:require [re-frame.core :as rf]
            [myriam.db :as db]
            [myriam.data :as data]))

;; ============================================================================
;; Valid Keys & Helpers
;; ============================================================================

(def valid-tabs #{:about :projects :publications :more})
(def valid-langs #{:en :fr :de})
(def project-ids (mapv :id data/projects))
(def project-id-set (set project-ids))
(def pub-id-set (set (map :id data/publications)))

(def ^:private storage-key "myriam-site-nav-state-v1")

(defn- build-hash
  ([tab] (build-hash tab nil))
  ([tab item-id]
   (if (and item-id (#{:projects :publications} tab))
     (str "#" (name tab) "/" item-id)
     (str "#" (name tab)))))

(defn- persist-state! [db]
  (try
    (when (and js/window (.-sessionStorage js/window))
      (let [slides  (clj->js (or (:project-slide-index db) {}))
            payload #js {:lang              (name (or (:lang db) :en))
                         :activeProjectId   (:active-project-id db)
                         :activePubId       (:active-pub-id db)
                         :projectSlideIndex slides}
            json    (.stringify js/JSON payload)]
        (.setItem js/window.sessionStorage storage-key json)))
    (catch :default _ nil)))

(defn- parse-persisted [raw]
  (let [parsed (js->clj (.parse js/JSON raw) :keywordize-keys false)
        lang   (keyword (get parsed "lang"))
        pid    (get parsed "activeProjectId")
        pubid  (get parsed "activePubId")
        slides (get parsed "projectSlideIndex")]
    (cond-> {}
      (contains? valid-langs lang)   (assoc :lang lang)
      (contains? project-id-set pid) (assoc :active-project-id pid)
      (contains? pub-id-set pubid)   (assoc :active-pub-id pubid)
      (map? slides)                  (assoc :project-slide-index slides))))

(defn- load-persisted-state []
  (try
    (when (and js/window (.-sessionStorage js/window))
      (some-> (.getItem js/window.sessionStorage storage-key)
              parse-persisted))
    (catch :default _ nil)))

(defn- scroll-to-pub-el! [pub-id]
  (when (and pub-id js/document)
    (let [dom-id  (str "pub-" pub-id)
          opts    #js {:behavior "smooth" :block "center"}
          attempt (fn attempt [tries-left]
                    (if-let [el (.getElementById js/document dom-id)]
                      (.scrollIntoView el opts)
                      (when (pos? tries-left)
                        (js/setTimeout #(attempt (dec tries-left)) 40))))]
      (js/requestAnimationFrame #(attempt 10)))))

;; ============================================================================
;; Custom Effect Handlers
;; ============================================================================

(rf/reg-fx
 :dom/set-lang
 (fn [lang]
   (.setAttribute js/document.documentElement "lang" (name lang))))

(rf/reg-fx
 :dom/set-hash
 (fn [{:keys [tab item-id]}]
   (when (and js/window (.-location js/window))
     (let [target-hash (build-hash tab item-id)]
       (when (not= (.-hash js/window.location) target-hash)
         (set! (.-hash js/window.location) target-hash))))))

(rf/reg-fx
 :dom/scroll-top
 (fn [_]
   (when (and js/window (.-scrollTo js/window))
     (.scrollTo js/window 0 0))))

(rf/reg-fx
 :dom/scroll-to-pub
 (fn [pub-id]
   (scroll-to-pub-el! pub-id)))

(rf/reg-fx
 :storage/persist
 (fn [db]
   (persist-state! db)))

;; ============================================================================
;; Event Handlers
;; ============================================================================

(rf/reg-event-fx
 ::initialize-db
 (fn [_ _]
   (let [saved   (load-persisted-state)
         next-db (merge db/default-db saved)]
     {:db           next-db
      :dom/set-lang (:lang next-db)})))

(rf/reg-event-fx
 ::set-active-tab
 (fn [{:keys [db]} [_ tab]]
   (let [next-tab (if (contains? valid-tabs tab) tab :about)
         item-id  (case next-tab
                    :projects     (:active-project-id db)
                    :publications (:active-pub-id db)
                    nil)
         fx       {:db           (assoc db :active-tab next-tab)
                   :dom/set-hash {:tab next-tab :item-id item-id}}]
     (if (and (= next-tab :publications) (:active-pub-id db))
       (assoc fx :dom/scroll-to-pub (:active-pub-id db))
       (assoc fx :dom/scroll-top true)))))

(rf/reg-event-fx
 ::sync-route-from-hash
 (fn [{:keys [db]} [_ {:keys [tab item-id]}]]
   (let [next-tab (if (contains? valid-tabs tab) tab :about)
         next-db  (cond-> (assoc db :active-tab next-tab)
                    (and (= next-tab :projects)
                         (contains? project-id-set item-id))
                    (assoc :active-project-id item-id)
                    (and (= next-tab :publications)
                         (contains? pub-id-set item-id))
                    (assoc :active-pub-id item-id))]
     (cond-> {:db              next-db
              :storage/persist next-db}
       (and (= next-tab :publications) (:active-pub-id next-db))
       (assoc :dom/scroll-to-pub (:active-pub-id next-db))))))

(rf/reg-event-fx
 ::set-lang
 (fn [{:keys [db]} [_ lang]]
   (let [next-lang (if (contains? valid-langs lang) lang :en)
         next-db   (assoc db :lang next-lang)]
     {:db              next-db
      :dom/set-lang    next-lang
      :storage/persist next-db})))

(rf/reg-event-fx
 ::set-active-project
 (fn [{:keys [db]} [_ project-id]]
   (if (contains? project-id-set project-id)
     (let [next-db (assoc db :active-project-id project-id)]
       {:db              next-db
        :dom/set-hash    {:tab :projects :item-id project-id}
        :storage/persist next-db})
     {:db db})))

(rf/reg-event-fx
 ::step-project
 (fn [{:keys [db]} [_ delta]]
   (let [n       (count project-ids)
         cur-id  (:active-project-id db)
         match?  (fn [i] (when (= (nth project-ids i) cur-id) i))
         cur-idx (or (some match? (range n)) 0)
         nxt-id  (nth project-ids (mod (+ cur-idx delta) n))
         next-db (assoc db :active-project-id nxt-id)]
     {:db              next-db
      :dom/set-hash    {:tab :projects :item-id nxt-id}
      :storage/persist next-db})))

(rf/reg-event-fx
 ::set-project-slide
 (fn [{:keys [db]} [_ project-id slide-idx]]
   (let [next-db (assoc-in db [:project-slide-index project-id] slide-idx)]
     {:db              next-db
      :storage/persist next-db})))

(rf/reg-event-fx
 ::step-project-slide
 (fn [{:keys [db]} [_ project-id slide-count delta]]
   (let [cur-idx (get-in db [:project-slide-index project-id] 0)
         nxt-idx (mod (+ cur-idx delta) (max 1 slide-count))
         next-db (assoc-in db [:project-slide-index project-id] nxt-idx)]
     {:db              next-db
      :storage/persist next-db})))

(rf/reg-event-fx
 ::open-publication
 (fn [{:keys [db]} [_ pub-id]]
   (if (contains? pub-id-set pub-id)
     (let [next-db (assoc db
                          :active-tab    :publications
                          :active-pub-id pub-id)]
       {:db                next-db
        :dom/set-hash      {:tab :publications :item-id pub-id}
        :dom/scroll-to-pub pub-id
        :storage/persist   next-db})
     {:db db})))

(rf/reg-event-fx
 ::select-publication
 (fn [{:keys [db]} [_ pub-id]]
   (if (contains? pub-id-set pub-id)
     (let [next-db (assoc db :active-pub-id pub-id)]
       {:db              next-db
        :dom/set-hash    {:tab :publications :item-id pub-id}
        :storage/persist next-db})
     {:db db})))
