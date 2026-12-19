(ns myriam.db
  (:require [myriam.data :as data]))

(def default-db
  {:lang              :en
   :active-tab        :about
   :active-project-id "sustainability-discourses"
   :publications      data/publications})
