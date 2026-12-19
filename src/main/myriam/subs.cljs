(ns myriam.subs
  (:require [re-frame.core :as rf]
            [myriam.data :as data]
            [myriam.i18n :as i18n]))

;; ============================================================================
;; Layer 2: Direct App-DB Extractors
;; ============================================================================

(rf/reg-sub ::lang (fn [db _] (:lang db)))
(rf/reg-sub ::active-tab (fn [db _] (:active-tab db)))
(rf/reg-sub ::active-project-id (fn [db _] (:active-project-id db)))
(rf/reg-sub ::active-pub-id (fn [db _] (:active-pub-id db)))
(rf/reg-sub ::publications (fn [db _] (:publications db)))

;; ============================================================================
;; Layer 3: Derived Signal-Graph Subscriptions
;; ============================================================================

(rf/reg-sub
 ::t
 :<- [::lang]
 (fn [lang _]
   (i18n/bundle lang)))

(rf/reg-sub
 ::publications-by-id
 :<- [::publications]
 (fn [pubs _]
   (into {} (map (juxt :id identity)) pubs)))

(rf/reg-sub
 ::timeline-projects
 :<- [::t]
 :<- [::publications-by-id]
 (fn [[t pubs-by-id] _]
   (let [min-year 2017
         total-months 120 ;; 10 full years: 01/2017 through 12/2026
         loc-items (get-in t [:projects :items])
         fmt-dur (get-in t [:projects :duration-fmt])]
     (mapv
      (fn [{:keys [id start-year start-month end-year
                   end-month outputs] :as proj}]
        (let [loc (get loc-items id)
              sm (or start-month 1)
              em (or end-month 12)
              start-idx (+ (* 12 (- start-year min-year)) (dec sm))
              end-idx (+ (* 12 (- end-year min-year)) (dec em))
              span-months (inc (- end-idx start-idx))
              start-pct (* 100.0 (/ start-idx total-months))
              width-pct (* 100.0 (/ span-months total-months))
              resolved-out (vec (keep #(get pubs-by-id %) outputs))]
          (assoc proj
                 :title (or (:title loc) (:title proj))
                 :host (or (:host loc) (:host proj))
                 :description (or (:description loc) (:description proj))
                 :link-label (or (:link-label loc) (:link-label proj))
                 :resolved-outputs resolved-out
                 :start-pct start-pct
                 :width-pct width-pct
                 :duration (when fmt-dur (fmt-dur span-months)))))
      data/projects))))

(rf/reg-sub
 ::active-project
 :<- [::timeline-projects]
 :<- [::active-project-id]
 (fn [[projects active-id] _]
   (or (some #(when (= (:id %) active-id) %) projects)
       (last projects))))

(rf/reg-sub
 ::grouped-publications
 :<- [::publications]
 :<- [::t]
 (fn [[pubs t] _]
   (let [group-labels (get-in t [:publications :groups])
         groups [{:key :peer-reviewed :label (:peer-reviewed group-labels)}
                 {:key :other :label (:other group-labels)}]]
     (keep (fn [{:keys [key] :as g}]
             (let [items (filterv #(= (:category %) key) pubs)]
               (when (seq items)
                 (assoc g :items items))))
           groups))))
