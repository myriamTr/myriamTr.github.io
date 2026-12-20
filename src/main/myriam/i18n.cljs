(ns myriam.i18n)

(def valid-langs [:en :fr :de])

(def lang-options
  [{:code :en :short "EN" :label "English"}
   {:code :fr :short "FR" :label "Français"}
   {:code :de :short "DE" :label "Deutsch"}])

(def translations
  {:en
   {:nav {:tabs {:about        "About Me"
                 :projects     "Projects"
                 :publications "Publications"
                 :more         "More"}
          :lang-group-label "Language selection"
          :primary-label    "Primary navigation"}

    :about {:headline        "PhD in Geography and Sustainable Development"
            :summary         "I’m an interdisciplinary research scientist with 9 years of experience collaborating across academia, policy, international organisations and civil society for sustainability-oriented research. Thriving in multilingual environments (FR/DE/EN), I combine strong analytical and digital communication skills with experience collaborating on interdisciplinary or multi-stakeholder projects, facilitating workshops, and translating complex scientific insights into policy impact."
            :research-themes ["SDG Interactions & Policy Coherence"
                              "Urban Transport & Modal Shift"
                              "Sustainability Discourses & NLP"
                              "Bayesian Statistical Modelling"
                              "Science–Policy Interface"]
            :themes-label    "Research areas"
            :contact {:aria-section "Contact and academic profiles"
                      :email        "Email"
                      :orcid        "ORCID"
                      :scholar      "Google Scholar"
                      :github       "GitHub"}}

    :projects {:title            "Projects"
               :subtitle         "Interdisciplinary collaborations across science, policy and society"
               :timeline-label   "Project timeline, 2017 to 2026"
               :prev-label       "Previous project"
               :next-label       "Next project"
               :outputs-label    "Outputs"
               :carousel-prev    "Previous image"
               :carousel-next    "Next image"
               :view-publication "View publication"
               :duration-fmt     (fn [total-mos]
                                   (let [y (quot total-mos 12)
                                         m (rem total-mos 12)]
                                     (cond
                                       (and (pos? y) (pos? m)) (str y (if (= y 1) " year, " " years, ") m (if (= m 1) " month" " months"))
                                       (pos? y)                (str y (if (= y 1) " year" " years"))
                                       :else                   (str m (if (= m 1) " month" " months")))))
               :items {"sustainability-discourses"
                       {:title          "sustainability.discourses"
                        :host           "Digital Society Initiative (DSI), University of Zurich"
                        :description    "Project led by Dr. Mario Angst at the DSI that researched and developed tools tracking urban sustainability discourses based on digital media data."
                        :link-label     "sustainability.discourses.ch"
                        :image-captions ["Low-carbon urban transport & modal shift perceptions"
                                         "Tracking urban sustainability discourses from digital media"]}
                       "cde-mandates"
                       {:title          "Project acquisition work and research mandates at CDE"
                        :host           "Centre for Development and Environment (CDE), University of Bern"
                        :description    "Collaboration and research mandates on SDG interactions and their evaluation with diverse partners"
                        :link-label     "CDE University of Bern"
                        :image-captions ["Forest ecosystem services linked to the SDGs"
                                         "Interactive visual syntheses for land-use systems"]}
                       "sdsn-switzerland"
                       {:title          "SDSN Switzerland"
                        :host           "Sustainable Development Solutions Network"
                        :description    "The Sustainable Development Solutions Network (SDSN) connects science, business, civil society, and public administration to advance the 2030 Agenda in Switzerland."
                        :link-label     "sdsn.ch"
                        :image-captions ["Multi-stakeholder dialogue across sectors"
                                         "National pathways for the 2030 Agenda in Switzerland"]}
                       "gsdr-2019"
                       {:title          "Global Sustainable Development Report (GSDR 2019)"
                        :host           "Independent Group of Scientists appointed by the Secretary-General"
                        :description    "Systematic literature synthesis and network analysis of SDG trade-offs and synergies informing the quadrennial UN Global Sustainable Development Report written by an independent group of scientists."
                        :link-label     "UN GSDR 2019"
                        :image-captions ["Systematic literature synthesis on synergies and trade-offs"
                                         "SDG interactions & virtuous-cycle network synthesis"]}}}

    :publications {:title    "Publications"
                   :subtitle (fn [n] (str n " works (2019–2026)"))
                   :groups   {:peer-reviewed "Peer-Reviewed Research Articles"
                              :other         "Dissertation and policy report (selection)"}}

    :more {:title    "More"
           :subtitle "Posts, interactive tools & ideas"
           :posts {"transport-mobility-shiny-dashboard"
                   {:kind    "Interactive Dashboard · Shiny App"
                    :summary "An interactive R Shiny dashboard exploring survey results on public perceptions of Swiss urban transport systems, mobility behaviours, obstacles to modal shift, and the role of electrification and automation."
                    :tags       ["Transport & Mobility" "R Shiny" "Survey Data"]
                    :link-label "Open Shiny App"}}}

    :footer {:colophon "Built with ClojureScript, re-frame & Shadow CLJS"}}

   :fr
   {:nav {:tabs {:about        "À propos"
                 :projects     "Projets"
                 :publications "Publications"
                 :more         "Plus"}
          :lang-group-label "Sélection de la langue"
          :primary-label    "Navigation principale"}

    :about {:headline        "Docteure en géographie et développement durable"
            :summary         "Chercheuse interdisciplinaire avec 9 ans d’expérience dans la collaboration entre le monde académique, la politique, les organisations internationales et la société civile pour la recherche axée sur la durabilité. Évoluant avec aisance en environnement multilingue (FR/DE/EN), j’associe de solides compétences analytiques et en communication numérique à une expérience de collaboration dans des projets interdisciplinaires ou multi-acteurs, d’animation d’ateliers et de traduction de résultats scientifiques complexes en impact politique."
            :research-themes ["Interactions entre ODD et cohérence politique"
                              "Mobilité urbaine et report modal"
                              "Discours de durabilité et NLP"
                              "Modélisation statistique bayésienne"
                              "Interface science–politique"]
            :themes-label    "Axes de recherche"
            :contact {:aria-section "Contact et profils académiques"
                      :email        "E-mail"
                      :orcid        "ORCID"
                      :scholar      "Google Scholar"
                      :github       "GitHub"}}

    :projects {:title            "Projets"
               :subtitle         "Collaborations interdisciplinaires entre science, politique et société"
               :timeline-label   "Chronologie des projets, 2017 à 2026"
               :prev-label       "Projet précédent"
               :next-label       "Projet suivant"
               :outputs-label    "Publications associées"
               :carousel-prev    "Image précédente"
               :carousel-next    "Image suivante"
               :view-publication "Voir la publication"
               :duration-fmt     (fn [total-mos]
                                   (let [y (quot total-mos 12)
                                         m (rem total-mos 12)]
                                     (cond
                                       (and (pos? y) (pos? m)) (str y (if (= y 1) " an, " " ans, ") m " mois")
                                       (pos? y)                (str y (if (= y 1) " an" " ans"))
                                       :else                   (str m " mois"))))
               :items {"sustainability-discourses"
                       {:title          "sustainability.discourses"
                        :host           "Digital Society Initiative (DSI), Université de Zurich"
                        :description    "Projet dirigé par le Dr Mario Angst à la DSI, consacré à la recherche et au développement d’outils permettant de suivre les discours urbains sur la durabilité à partir de données médiatiques numériques."
                        :link-label     "sustainability.discourses.ch"
                        :image-captions ["Mobilité urbaine bas-carbone et report modal"
                                         "Suivi des discours de durabilité urbaine dans les médias numériques"]}
                       "cde-mandates"
                       {:title          "Acquisition de projets et mandats de recherche au CDE"
                        :host           "Centre for Development and Environment (CDE), Université de Berne"
                        :description    "Collaborations et mandats de recherche sur les interactions entre les ODD et leur évaluation avec divers partenaires"
                        :link-label     "CDE Université de Berne"
                        :image-captions ["Services écosystémiques forestiers liés aux ODD"
                                         "Synthèses visuelles interactives pour l’utilisation des terres"]}
                       "sdsn-switzerland"
                       {:title          "SDSN Switzerland"
                        :host           "Sustainable Development Solutions Network"
                        :description    "Le réseau SDSN relie science, économie, société civile et administration publique afin de faire progresser l’Agenda 2030 en Suisse."
                        :link-label     "sdsn.ch"
                        :image-captions ["Dialogue multi-acteurs entre science, politique et société"
                                         "Trajectoires nationales pour l’Agenda 2030 en Suisse"]}
                       "gsdr-2019"
                       {:title          "Rapport mondial sur le développement durable (GSDR 2019)"
                        :host           "Groupe indépendant de scientifiques nommé par le Secrétaire général"
                        :description    "Synthèse systématique de la littérature et analyse de réseaux sur les arbitrages et synergies entre les ODD alimentant le rapport quadriennal de l’ONU rédigé par un groupe indépendant de scientifiques."
                        :link-label     "ONU GSDR 2019"
                        :image-captions ["Synthèse systématique sur les synergies et compromis"
                                         "Interactions entre ODD et synthèse en réseau de cycles vertueux"]}}}

    :publications {:title    "Publications"
                   :subtitle (fn [n] (str n " travaux (2019–2026)"))
                   :groups   {:peer-reviewed "Articles scientifiques évalués par les pairs"
                              :other         "Thèse et rapports politiques (sélection)"}}

    :more {:title    "Plus"
           :subtitle "Billets, outils interactifs et idées"
           :posts {"transport-mobility-shiny-dashboard"
                   {:kind    "Tableau de bord interactif · Shiny App"
                    :summary "Un tableau de bord interactif R Shiny présentant les résultats d’une enquête sur les perceptions publiques des systèmes de transport urbain en Suisse, les comportements de mobilité, les obstacles au report modal ainsi que le rôle de l’électrification et de l’automatisation."
                    :tags       ["Transport et mobilité" "R Shiny" "Données d’enquête"]
                    :link-label "Ouvrir l’application Shiny"}}}

    :footer {:colophon "Développé avec ClojureScript, re-frame et Shadow CLJS"}}

   :de
   {:nav {:tabs {:about        "Über mich"
                 :projects     "Projekte"
                 :publications "Publikationen"
                 :more         "Mehr"}
          :lang-group-label "Sprachauswahl"
          :primary-label    "Hauptnavigation"}

    :about {:headline        "Dr. in Geographie und nachhaltiger Entwicklung"
            :summary         "Ich bin eine interdisziplinäre Wissenschaftlerin mit 9 Jahren Erfahrung in der Zusammenarbeit zwischen Wissenschaft, Politik, internationalen Organisationen und Zivilgesellschaft für nachhaltigkeitsorientierte Forschung. In mehrsprachigen Umfeldern (FR/DE/EN) verbinde ich ausgeprägte analytische und digitale Kommunikationsfähigkeiten mit Erfahrung in der Zusammenarbeit an interdisziplinären oder Multi-Stakeholder-Projekten, der Moderation von Workshops und der Übersetzung komplexer wissenschaftlicher Erkenntnisse in politische Wirkung."
            :research-themes ["SDG-Interaktionen & Politikkohärenz"
                              "Städtische Mobilität & Verkehrsverlagerung"
                              "Nachhaltigkeitsdiskurse & NLP"
                              "Bayessche statistische Modellierung"
                              "Schnittstelle Wissenschaft–Politik"]
            :themes-label    "Forschungsschwerpunkte"
            :contact {:aria-section "Kontakt und akademische Profile"
                      :email        "E-Mail"
                      :orcid        "ORCID"
                      :scholar      "Google Scholar"
                      :github       "GitHub"}}

    :projects {:title            "Projekte"
               :subtitle         "Interdisziplinäre Zusammenarbeit an der Schnittstelle von Wissenschaft, Politik und Gesellschaft"
               :timeline-label   "Projektzeitstrahl, 2017 bis 2026"
               :prev-label       "Vorheriges Projekt"
               :next-label       "Nächstes Projekt"
               :outputs-label    "Publikationen"
               :carousel-prev    "Vorheriges Bild"
               :carousel-next    "Nächstes Bild"
               :view-publication "Zur Publikation"
               :duration-fmt     (fn [total-mos]
                                   (let [y (quot total-mos 12)
                                         m (rem total-mos 12)]
                                     (cond
                                       (and (pos? y) (pos? m)) (str y (if (= y 1) " Jahr, " " Jahre, ") m (if (= m 1) " Monat" " Monate"))
                                       (pos? y)                (str y (if (= y 1) " Jahr" " Jahre"))
                                       :else                   (str m (if (= m 1) " Monat" " Monate")))))
               :items {"sustainability-discourses"
                       {:title          "sustainability.discourses"
                        :host           "Digital Society Initiative (DSI), Universität Zürich"
                        :description    "Von Dr. Mario Angst geleitetes Projekt an der DSI zur Erforschung und Entwicklung von Tools, die städtische Nachhaltigkeitsdiskurse anhand digitaler Mediendaten erfassen."
                        :link-label     "sustainability.discourses.ch"
                        :image-captions ["Klimafreundliche städtische Mobilität & Verkehrsverlagerung"
                                         "Analyse städtischer Nachhaltigkeitsdiskurse aus digitalen Medien"]}
                       "cde-mandates"
                       {:title          "Projektakquise und Forschungsmandate am CDE"
                        :host           "Centre for Development and Environment (CDE), Universität Bern"
                        :description    "Zusammenarbeiten und Forschungsmandate zu SDG-Interaktionen und deren Evaluation mit verschiedenen Partnern"
                        :link-label     "CDE Universität Bern"
                        :image-captions ["Waldökosystemleistungen und ihre Verbindungen zu den SDGs"
                                         "Interaktive visuelle Synthesen für Landnutzungssysteme"]}
                       "sdsn-switzerland"
                       {:title          "SDSN Switzerland"
                        :host           "Sustainable Development Solutions Network"
                        :description    "Das Sustainable Development Solutions Network (SDSN) verbindet Wissenschaft, Wirtschaft, Zivilgesellschaft und öffentliche Verwaltung, um die Agenda 2030 in der Schweiz voranzubringen."
                        :link-label     "sdsn.ch"
                        :image-captions ["Multi-Stakeholder-Dialog zwischen Wissenschaft, Politik und Gesellschaft"
                                         "Nationale Pfade für die Agenda 2030 in der Schweiz"]}
                       "gsdr-2019"
                       {:title          "Globaler Nachhaltigkeitsbericht (GSDR 2019)"
                        :host           "Vom Generalsekretär ernannte unabhängige Wissenschaftlergruppe"
                        :description    "Systematische Literatursynthese und Netzwerkanalyse zu SDG-Zielkonflikten und Synergien als Grundlage für den alle vier Jahre erscheinenden UN-Bericht einer unabhängigen Wissenschaftlergruppe."
                        :link-label     "UN GSDR 2019"
                        :image-captions ["Systematische Literatursynthese zu Synergien und Zielkonflikten"
                                         "SDG-Interaktionen & Netzwerksynthese positiver Wechselwirkungen"]}}}

    :publications {:title    "Publikationen"
                   :subtitle (fn [n] (str n " Arbeiten (2019–2026)"))
                   :groups   {:peer-reviewed "Begutachtete Forschungsartikel"
                              :other         "Dissertation und Politikberichte (Auswahl)"}}

    :more {:title    "Mehr"
           :subtitle "Beiträge, interaktive Tools & Ideen"
           :posts {"transport-mobility-shiny-dashboard"
                   {:kind    "Interaktives Dashboard · Shiny App"
                    :summary "Ein interaktives R-Shiny-Dashboard zu Umfrageergebnissen über die öffentliche Wahrnehmung städtischer Verkehrssysteme in der Schweiz, Mobilitätsverhalten, Hindernisse der Verkehrsverlagerung sowie die Rolle von Elektrifizierung und Automatisierung."
                    :tags       ["Verkehr & Mobilität" "R Shiny" "Umfragedaten"]
                    :link-label "Shiny-App öffnen"}}}

    :footer {:colophon "Erstellt mit ClojureScript, re-frame & Shadow CLJS"}}})

(defn bundle [lang]
  (get translations lang (:en translations)))
