(ns myriam.subs
  (:require [re-frame.core :as rf]
            [myriam.i18n :as i18n]))

;; ============================================================================
;; Layer 2: Direct App-DB Extractors
;; ============================================================================

(rf/reg-sub ::lang         (fn [db _] (:lang db)))
(rf/reg-sub ::active-tab   (fn [db _] (:active-tab db)))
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
 ::grouped-publications
 :<- [::publications]
 :<- [::t]
 (fn [[pubs t] _]
   (let [group-labels (get-in t [:publications :groups])
         groups [{:key :peer-reviewed :label (:peer-reviewed group-labels)}
                 {:key :other         :label (:other group-labels)}]]
     (keep (fn [{:keys [key] :as g}]
             (let [items (filterv #(= (:category %) key) pubs)]
               (when (seq items)
                 (assoc g :items items))))
           groups))))
