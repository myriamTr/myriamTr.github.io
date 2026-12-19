(ns myriam.components.icons)

(defn icon-mail []
  [:svg {:viewBox "0 0 24 24"
         :fill "none"
         :stroke "currentColor"
         :stroke-width "1.8"
         :aria-hidden "true"}
   [:rect {:x "3" :y "5" :width "18" :height "14" :rx "2"}]
   [:path {:d "m3 7 9 6 9-6"}]])

(defn icon-orcid []
  [:svg {:viewBox "0 0 24 24"
         :fill "none"
         :stroke "currentColor"
         :stroke-width "1.8"
         :aria-hidden "true"}
   [:circle {:cx "12" :cy "12" :r "9"}]
   [:path {:d "M9 9.5v6M9 7.2v.1M12 9.5h2.2a2.8 2.8 0 0 1 0 5.6H12v-5.6Z"}]])

(defn icon-github []
  [:svg {:viewBox "0 0 24 24"
         :fill "none"
         :stroke "currentColor"
         :stroke-width "1.8"
         :aria-hidden "true"}
   [:path {:d (str "M15 22v-4a4.8 4.8 0 0 0-1-3.5c3 0 6-2 6-5.5"
                   ".08-1.25-.27-2.48-1-3.5.28-1.15.28-2.35 0-3.5"
                   " 0 0-1 0-3 1.5-2.64-.5-5.36-.5-8 0C6 2 5 2 5 2"
                   "c-.3 1.15-.3 2.35 0 3.5A5.4 5.4 0 0 0 4 9"
                   "c0 3.5 3 5.5 6 5.5-.39.49-.68 1.05-.85 1.65"
                   "-.17.6-.22 1.23-.15 1.85v4")}]
   [:path {:d "M9 18c-4.51 2-5-2-7-2"}]])

(defn icon-scholar []
  [:svg {:viewBox "0 0 24 24"
         :fill "none"
         :stroke "currentColor"
         :stroke-width "1.8"
         :aria-hidden "true"}
   [:path {:d "M12 3 2 9l10 6 10-6-10-6Z"}]
   [:path {:d "M6 12.5V17c0 1.7 2.7 3 6 3s6-1.3 6-3v-4.5"}]])

(defn icon-external []
  [:svg {:width "12"
         :height "12"
         :viewBox "0 0 24 24"
         :fill "none"
         :stroke "currentColor"
         :stroke-width "2"
         :aria-hidden "true"}
   [:path {:d "M7 17 17 7"}]
   [:path {:d "M8 7h9v9"}]])

(defn icon-chevron-left []
  [:svg {:width "16"
         :height "16"
         :viewBox "0 0 24 24"
         :fill "none"
         :stroke "currentColor"
         :stroke-width "2"
         :stroke-linecap "round"
         :stroke-linejoin "round"
         :aria-hidden "true"}
   [:path {:d "m15 18-6-6 6-6"}]])

(defn icon-chevron-right []
  [:svg {:width "16"
         :height "16"
         :viewBox "0 0 24 24"
         :fill "none"
         :stroke "currentColor"
         :stroke-width "2"
         :stroke-linecap "round"
         :stroke-linejoin "round"
         :aria-hidden "true"}
   [:path {:d "m9 18 6-6-6-6"}]])

(defn icon-arrow-right []
  [:svg {:width "15"
         :height "15"
         :viewBox "0 0 24 24"
         :fill "none"
         :stroke "currentColor"
         :stroke-width "2"
         :stroke-linecap "round"
         :stroke-linejoin "round"
         :aria-hidden "true"}
   [:path {:d "M5 12h14"}]
   [:path {:d "m12 5 7 7-7 7"}]])

(defn- flag-en []
  [:svg.flag-svg {:viewBox "0 0 24 24" :aria-hidden "true"}
   [:rect {:width "24" :height "24" :fill "#012169"}]
   [:path {:d "M0 0L24 24M24 0L0 24" :stroke "#FFFFFF" :stroke-width "4.5"}]
   [:path {:d "M0 0L24 24M24 0L0 24" :stroke "#C8102E" :stroke-width "2.2"}]
   [:path {:d "M12 0V24M0 12H24" :stroke "#FFFFFF" :stroke-width "6.5"}]
   [:path {:d "M12 0V24M0 12H24" :stroke "#C8102E" :stroke-width "3.8"}]])

(defn- flag-fr []
  [:svg.flag-svg {:viewBox "0 0 24 24" :aria-hidden "true"}
   [:rect {:x "0" :y "0" :width "8" :height "24" :fill "#0055A4"}]
   [:rect {:x "8" :y "0" :width "8" :height "24" :fill "#FFFFFF"}]
   [:rect {:x "16" :y "0" :width "8" :height "24" :fill "#EF4135"}]])

(defn- flag-de []
  [:svg.flag-svg {:viewBox "0 0 24 24" :aria-hidden "true"}
   [:rect {:x "0" :y "0" :width "24" :height "8" :fill "#000000"}]
   [:rect {:x "0" :y "8" :width "24" :height "8" :fill "#DD0000"}]
   [:rect {:x "0" :y "16" :width "24" :height "8" :fill "#FFCE00"}]])

(defn flag-icon [code]
  (case code
    :en [flag-en]
    :fr [flag-fr]
    :de [flag-de]))
