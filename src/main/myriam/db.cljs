(ns myriam.db
  (:require [myriam.data :as data]))

(def default-db
  {:lang                :en
   :active-tab          :about
   :active-project-id   "sustainability-discourses"
   :active-pub-id       nil
   :project-slide-index {}
   :publications        data/publications})
