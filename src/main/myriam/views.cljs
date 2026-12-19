(ns myriam.views
  (:require [re-frame.core :as rf]
            [myriam.components.icons :as icons]
            [myriam.components.projects :as projects]
            [myriam.components.publications :as publications]
            [myriam.data :as data]
            [myriam.events :as events]
            [myriam.i18n :as i18n]
            [myriam.subs :as subs]))

(def nav-tab-ids [:about :projects :publications :more])

(defn- nav-tab-button [tab-id active-tab tab-labels]
  (let [active? (= active-tab tab-id)]
    [:button {:id (str "tab-" (name tab-id))
              :type "button"
              :role "tab"
              :aria-selected active?
              :aria-controls (str "panel-" (name tab-id))
              :class (str "nav-tab" (when active? " active"))
              :on-click #(rf/dispatch [::events/set-active-tab tab-id])}
     (get tab-labels tab-id)]))

(defn- lang-button [{:keys [code label]} active-lang]
  (let [active? (= active-lang code)]
    [:button {:id (str "lang-" (name code))
              :type "button"
              :class (str "lang-btn" (when active? " active"))
              :aria-pressed active?
              :aria-label label
              :title label
              :on-click #(rf/dispatch [::events/set-lang code])}
     [icons/flag-icon code]]))

(defn header-component []
  (let [active-tab @(rf/subscribe [::subs/active-tab])
        active-lang @(rf/subscribe [::subs/lang])
        nav-t (:nav @(rf/subscribe [::subs/t]))]
    [:header.site-header
     [:div.container.header-inner
      [:div.nav-bar
       [:nav {:aria-label (:primary-label nav-t)}
        [:div.nav-tabs {:role "tablist" :aria-label (:primary-label nav-t)}
         (for [tab-id nav-tab-ids]
           ^{:key (name tab-id)}
           [nav-tab-button tab-id active-tab (:tabs nav-t)])]]
       [:div.header-controls
        [:div.lang-switcher {:role "group"
                             :aria-label (:lang-group-label nav-t)}
         (for [opt i18n/lang-options]
           ^{:key (name (:code opt))}
           [lang-button opt active-lang])]]]]]))

(defn- contact-logo-link [{:keys [id href title aria-label external? icon]}]
  [:a.contact-logo-btn
   (cond-> {:href href
            :id id
            :title title
            :aria-label aria-label}
     external? (assoc :target "_blank" :rel "noopener noreferrer"))
   [icon]])

(defn- contact-item [id href title aria-label icon external?]
  (cond-> {:id id
           :href href
           :title title
           :aria-label aria-label
           :icon icon}
    external? (assoc :external? true)))

(defn- email-orcid-links [{:keys [email orcid orcid-url]} cnt-t]
  [(contact-item "contact-email" (str "mailto:" email)
                 (str (:email cnt-t) ": " email)
                 (str (:email cnt-t) " " email) icons/icon-mail false)
   (contact-item "contact-orcid" orcid-url
                 (str (:orcid cnt-t) ": " orcid)
                 (str (:orcid cnt-t) " " orcid) icons/icon-orcid true)])

(defn- scholar-github-links [{:keys [scholar-url github-handle github-url]}
                             cnt-t]
  [(contact-item "contact-scholar" scholar-url
                 (:scholar cnt-t) (:scholar cnt-t) icons/icon-scholar true)
   (contact-item "contact-github" github-url
                 (str (:github cnt-t) ": " github-handle)
                 (str (:github cnt-t) " " github-handle)
                 icons/icon-github true)])

(defn- contact-links-data [cnt-t]
  (into (email-orcid-links data/profile cnt-t)
        (scholar-github-links data/profile cnt-t)))

(defn- hero-section [about-t]
  [:section.hero-section {:id "about"}
   [:div.container.hero-grid
    [:div.hero-content
     [:h1.hero-title (:name data/profile)]
     [:p.hero-subtitle (:headline about-t)]
     [:p.hero-summary (:summary about-t)]
     [:ul.research-themes {:aria-label (:themes-label about-t)}
      (for [theme (:research-themes about-t)]
        ^{:key theme}
        [:li.theme-tag theme])]]]])

(defn about-tab []
  (let [about-t (:about @(rf/subscribe [::subs/t]))
        cnt-t (:contact about-t)]
    [:div.tab-panel {:id "panel-about"
                     :role "tabpanel"
                     :aria-labelledby "tab-about"}
     [hero-section about-t]
     [:section.about-contact-section {:id "about-contact"
                                      :aria-label (:aria-section cnt-t)}
      [:div.container
       [:div.contact-logos-bar
        (for [item (contact-links-data cnt-t)]
          ^{:key (:id item)}
          [contact-logo-link item])]]]]))

(defn- post-footer-action [id url label pending-text]
  (if url
    [:a.project-link {:href url
                      :target "_blank"
                      :rel "noopener noreferrer"
                      :id (str "post-link-" id)}
     [:span label]
     [icons/icon-external]]
    [:span.post-pending pending-text]))

(defn- post-card [{:keys [id date kind title summary
                          tags url link-label]} loc]
  (let [btn-label (or (:link-label loc) link-label "Open")
        pending (or (:pending loc) "Dashboard link coming soon")]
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
      [post-footer-action id url btn-label pending]]]))

(defn more-tab []
  (let [more-t (:more @(rf/subscribe [::subs/t]))
        p-map (:posts more-t)]
    [:div.tab-panel {:id "panel-more"
                     :role "tabpanel"
                     :aria-labelledby "tab-more"}
     [:section.section-block {:id "more"}
      [:div.container
       [:div.section-header
        [:div.section-title-group [:h2.section-title (:title more-t)]]
        [:p.section-subtitle (:subtitle more-t)]]
       [:div.posts-list
        (for [post data/posts]
          ^{:key (:id post)}
          [post-card post (get p-map (:id post))])]]]]))

(defn footer-component []
  (let [footer-t (:footer @(rf/subscribe [::subs/t]))]
    [:footer.site-footer
     [:div.container.footer-inner
      [:div.footer-colophon (:colophon footer-t)]]]))

(defn app-root []
  (let [active-tab @(rf/subscribe [::subs/active-tab])
        active-lang @(rf/subscribe [::subs/lang])
        view-key (str (name active-tab) "-" (name active-lang))]
    [:div.site-shell {:id "top"}
     [header-component]
     [:main
      (case active-tab
        :projects ^{:key view-key} [projects/projects-tab]
        :publications ^{:key view-key} [publications/publications-tab]
        :more ^{:key view-key} [more-tab]
        ^{:key view-key} [about-tab])]
     [footer-component]]))
