(ns myriam.components.publications
  (:require [clojure.string :as str]
            [re-frame.core :as rf]
            [myriam.components.icons :as icons]
            [myriam.events :as events]
            [myriam.subs :as subs]))

(def ^:private self-split-re
  #"(?:Myriam\s+Ph[aạ]m-Truffert|Ph[aạ]m-Truffert,?\s*M\.?|Truffert,?\s*M\.?)")

(def ^:private self-match-re
  #"Myriam\s+Ph[aạ]m-Truffert|Ph[aạ]m-Truffert,?\s*M\.?|Truffert,?\s*M\.?")

(defn- author-part-nodes [matches idx part]
  (cond-> []
    (not (empty? part)) (conj part)
    (< idx (count matches)) (conj [:span.author-self (nth matches idx)])))

(defn highlight-self-author
  "Renders an author string with Myriam's name subtly highlighted."
  [authors-str]
  (let [matches (vec (re-seq self-match-re authors-str))]
    (if (empty? matches)
      authors-str
      (let [parts (vec (str/split authors-str self-split-re -1))]
        (into [:span]
              (mapcat #(author-part-nodes matches %1 %2) (range) parts))))))

(defn pub-badge-info [{:keys [category bib-type]}]
  (cond
    (= category :peer-reviewed) ["Journal Article" "badge-type"]
    (= bib-type "phdthesis") ["Thesis" "badge-thesis"]
    :else ["Policy brief or report" "badge-report"]))

(defn- resource-badge-label [res-type]
  (case res-type
    :replication "Replication"
    :datablog "Datablog"
    :visual-synthesis "Visual Synthesis"
    :fr "Français"
    :de "Deutsch"
    "Resource"))

(defn- related-resource-item [{res-type :type :keys [label detail url]}]
  (let [kind-name (name (or res-type :resource))
        cls (str "pub-related-item pub-related-" kind-name)]
    [:a {:href url
         :target "_blank"
         :rel "noopener noreferrer"
         :class cls}
     [:span.pub-related-badge (resource-badge-label res-type)]
     [:span.pub-related-text
      [:span.pub-related-label label]
      (when-not (str/blank? detail)
        [:span.pub-related-detail detail])]
     [icons/icon-external]]))

(defn- venue-detail-text [volume number pages]
  (str (when volume (str " " volume))
       (when number (str "(" number ")"))
       (when pages (str ", " pages))))

(defn- pub-venue-block [{:keys [venue volume number pages]}]
  (when-not (str/blank? venue)
    [:p.pub-venue
     venue
     (when (or volume pages)
       [:span.pub-venue-detail (venue-detail-text volume number pages)])
     "."]))

(defn- pub-action-link [id doi url]
  (cond
    doi [:a.pub-action-link
         {:href (str "https://doi.org/" doi)
          :target "_blank"
          :rel "noopener noreferrer"
          :id (str "doi-link-" id)}
         [:span (str "DOI: " doi)]
         [icons/icon-external]]
    url [:a.pub-action-link
         {:href url
          :target "_blank"
          :rel "noopener noreferrer"
          :id (str "ext-link-" id)}
         [:span "Open Resource"]
         [icons/icon-external]]))

(defn- pub-footer [{:keys [id doi url topics] :as pub}]
  (let [[badge-label badge-cls] (pub-badge-info pub)]
    [:div.pub-footer
     [:span {:class (str "pub-badge " badge-cls)} badge-label]
     (for [topic topics]
       ^{:key topic}
       [:span.pub-badge topic])
     (pub-action-link id doi url)]))

(defn- pub-title-node [title url]
  [:h3.pub-title
   (if url
     [:a {:href url :target "_blank" :rel "noopener noreferrer"} title]
     title)])

(defn publication-item [{:keys [id index year title authors
                                related-resources] :as pub} active?]
  [:li {:id (str "pub-" id)
        :class (str "pub-item" (when active? " active-pub"))
        :on-click #(rf/dispatch [::events/select-publication id])}
   [:div.pub-meta-col
    [:span.pub-year year]
    (when index [:span.pub-index (str "#" index)])]
   [:div.pub-body
    [pub-title-node title (:url pub)]
    [:p.pub-authors [highlight-self-author authors]]
    [pub-venue-block pub]
    (when (seq related-resources)
      [:div.pub-related-list
       (for [res related-resources]
         ^{:key (:url res)}
         [related-resource-item res])])
    [pub-footer pub]]])

(defn- pub-group-block [{:keys [label items]} active-pub-id]
  [:div.pub-group
   [:h3.pub-group-heading
    [:span label]
    [:span (count items)]]
   [:ul.pub-list
    (for [pub items]
      ^{:key (:id pub)}
      [publication-item pub (= (:id pub) active-pub-id)])]])

(defn publications-tab []
  (let [all-pubs @(rf/subscribe [::subs/publications])
        grouped @(rf/subscribe [::subs/grouped-publications])
        active-pub-id @(rf/subscribe [::subs/active-pub-id])
        pub-t (:publications @(rf/subscribe [::subs/t]))]
    [:div.tab-panel {:id "panel-publications"
                     :role "tabpanel"
                     :aria-labelledby "tab-publications"}
     [:section.section-block {:id "publications"}
      [:div.container
       [:div.section-header
        [:div.section-title-group
         [:h2.section-title (:title pub-t)]]
        [:p.section-subtitle ((:subtitle pub-t) (count all-pubs))]]
       [:div
        (for [grp grouped]
          ^{:key (name (:key grp))}
          [pub-group-block grp active-pub-id])]]]]))
