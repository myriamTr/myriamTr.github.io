(ns myriam.components.projects
  (:require [clojure.string :as str]
            [re-frame.core :as rf]
            [myriam.components.icons :as icons]
            [myriam.components.publications :as pubs]
            [myriam.events :as events]
            [myriam.subs :as subs]))

(defn- format-step-num [idx]
  (str (when (< idx 9) "0") (inc idx)))

(defn- project-hero-image [{:keys [image]}]
  (when-let [{:keys [src alt]} image]
    [:figure.project-hero-figure
     [:img.project-hero-img {:src src :alt alt}]]))

(defn- publication-href [{:keys [url doi]}]
  (or url (when doi (str "https://doi.org/" doi))))

(defn- output-inner-content [{:keys [year title venue] :as pub} icon]
  (let [[badge-label badge-cls] (pubs/pub-badge-info pub)]
    [:<>
     [:div.project-output-meta
      [:span.project-output-year year]
      [:span {:class (str "pub-badge " badge-cls)} badge-label]]
     [:div.project-output-content
      [:span.project-output-title title]
      (when-not (str/blank? venue)
        [:span.project-output-venue venue])]
     [:span.project-output-arrow [icon]]]))

(defn- project-output-item [{:keys [id title] :as pub} proj-t]
  (let [href (publication-href pub)
        label (str (:view-publication proj-t) ": " title)]
    [:li
     (if href
       [:a.project-output-item
        {:id (str "output-link-" id)
         :href href
         :target "_blank"
         :rel "noopener noreferrer"
         :aria-label label}
        [output-inner-content pub icons/icon-external]]
       [:button.project-output-item
        {:type "button"
         :id (str "output-link-" id)
         :aria-label label
         :on-click #(rf/dispatch [::events/open-publication id])}
        [output-inner-content pub icons/icon-arrow-right]])]))

(defn project-outputs [outputs proj-t]
  (when (seq outputs)
    [:div.project-outputs
     [:div.project-outputs-header
      [:span.project-outputs-label (:outputs-label proj-t)]
      [:span.project-outputs-count (count outputs)]]
     [:ul.project-outputs-list
      (for [pub outputs]
        ^{:key (:id pub)}
        [project-output-item pub proj-t])]]))

(defn- timeline-bar-row [{:keys [id short-label title period
                                 start-pct width-pct]} act-id]
  (let [active? (= id act-id)]
    [:div.timeline-track-row
     [:button
      {:id (str "timeline-item-" id)
       :type "button"
       :role "tab"
       :aria-selected active?
       :class (str "timeline-bar" (when active? " active"))
       :style {:left (str start-pct "%") :width (str width-pct "%")}
       :title (str title " (" period ")")
       :on-click #(rf/dispatch [::events/set-active-project id])}
      [:span.timeline-bar-dot]
      [:span.timeline-bar-title (or short-label title)]]]))

(defn- timeline-rail [projects act-id proj-t]
  (let [years (range 2017 2027)]
    [:div.timeline-rail-card
     [:div.timeline-rail-inner
      [:div.timeline-ruler {:aria-hidden "true"}
       (for [yr years]
         ^{:key yr}
         [:div.timeline-tick [:span.timeline-tick-label yr]])]
      [:div.timeline-tracks {:role "tablist"
                             :aria-label (:timeline-label proj-t)}
       [:div.timeline-gridlines {:aria-hidden "true"}
        (for [yr years]
          ^{:key yr}
          [:div.timeline-gridline])]
       (for [proj projects]
         ^{:key (:id proj)}
         [timeline-bar-row proj act-id])]]]))

(defn- timeline-dot-btn [id title act-id]
  [:button {:type "button"
            :class (str "timeline-dot" (when (= id act-id) " active"))
            :aria-label title
            :aria-pressed (= id act-id)
            :on-click #(rf/dispatch [::events/set-active-project id])}])

(defn- timeline-controls [projects act-id proj-t]
  [:div.timeline-controls
   [:button.timeline-nav-btn
    {:type "button"
     :id "timeline-prev-btn"
     :aria-label (:prev-label proj-t)
     :on-click #(rf/dispatch [::events/step-project -1])}
    [icons/icon-chevron-left]]
   [:div.timeline-dots {:aria-label "Timeline steps"}
    (for [{:keys [id title]} projects]
      ^{:key id}
      [timeline-dot-btn id title act-id])]
   [:button.timeline-nav-btn
    {:type "button"
     :id "timeline-next-btn"
     :aria-label (:next-label proj-t)
     :on-click #(rf/dispatch [::events/step-project 1])}
    [icons/icon-chevron-right]]])

(defn- stage-header [active act-idx total]
  [:div.timeline-stage-top
   [:div.timeline-period-group
    [:span.timeline-stage-period (:period active)]
    (when (:duration active)
      [:span.timeline-duration-pill (:duration active)])]
   [:span.timeline-step-counter
    (str (format-step-num act-idx) " / 0" total)]])

(defn- stage-footer [active projects proj-t]
  (let [act-id (:id active)]
    [:div.timeline-stage-footer
     (when (:url active)
       [:a.timeline-cta
        {:href (:url active)
         :target "_blank"
         :rel "noopener noreferrer"
         :id (str "project-link-" act-id)}
        [:span (:link-label active)]
        [icons/icon-external]])
     [timeline-controls projects act-id proj-t]]))

(defn- stage-body [active]
  [:div.timeline-stage-body
   [:h3.timeline-stage-title (:title active)]
   [:p.timeline-stage-host (:host active)]
   [:p.timeline-stage-desc (:description active)]])

(defn- project-stage [active act-idx projects proj-t]
  [:article.timeline-stage {:id (str "project-stage-" (:id active))
                            :key (:id active)}
   [stage-header active act-idx (count projects)]
   [:div.timeline-stage-split
    [stage-body active]
    [project-hero-image active]]
   [project-outputs (:resolved-outputs active) proj-t]
   [stage-footer active projects proj-t]])

(defn- handle-timeline-key [e]
  (case (.-key e)
    "ArrowLeft" (do (.preventDefault e)
                    (rf/dispatch [::events/step-project -1]))
    "ArrowRight" (do (.preventDefault e)
                     (rf/dispatch [::events/step-project 1]))
    nil))

(defn- active-project-index [projects act-id]
  (let [idx-match (fn [idx] (when (= (:id (nth projects idx)) act-id) idx))]
    (or (some idx-match (range (count projects))) 0)))

(defn projects-tab []
  (let [proj-t (:projects @(rf/subscribe [::subs/t]))
        projects @(rf/subscribe [::subs/timeline-projects])
        active @(rf/subscribe [::subs/active-project])
        act-id (:id active)
        act-idx (active-project-index projects act-id)]
    [:div.tab-panel {:id "panel-projects"
                     :role "tabpanel"
                     :aria-labelledby "tab-projects"}
     [:section.section-block {:id "projects"}
      [:div.container
       [:div.section-header
        [:div.section-title-group [:h2.section-title (:title proj-t)]]
        [:p.section-subtitle (:subtitle proj-t)]]
       [:div.timeline-shell {:tabIndex 0
                             :aria-label (:timeline-label proj-t)
                             :on-key-down handle-timeline-key}
        [timeline-rail projects act-id proj-t]
        [project-stage active act-idx projects proj-t]]]]]))
