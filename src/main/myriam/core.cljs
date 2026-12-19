(ns myriam.core
  (:require [clojure.string :as str]
            [reagent.dom.client :as rdom]
            [re-frame.core :as rf]
            [myriam.events :as events]
            [myriam.subs]
            [myriam.views :as views]))

(defonce root-container (atom nil))
(defonce hash-listener-installed? (atom false))

(def ^:private hash->tab
  {"about"        :about
   "projects"     :projects
   "publications" :publications
   "more"         :more})

(defn- parse-hash-route []
  (when-let [raw (some-> js/window .-location .-hash)]
    (let [cleaned (str/replace raw #"^#+" "")]
      (when-not (str/blank? cleaned)
        (let [[tab-part item-part] (str/split cleaned #"/" 2)
              tab (get hash->tab (str/lower-case tab-part))]
          (when tab
            {:tab     tab
             :item-id (when-not (str/blank? item-part) item-part)}))))))

(defn- on-hash-change [_]
  (let [route (or (parse-hash-route) {:tab :about})]
    (rf/dispatch [::events/sync-route-from-hash route])))

(defn- install-hash-listener! []
  (when-not @hash-listener-installed?
    (reset! hash-listener-installed? true)
    (.addEventListener js/window "hashchange" on-hash-change)))

(defn mount-root! []
  (rf/clear-subscription-cache!)
  (when-let [el (.getElementById js/document "app")]
    (when-not @root-container
      (reset! root-container (rdom/create-root el)))
    (rdom/render @root-container [views/app-root])))

(defn ^:dev/after-load reload! []
  (mount-root!))

(defn init []
  (rf/dispatch-sync [::events/initialize-db])
  (when-let [initial-route (parse-hash-route)]
    (rf/dispatch-sync [::events/sync-route-from-hash initial-route]))
  (install-hash-listener!)
  (mount-root!))
