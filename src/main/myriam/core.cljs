(ns myriam.core
  (:require [reagent.dom.client :as rdom]
            [re-frame.core :as rf]
            [myriam.events :as events]
            [myriam.subs]
            [myriam.views :as views]))

(defonce root-container (atom nil))
(defonce hash-listener-installed? (atom false))

(def ^:private hash->tab
  {"#about"        :about
   "#projects"     :projects
   "#publications" :publications
   "#more"         :more})

(defn- parse-hash-tab []
  (get hash->tab (some-> js/window .-location .-hash .toLowerCase)))

(defn- on-hash-change [_]
  (let [tab (or (parse-hash-tab) :about)]
    (rf/dispatch [::events/sync-tab-from-hash tab])))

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
  (when-let [initial-tab (parse-hash-tab)]
    (rf/dispatch-sync [::events/sync-tab-from-hash initial-tab]))
  (install-hash-listener!)
  (mount-root!))
