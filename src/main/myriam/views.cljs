(ns myriam.views
  (:require [clojure.string :as str]
            [re-frame.core :as rf]
            [myriam.data :as data]
            [myriam.i18n :as i18n]
            [myriam.events :as events]
            [myriam.subs :as subs]))

(def nav-tab-ids [:about :projects :publications :more])

;; ============================================================================
;; Text Formatting Helpers
;; ============================================================================

(defn highlight-self-author
  "Renders an author string with Myriam's name subtly highlighted."
  [authors-str]
  (let [split-re #"(?:Myriam\s+Ph[aạ]m-Truffert|Ph[aạ]m-Truffert,?\s*M\.?|Truffert,?\s*M\.?)"
        match-re #"Myriam\s+Ph[aạ]m-Truffert|Ph[aạ]m-Truffert,?\s*M\.?|Truffert,?\s*M\.?"
        matches  (vec (re-seq match-re authors-str))]
    (if (empty? matches)
      authors-str
      (let [parts (vec (str/split authors-str split-re -1))]
        (into [:span]
              (mapcat (fn [idx part]
                        (cond-> []
                          (not (empty? part)) (conj part)
                          (< idx (count matches)) (conj [:span.author-self (nth matches idx)])))
                      (range)
                      parts))))))

;; ============================================================================
;; Inline Editorial Icons
;; ============================================================================

(defn icon-mail []
  [:svg {:viewBox "0 0 24 24" :fill "none" :stroke "currentColor" :stroke-width "1.8" :aria-hidden "true"}
   [:rect {:x "3" :y "5" :width "18" :height "14" :rx "2"}]
   [:path {:d "m3 7 9 6 9-6"}]])

(defn icon-orcid []
  [:svg {:viewBox "0 0 24 24" :fill "none" :stroke "currentColor" :stroke-width "1.8" :aria-hidden "true"}
   [:circle {:cx "12" :cy "12" :r "9"}]
   [:path {:d "M9 9.5v6M9 7.2v.1M12 9.5h2.2a2.8 2.8 0 0 1 0 5.6H12v-5.6Z"}]])

(defn icon-github []
  [:svg {:viewBox "0 0 24 24" :fill "none" :stroke "currentColor" :stroke-width "1.8" :aria-hidden "true"}
   [:path {:d "M15 22v-4a4.8 4.8 0 0 0-1-3.5c3 0 6-2 6-5.5.08-1.25-.27-2.48-1-3.5.28-1.15.28-2.35 0-3.5 0 0-1 0-3 1.5-2.64-.5-5.36-.5-8 0C6 2 5 2 5 2c-.3 1.15-.3 2.35 0 3.5A5.4 5.4 0 0 0 4 9c0 3.5 3 5.5 6 5.5-.39.49-.68 1.05-.85 1.65-.17.6-.22 1.23-.15 1.85v4"}]
   [:path {:d "M9 18c-4.51 2-5-2-7-2"}]])

(defn icon-scholar []
  [:svg {:viewBox "0 0 24 24" :fill "none" :stroke "currentColor" :stroke-width "1.8" :aria-hidden "true"}
   [:path {:d "M12 3 2 9l10 6 10-6-10-6Z"}]
   [:path {:d "M6 12.5V17c0 1.7 2.7 3 6 3s6-1.3 6-3v-4.5"}]])

(defn icon-external []
  [:svg {:width "12" :height "12" :viewBox "0 0 24 24" :fill "none" :stroke "currentColor" :stroke-width "2" :aria-hidden "true"}
   [:path {:d "M7 17 17 7"}]
   [:path {:d "M8 7h9v9"}]])

(defn flag-icon [code]
  (case code
    :en [:svg.flag-svg {:viewBox "0 0 24 24" :aria-hidden "true"}
         [:rect {:width "24" :height "24" :fill "#012169"}]
         [:path {:d "M0 0L24 24M24 0L0 24" :stroke "#FFFFFF" :stroke-width "4.5"}]
         [:path {:d "M0 0L24 24M24 0L0 24" :stroke "#C8102E" :stroke-width "2.2"}]
         [:path {:d "M12 0V24M0 12H24" :stroke "#FFFFFF" :stroke-width "6.5"}]
         [:path {:d "M12 0V24M0 12H24" :stroke "#C8102E" :stroke-width "3.8"}]]
    :fr [:svg.flag-svg {:viewBox "0 0 24 24" :aria-hidden "true"}
         [:rect {:x "0" :y "0" :width "8" :height "24" :fill "#0055A4"}]
         [:rect {:x "8" :y "0" :width "8" :height "24" :fill "#FFFFFF"}]
         [:rect {:x "16" :y "0" :width "8" :height "24" :fill "#EF4135"}]]
    :de [:svg.flag-svg {:viewBox "0 0 24 24" :aria-hidden "true"}
         [:rect {:x "0" :y "0" :width "24" :height "8" :fill "#000000"}]
         [:rect {:x "0" :y "8" :width "24" :height "8" :fill "#DD0000"}]
         [:rect {:x "0" :y "16" :width "24" :height "8" :fill "#FFCE00"}]]))

;; ============================================================================
;; UI Components (Re-frame Subscribed)
;; ============================================================================

(defn header-component []
  (let [active-tab  @(rf/subscribe [::subs/active-tab])
        active-lang @(rf/subscribe [::subs/lang])
        t           @(rf/subscribe [::subs/t])
        nav-t       (:nav t)
        tab-labels  (:tabs nav-t)]
    [:header.site-header
     [:div.container.header-inner
      [:div.nav-bar
       [:nav {:aria-label (:primary-label nav-t)}
        [:div.nav-tabs {:role "tablist" :aria-label (:primary-label nav-t)}
         (for [tab-id nav-tab-ids]
           (let [active? (= active-tab tab-id)]
             ^{:key (name tab-id)}
             [:button
              {:id            (str "tab-" (name tab-id))
               :type          "button"
               :role          "tab"
               :aria-selected active?
               :aria-controls (str "panel-" (name tab-id))
               :class         (str "nav-tab" (when active? " active"))
               :on-click      #(rf/dispatch [::events/set-active-tab tab-id])}
              (get tab-labels tab-id)]))]]

       [:div.header-controls
        [:div.lang-switcher {:role "group" :aria-label (:lang-group-label nav-t)}
         (for [{:keys [code label]} i18n/lang-options]
           (let [active? (= active-lang code)]
             ^{:key (name code)}
             [:button
              {:id           (str "lang-" (name code))
               :type         "button"
               :class        (str "lang-btn" (when active? " active"))
               :aria-pressed active?
               :aria-label   label
               :title        label
               :on-click     #(rf/dispatch [::events/set-lang code])}
              [flag-icon code]]))]]]]]))

(defn about-tab []
  (let [{:keys [name email orcid orcid-url github-handle github-url scholar-url]} data/profile
        t       @(rf/subscribe [::subs/t])
        about-t (:about t)
        cnt-t   (:contact about-t)]
    [:div.tab-panel {:id "panel-about" :role "tabpanel" :aria-labelledby "tab-about"}
     [:section.hero-section {:id "about"}
      [:div.container.hero-grid
       [:div.hero-content
        [:h1.hero-title name]
        [:p.hero-subtitle (:headline about-t)]
        [:p.hero-summary (:summary about-t)]
        [:ul.research-themes {:aria-label (:themes-label about-t)}
         (for [theme (:research-themes about-t)]
           ^{:key theme}
           [:li.theme-tag theme])]]]]

     [:section.about-contact-section {:id "about-contact" :aria-label (:aria-section cnt-t)}
      [:div.container
       [:div.contact-logos-bar
        [:a.contact-logo-btn
         {:href       (str "mailto:" email)
          :id         "contact-email"
          :title      (str (:email cnt-t) ": " email)
          :aria-label (str (:email cnt-t) " " email)}
         [icon-mail]]
        [:a.contact-logo-btn
         {:href       orcid-url
          :id         "contact-orcid"
          :target     "_blank"
          :rel        "noopener noreferrer"
          :title      (str (:orcid cnt-t) ": " orcid)
          :aria-label (str (:orcid cnt-t) " " orcid)}
         [icon-orcid]]
        [:a.contact-logo-btn
         {:href       scholar-url
          :id         "contact-scholar"
          :target     "_blank"
          :rel        "noopener noreferrer"
          :title      (:scholar cnt-t)
          :aria-label (:scholar cnt-t)}
         [icon-scholar]]
        [:a.contact-logo-btn
         {:href       github-url
          :id         "contact-github"
          :target     "_blank"
          :rel        "noopener noreferrer"
          :title      (str (:github cnt-t) ": " github-handle)
          :aria-label (str (:github cnt-t) " " github-handle)}
         [icon-github]]]]]]))

(defn icon-chevron-left []
  [:svg {:width "16" :height "16" :viewBox "0 0 24 24" :fill "none" :stroke "currentColor" :stroke-width "2" :stroke-linecap "round" :stroke-linejoin "round" :aria-hidden "true"}
   [:path {:d "m15 18-6-6 6-6"}]])

(defn icon-chevron-right []
  [:svg {:width "16" :height "16" :viewBox "0 0 24 24" :fill "none" :stroke "currentColor" :stroke-width "2" :stroke-linecap "round" :stroke-linejoin "round" :aria-hidden "true"}
   [:path {:d "m9 18 6-6-6-6"}]])

(defn- format-step-num [idx]
  (str (when (< idx 9) "0") (inc idx)))

(defn projects-tab []
  (let [t        @(rf/subscribe [::subs/t])
        proj-t   (:projects t)
        projects @(rf/subscribe [::subs/timeline-projects])
        active   @(rf/subscribe [::subs/active-project])
        act-id   (:id active)
        act-idx  (or (some #(when (= (:id (nth projects %)) act-id) %) (range (count projects))) 0)
        years    (range 2017 2027)]
    [:div.tab-panel {:id "panel-projects" :role "tabpanel" :aria-labelledby "tab-projects"}
     [:section.section-block {:id "projects"}
      [:div.container
       [:div.section-header
        [:div.section-title-group
         [:h2.section-title (:title proj-t)]]
        [:p.section-subtitle (:subtitle proj-t)]]

       [:div.timeline-shell
        {:tabIndex 0
         :aria-label (:timeline-label proj-t)
         :on-key-down (fn [e]
                        (case (.-key e)
                          "ArrowLeft"  (do (.preventDefault e) (rf/dispatch [::events/step-project -1]))
                          "ArrowRight" (do (.preventDefault e) (rf/dispatch [::events/step-project 1]))
                          nil))}

        ;; Interactive Chronological Ruler & Span Tracks
        [:div.timeline-rail-card
         [:div.timeline-rail-inner
          ;; Year ruler header
          [:div.timeline-ruler {:aria-hidden "true"}
           (for [yr years]
             ^{:key yr}
             [:div.timeline-tick
              [:span.timeline-tick-label yr]])]

          ;; Proportional project bars
          [:div.timeline-tracks {:role "tablist" :aria-label (:timeline-label proj-t)}
           ;; Subtle vertical year guide lines behind tracks
           [:div.timeline-gridlines {:aria-hidden "true"}
            (for [yr years]
              ^{:key yr}
              [:div.timeline-gridline])]

           (for [{:keys [id short-label title period start-pct width-pct]} projects]
             (let [active? (= id act-id)]
               ^{:key id}
               [:div.timeline-track-row
                [:button
                 {:id            (str "timeline-item-" id)
                  :type          "button"
                  :role          "tab"
                  :aria-selected active?
                  :class         (str "timeline-bar" (when active? " active"))
                  :style         {:left  (str start-pct "%")
                                  :width (str width-pct "%")}
                  :title         (str title " (" period ")")
                  :on-click      #(rf/dispatch [::events/set-active-project id])}
                 [:span.timeline-bar-dot]
                 [:span.timeline-bar-title (or short-label title)]]]))]]]

        ;; Spotlight Stage (Apple-style active milestone card)
        [:article.timeline-stage
         {:id (str "project-stage-" act-id)
          :key act-id}
         [:div.timeline-stage-top
          [:div.timeline-period-group
           [:span.timeline-stage-period (:period active)]
           (when (:duration active)
             [:span.timeline-duration-pill (:duration active)])]
          [:span.timeline-step-counter
           (str (format-step-num act-idx) " / 0" (count projects))]]

         [:div.timeline-stage-body
          [:h3.timeline-stage-title (:title active)]
          [:p.timeline-stage-host (:host active)]
          [:p.timeline-stage-desc (:description active)]]

         [:div.timeline-stage-footer
          (when (:url active)
            [:a.timeline-cta
             {:href   (:url active)
              :target "_blank"
              :rel    "noopener noreferrer"
              :id     (str "project-link-" act-id)}
             [:span (:link-label active)]
             [icon-external]])

          [:div.timeline-controls
           [:button.timeline-nav-btn
            {:type       "button"
             :id         "timeline-prev-btn"
             :aria-label (:prev-label proj-t)
             :on-click   #(rf/dispatch [::events/step-project -1])}
            [icon-chevron-left]]
           [:div.timeline-dots {:aria-label "Timeline steps"}
            (for [{:keys [id title]} projects]
              ^{:key id}
              [:button
               {:type         "button"
                :class        (str "timeline-dot" (when (= id act-id) " active"))
                :aria-label   title
                :aria-pressed (= id act-id)
                :on-click     #(rf/dispatch [::events/set-active-project id])}])]
           [:button.timeline-nav-btn
            {:type       "button"
             :id         "timeline-next-btn"
             :aria-label (:next-label proj-t)
             :on-click   #(rf/dispatch [::events/step-project 1])}
            [icon-chevron-right]]]]]]]]]))

(defn publication-item [{:keys [id index year title authors venue volume number pages doi url category bib-type related-resources] :as pub}]
  (let [[badge-label badge-cls]
        (cond
          (= category :peer-reviewed) ["Journal Article" "badge-type"]
          (= bib-type "phdthesis")    ["Thesis" "badge-thesis"]
          :else                       ["Policy brief or report" "badge-report"])]
    [:li.pub-item {:id (str "pub-" id)}
     [:div.pub-meta-col
      [:span.pub-year year]
      (when index
        [:span.pub-index (str "#" index)])]
     [:div.pub-body
      [:h3.pub-title
       (if url
         [:a {:href url :target "_blank" :rel "noopener noreferrer"} title]
         title)]
      [:p.pub-authors [highlight-self-author authors]]
      (when-not (str/blank? venue)
        [:p.pub-venue
         venue
         (when (or volume pages)
           [:span.pub-venue-detail
            (str (when volume (str " " volume))
                 (when number (str "(" number ")"))
                 (when pages (str ", " pages)))])
         "."])

      (when (seq related-resources)
        [:div.pub-related-list
         (for [{res-type :type :keys [label detail url]} related-resources]
           ^{:key url}
           [:a {:href   url
                :target "_blank"
                :rel    "noopener noreferrer"
                :class  (str "pub-related-item pub-related-" (name (or res-type :resource)))}
            [:span.pub-related-badge
             (case res-type
               :replication      "Replication"
               :datablog         "Datablog"
               :visual-synthesis "Visual Synthesis"
               "Resource")]
            [:span.pub-related-text
             [:span.pub-related-label label]
             (when-not (str/blank? detail)
               [:span.pub-related-detail detail])]
            [icon-external]])])

      [:div.pub-footer
       [:span {:class (str "pub-badge " badge-cls)} badge-label]
       (for [topic (:topics pub)]
         ^{:key topic}
         [:span.pub-badge topic])
       (when doi
         [:a.pub-action-link
          {:href   (str "https://doi.org/" doi)
           :target "_blank"
           :rel    "noopener noreferrer"
           :id     (str "doi-link-" id)}
          [:span (str "DOI: " doi)]
          [icon-external]])
       (when (and url (not doi))
         [:a.pub-action-link
          {:href   url
           :target "_blank"
           :rel    "noopener noreferrer"
           :id     (str "ext-link-" id)}
          [:span "Open Resource"]
          [icon-external]])]]]))

(defn publications-tab []
  (let [all-pubs @(rf/subscribe [::subs/publications])
        grouped  @(rf/subscribe [::subs/grouped-publications])
        t        @(rf/subscribe [::subs/t])
        pub-t    (:publications t)]
    [:div.tab-panel {:id "panel-publications" :role "tabpanel" :aria-labelledby "tab-publications"}
     [:section.section-block {:id "publications"}
      [:div.container
       [:div.section-header
        [:div.section-title-group
         [:h2.section-title (:title pub-t)]]
        [:p.section-subtitle ((:subtitle pub-t) (count all-pubs))]]

       [:div
        (for [{:keys [key label items]} grouped]
          ^{:key (name key)}
          [:div.pub-group
           [:h3.pub-group-heading
            [:span label]
            [:span (count items)]]
           [:ul.pub-list
            (for [pub items]
              ^{:key (:id pub)}
              [publication-item pub])]])]]]]))

(defn more-tab []
  (let [t      @(rf/subscribe [::subs/t])
        more-t (:more t)
        p-map  (:posts more-t)]
    [:div.tab-panel {:id "panel-more" :role "tabpanel" :aria-labelledby "tab-more"}
     [:section.section-block {:id "more"}
      [:div.container
       [:div.section-header
        [:div.section-title-group
         [:h2.section-title (:title more-t)]]
        [:p.section-subtitle (:subtitle more-t)]]

       [:div.posts-list
        (for [{:keys [id date kind title summary tags url link-label]} data/posts
              :let [loc (get p-map id)]]
          ^{:key id}
          [:article.post-card {:id (str "post-" id)}
           [:div.post-meta-row
            [:span.post-kind (or (:kind loc) kind)]
            [:span.post-date date]]
           [:h3.post-title
            (if url
              [:a {:href url :target "_blank" :rel "noopener noreferrer"} title]
              title)]
           [:p.post-summary (or (:summary loc) summary)]
           [:div.post-footer
            [:div.post-tags
             (for [tag (or (:tags loc) tags)]
               ^{:key tag}
               [:span.pub-badge tag])]
            (if url
              [:a.project-link
               {:href url :target "_blank" :rel "noopener noreferrer" :id (str "post-link-" id)}
               [:span (or (:link-label loc) link-label "Open")]
               [icon-external]]
              [:span.post-pending (or (:pending loc) "Dashboard link coming soon")])]])]]]]))

(defn footer-component []
  (let [t        @(rf/subscribe [::subs/t])
        footer-t (:footer t)]
    [:footer.site-footer
     [:div.container.footer-inner
      [:div.footer-colophon (:colophon footer-t)]]]))

(defn app-root []
  (let [active-tab  @(rf/subscribe [::subs/active-tab])
        active-lang @(rf/subscribe [::subs/lang])
        view-key    (str (name active-tab) "-" (name active-lang))]
    [:div.site-shell {:id "top"}
     [header-component]
     [:main
      (case active-tab
        :projects     ^{:key view-key} [projects-tab]
        :publications ^{:key view-key} [publications-tab]
        :more         ^{:key view-key} [more-tab]
        ^{:key view-key} [about-tab])]
     [footer-component]]))
