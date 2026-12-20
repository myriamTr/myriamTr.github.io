(ns myriam.data)

(def profile
  {:name "Myriam Phạm-Truffert"
   :headline "PhD in Geography and Sustainable Development"
   :location "Zurich, Switzerland"
   :email "myriam.pham.truffert@gmail.com"
   :orcid "0000-0001-5848-8959"
   :orcid-url "https://orcid.org/0000-0001-5848-8959"
   :github-handle "myriamTr"
   :github-url "https://github.com/myriamTr"
   :scholar-url "https://scholar.google.com/citations?user=Mjo1Sv8AAAAJ&hl=en"
   :summary "I’m an interdisciplinary research scientist with 9 years of experience collaborating across academia, policy, international organisations and civil society for sustainability-oriented research. Thriving in multilingual environments (FR/DE/EN), I combine strong analytical and digital communication skills with experience collaborating on interdisciplinary or multi-stakeholder projects, facilitating workshops, and translating complex scientific insights into policy impact."
   :research-themes ["SDG Interactions & Policy Coherence"
                     "Urban Transport & Modal Shift"
                     "Sustainability Discourses & NLP"
                     "Bayesian Statistical Modelling"
                     "Science–Policy Interface"]})

(def projects
  [{:id "gsdr-2019"
    :short-label "GSDR 2019"
    :title "Global Sustainable Development Report (GSDR 2019)"
    :period "12/2017 – 12/2019"
    :start-year 2017
    :start-month 12
    :end-year 2019
    :end-month 12
    :host "Independent Group of Scientists appointed by the Secretary-General"
    :description "Systematic literature synthesis and network analysis of SDG trade-offs and synergies informing the quadrennial UN Global Sustainable Development Report written by an independent group of scientists."
    :url "https://sdgs.un.org/gsdr/gsdr2019"
    :link-label "UN GSDR 2019"
    :image {:src "images/projects/gsdr-synthesis.jpg"
            :alt "Open report book with botanical ribbons and balance scales symbolizing policy trade-offs"}
    :outputs ["phamtruffert2020interactions" "meletiou2019eurenewable"]}
   {:id "sdsn-switzerland"
    :short-label "SDSN CH"
    :title "SDSN Switzerland"
    :period "01/2020 – 02/2021"
    :start-year 2020
    :start-month 1
    :end-year 2021
    :end-month 2
    :host "Sustainable Development Solutions Network"
    :description "The Sustainable Development Solutions Network (SDSN) connects science, business, civil society, and public administration to advance the 2030 Agenda in Switzerland."
    :url "https://www.sdsn.ch/"
    :link-label "sdsn.ch"
    :image {:src "images/projects/sdsn-dialogue.jpg"
            :alt "Roundtable dialogue representing collaboration across science, policy, business, and civil society"}
    :outputs ["obrecht2021biodiversity"]}
   {:id "cde-mandates"
    :short-label "CDE Mandates"
    :title "Project acquisition work and research mandates at CDE"
    :period "01/2020 – 03/2023"
    :start-year 2020
    :start-month 1
    :end-year 2023
    :end-month 3
    :host "Centre for Development and Environment (CDE), University of Bern"
    :description "Collaboration and research mandates on SDG interactions and their evaluation with diverse partners"
    :url "https://www.cde.unibe.ch/"
    :link-label "CDE University of Bern"
    :image {:src "images/projects/cde-forest.jpg"
            :alt "Forest ecosystem cross-section illustration showing trees, soil, river, and interconnected nodes"}
    :outputs ["breu2020switzerland"
              "phamtruffert2023forest"
              "ehrensperger2024r4d"
              "martin2024interactive"]}
   {:id "sustainability-discourses"
    :short-label "sustainability.discourses"
    :title "sustainability.discourses"
    :period "09/2021 – 06/2026"
    :start-year 2021
    :start-month 9
    :end-year 2026
    :end-month 6
    :host "Digital Society Initiative (DSI), University of Zurich"
    :description "Project led by Dr. Mario Angst at the DSI that researched and developed tools tracking urban sustainability discourses based on digital media data."
    :url "https://sustainability.discourses.ch/"
    :link-label "sustainability.discourses.ch"
    :image {:src "images/projects/discourses-mobility.jpg"
            :alt "Green European street with tram, cyclists, and pedestrians symbolizing low-carbon urban mobility"}
    :outputs ["phamtruffert2026core"
              "angst2026narratives"
              "phamtruffert2025ditching"
              "phamtruffert2026dissertation"]}])

(def experience
  [{:role "PhD Candidate; Research Scientist"
    :org "Digital Society Initiative (DSI), University of Zurich (UZH)"
    :location "Zurich, CH"
    :period "09/2021 — 06/2026"}
   {:role "Research Scientist"
    :org "Centre for Development and Environment (CDE), University of Bern"
    :location "Bern, CH"
    :period "12/2017 — 03/2023"}
   {:role "Research Associate"
    :org "SDSN Switzerland"
    :location "Zurich, CH"
    :period "01/2020 — 02/2021"}
   {:role "Policy & Advocacy Intern"
    :org "WWF International"
    :location "Gland, CH"
    :period "04/2017 — 09/2017"}])

(def education
  [{:degree "PhD in Geography and Sustainable Development"
    :school "University of Bern"
    :period "09/2021 — 06/2026"}
   {:degree "Master in Social Sciences"
    :school "University of Zurich"
    :period "08/2013 — 01/2017"}
   {:degree "Bachelor in Anthropology and East Asian Studies"
    :school "University of Montreal"
    :period "09/2010 — 08/2013"}])

(def programming-tools
  ["R (Bayesian Modelling / brms)"
   "Python"
   "Social Network Analysis"
   "Git"
   "LaTeX"
   "Markdown"
   "Zotero"
   "Antigravity"])

(def posts
  [{:id "transport-mobility-shiny-dashboard"
    :date "2026"
    :kind "Interactive Dashboard · Shiny App"
    :title "Sustainable transport development in your city"
    :summary "An interactive R Shiny dashboard exploring survey results on public perceptions of Swiss urban transport systems, mobility behaviours, obstacles to modal shift, and the role of electrification and automation."
    :tags ["Transport & Mobility" "R Shiny" "Survey Data"]
    :url "https://myriam-pham-truffert.shinyapps.io/survey_data_app/"
    :link-label "Open Shiny App"}])

(def publications
  [;; =========================================================================
   ;; Peer-reviewed research articles (8)
   ;; =========================================================================
   {:id "phamtruffert2026core"
    :index 8
    :category :peer-reviewed
    :bib-type "article"
    :first-author? true
    :year 2026
    :authors "Pham-Truffert M and Angst M"
    :title "Core-periphery divide: Perceived obstacles to modal shift in Swiss urban transport systems along the urban gradient"
    :venue "Environmental Research: Infrastructure and Sustainability"
    :doi "10.1088/2634-4505/ae8dfb"
    :url "https://doi.org/10.1088/2634-4505/ae8dfb"
    :topics ["Urban Mobility"]
    :related-resources [{:type :replication
                         :label "Replication files"
                         :detail "Zenodo · DOI: 10.5281/zenodo.19823181"
                         :url "https://doi.org/10.5281/zenodo.19823181"}]}

   {:id "angst2026narratives"
    :index 7
    :category :peer-reviewed
    :bib-type "article"
    :first-author? false
    :year 2026
    :authors "Angst M, Müller NN, Walker V and Pham-Truffert M"
    :title "How policy narratives shape sustainability governance: a case study of urban transport policy discourse"
    :venue "Policy & Politics"
    :volume "1"
    :number "aop"
    :pages "1–30"
    :doi "10.1332/03055736Y2025D000000084"
    :url "https://doi.org/10.1332/03055736Y2025D000000084"
    :topics ["Urban Mobility" "Discourse & Governance"]
    :related-resources [{:type :replication
                         :label "Replication files"
                         :detail "Zenodo · DOI: 10.5281/zenodo.17801344"
                         :url "https://doi.org/10.5281/zenodo.17801344"}]}

   {:id "phamtruffert2025ditching"
    :index 6
    :category :peer-reviewed
    :bib-type "article"
    :first-author? true
    :year 2025
    :authors "Pham-Truffert M, Angst M, Breu T and Santos MJ"
    :title "Citizens ditching cars: how do assessments of SDG interactions predict a modal shift towards low-carbon urban transport choices?"
    :venue "Environmental Research Letters"
    :volume "20"
    :number "8"
    :pages "084029"
    :doi "10.1088/1748-9326/ade817"
    :url "https://doi.org/10.1088/1748-9326/ade817"
    :topics ["Urban Mobility" "SDG Interactions"]
    :related-resources [{:type :replication
                         :label "Replication files"
                         :detail "Zenodo · DOI: 10.5281/zenodo.15826874"
                         :url "https://doi.org/10.5281/zenodo.15826874"}]}

   {:id "ehrensperger2024r4d"
    :index 5
    :category :peer-reviewed
    :bib-type "article"
    :first-author? false
    :year 2024
    :authors "Ehrensperger A, Adoyo B, ..., Pham-Truffert M, ... and Zaehringer JG"
    :title "How R4D projects interact with the SDGs: an analysis of the links between sustainable land use projects across the Global South and the SDG targets"
    :venue "Global Sustainability"
    :volume "7"
    :pages "e47"
    :doi "10.1017/sus.2024.42"
    :url "https://doi.org/10.1017/sus.2024.42"
    :topics ["SDG Interactions" "Biodiversity & Land Use"]}

   {:id "martin2024interactive"
    :index 4
    :category :peer-reviewed
    :bib-type "article"
    :first-author? false
    :year 2024
    :authors "Martin DA, Pham-Truffert M, ... and Heinimann A"
    :title "Interactive visual syntheses for social-ecological systems understanding"
    :venue "Socio-Environmental Systems Modelling"
    :volume "6"
    :pages "18637"
    :doi "10.18174/sesmo.18637"
    :url "https://doi.org/10.18174/sesmo.18637"
    :topics ["Biodiversity & Land Use" "Open Data & Tools"]
    :related-resources [{:type :visual-synthesis
                         :label "Visual synthesis"
                         :detail "Wyss Academy for Nature · visualsynthesis.wyssacademy.org"
                         :url "https://visualsynthesis.wyssacademy.org/"}]}

   {:id "phamtruffert2023forest"
    :index 3
    :category :peer-reviewed
    :bib-type "article"
    :first-author? true
    :year 2023
    :authors "Pham-Truffert M and Pfund J-L"
    :title "Linking Forest Ecosystem Services to the SDGs: Semi-quantitative Mapping of Perceptions towards Integrated Decision-making"
    :venue "Environmental Management"
    :doi "10.1007/s00267-023-01915-9"
    :url "https://doi.org/10.1007/s00267-023-01915-9"
    :topics ["SDG Interactions" "Biodiversity & Land Use"]}

   {:id "breu2020switzerland"
    :index 2
    :category :peer-reviewed
    :bib-type "article"
    :first-author? false
    :year 2020
    :authors "Breu T, ..., Pham-Truffert M, ... and Bader C"
    :title "Where to begin? Defining national strategies for implementing the 2030 Agenda: the case of Switzerland"
    :venue "Sustainability Science"
    :doi "10.1007/s11625-020-00856-0"
    :url "https://doi.org/10.1007/s11625-020-00856-0"
    :topics ["SDG Interactions" "Discourse & Governance"]}

   {:id "phamtruffert2020interactions"
    :index 1
    :category :peer-reviewed
    :bib-type "article"
    :first-author? true
    :year 2020
    :authors "Pham-Truffert M, Metz F, Fischer M, Rueff H and Messerli P"
    :title "Interactions among Sustainable Development Goals: Knowledge for identifying multipliers and virtuous cycles"
    :venue "Sustainable Development"
    :volume "28"
    :number "5"
    :pages "1236–1250"
    :doi "10.1002/sd.2073"
    :url "https://doi.org/10.1002/sd.2073"
    :topics ["SDG Interactions"]
    :related-resources [{:type :datablog
                         :label "Knowledge for Sustainable Development"
                         :detail "Interactive repository of SDG interactions · CDEdatablog"
                         :url "https://datablog.cde.unibe.ch/index.php/2019/08/29/sdg-interactions/"}]}

   ;; =========================================================================
   ;; Dissertations & Policy Reports (4)
   ;; =========================================================================
   {:id "phamtruffert2026dissertation"
    :category :other
    :bib-type "phdthesis"
    :first-author? true
    :year 2026
    :authors "Pham-Truffert M"
    :title "Public perceptions of SDG interactions in Swiss urban transport systems and the systemic role of technology"
    :venue "Inaugural dissertation of the Faculty of Science, University of Bern"
    :publisher "University of Bern"
    :url (str "https://boris-portal.unibe.ch/entities/thesis/"
              "bf255ad0-72ed-43aa-a18b-4ea271502d35")
    :topics ["Urban Mobility" "SDG Interactions"]}

   {:id "arnold2026winds"
    :category :other
    :bib-type "techreport"
    :first-author? false
    :year 2026
    :authors "Arnold R, Berhanu D, Cretier A, Pham-Truffert M, & Yaffa A"
    :title "Winds of competing interests: A dialogue to navigate the commons in the energy transition"
    :venue "International Graduate School North-South (IGS North-South), Bern, Switzerland"
    :doi "10.48620/101557"
    :url "https://doi.org/10.48620/101557"
    :topics ["Discourse & Governance" "Biodiversity & Land Use"]}

   {:id "obrecht2021biodiversity"
    :category :other
    :bib-type "techreport"
    :first-author? false
    :year 2021
    :authors "Obrecht A, Pham-Truffert M, Spehn E, Payne D, ... and de Bremond A"
    :title "Achieving the SDGs with Biodiversity"
    :venue "Swiss Academies Factsheets (Vol. 16, Number 1). Swiss Academies of Arts and Sciences"
    :doi "10.5281/zenodo.4457298"
    :url (str "https://scnat.ch/en/uuid/i/"
              "d67fa591-6ef6-5e16-a770-f2347cb250f7-"
              "Achieving_the_SDGs_with_Biodiversity")
    :topics ["SDG Interactions" "Biodiversity & Land Use"]
    :related-resources
    [{:type :fr
      :label "Atteindre les ODD avec la biodiversité"
      :detail "SCNAT Factsheet · Version française"
      :url (str "https://scnat.ch/fr/uuid/i/"
                "d67fa591-6ef6-5e16-a770-f2347cb250f7-"
                "Atteindre_les_ODD_avec_la_biodiversit%C3%A9")}
     {:type :de
      :label "Mit Biodiversität die SDGs erreichen"
      :detail "SCNAT Factsheet · Deutsche Version"
      :url (str "https://scnat.ch/de/uuid/i/"
                "d67fa591-6ef6-5e16-a770-f2347cb250f7-"
                "Mit_Biodiversit%C3%A4t_die_SDGs_erreichen")}]}

   {:id "meletiou2019eurenewable"
    :category :other
    :bib-type "techreport"
    :first-author? false
    :year 2019
    :authors "Meletiou A, Grace M, Darbi M, Pham-Truffert M, Locher-Krause K & Rueff H"
    :title "EU renewable energy policies, global biodiversity, and the UN SDGs"
    :venue "Centre for Ecology & Hydrology (EKLIPSE Report), Wallingford, United Kingdom"
    :url "https://eklipse.eu/wp-content/uploads/website_db/Request/Energy/Energy_Report.pdf"
    :topics ["SDG Interactions" "Biodiversity & Land Use"]}])
