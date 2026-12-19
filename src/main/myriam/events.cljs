(ns myriam.events
  (:require [re-frame.core :as rf]
            [myriam.db :as db]))

;; ============================================================================
;; Valid Keys
;; ============================================================================

(def valid-tabs #{:about :projects :publications :more})
(def valid-langs #{:en :fr :de})

;; ============================================================================
;; Custom Effect Handlers
;; ============================================================================

(rf/reg-fx
 :dom/set-lang
 (fn [lang]
   (.setAttribute js/document.documentElement "lang" (name lang))))

(rf/reg-fx
 :dom/set-hash
 (fn [tab]
   (when (and js/window (.-location js/window))
     (let [target-hash (str "#" (name tab))]
       (when (not= (.-hash js/window.location) target-hash)
         (set! (.-hash js/window.location) target-hash))))))

(rf/reg-fx
 :dom/scroll-top
 (fn [_]
   (when (and js/window (.-scrollTo js/window))
     (.scrollTo js/window 0 0))))

;; ============================================================================
;; Event Handlers
;; ============================================================================

(rf/reg-event-db
 ::initialize-db
 (fn [_ _]
   db/default-db))

(rf/reg-event-fx
 ::set-active-tab
 (fn [{:keys [db]} [_ tab]]
   (let [next-tab (if (contains? valid-tabs tab) tab :about)]
     {:db             (assoc db :active-tab next-tab)
      :dom/set-hash   next-tab
      :dom/scroll-top true})))

(rf/reg-event-db
 ::sync-tab-from-hash
 (fn [db [_ tab]]
   (let [next-tab (if (contains? valid-tabs tab) tab :about)]
     (assoc db :active-tab next-tab))))

(rf/reg-event-fx
 ::set-lang
 (fn [{:keys [db]} [_ lang]]
   (let [next-lang (if (contains? valid-langs lang) lang :en)]
     {:db           (assoc db :lang next-lang)
      :dom/set-lang next-lang})))
