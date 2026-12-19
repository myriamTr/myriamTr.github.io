(ns myriam.bibtex
  (:require [clojure.string :as str]))

(defn entry->bibtex
  "Serializes a publication map into a clean BibTeX string."
  [{:keys [id bib-type category title authors year venue volume number pages doi url publisher]}]
  (let [btype (or bib-type
                  (case category
                    :peer-reviewed "article"
                    "misc"))
        fields (cond-> [["title" title]
                        ["author" authors]
                        ["year" (str year)]]
                 (and venue (= btype "article"))      (conj ["journal" venue])
                 (and venue (not= btype "article"))   (conj ["howpublished" venue])
                 (not (str/blank? volume))            (conj ["volume" volume])
                 (not (str/blank? number))            (conj ["number" number])
                 (not (str/blank? pages))             (conj ["pages" pages])
                 (not (str/blank? publisher))         (conj ["publisher" publisher])
                 (not (str/blank? doi))               (conj ["doi" doi])
                 (and (str/blank? doi)
                      (not (str/blank? url)))         (conj ["url" url]))
        rendered-fields (->> fields
                             (remove #(str/blank? (second %)))
                             (map (fn [[k v]] (str "  " k " = {" v "}")))
                             (str/join ",\n"))]
    (str "@" btype "{" id ",\n" rendered-fields "\n}")))

(defn export-all-bibtex
  "Exports a collection of publication maps into a single .bib string."
  [pubs]
  (->> pubs
       (map entry->bibtex)
       (str/join "\n\n")))

(defn- read-balanced-braces
  "Reads a {...} value starting after opening brace, handling nested braces."
  [s start-idx]
  (loop [i start-idx
         depth 1
         acc []]
    (if (>= i (count s))
      [(str/trim (apply str acc)) i]
      (let [ch (.charAt s i)]
        (cond
          (= ch "{") (recur (inc i) (inc depth) (conj acc ch))
          (= ch "}") (if (= depth 1)
                       [(str/trim (apply str acc)) (inc i)]
                       (recur (inc i) (dec depth) (conj acc ch)))
          :else      (recur (inc i) depth (conj acc ch)))))))

(defn- read-quoted
  "Reads a \"...\" value starting after opening quote."
  [s start-idx]
  (loop [i start-idx
         escaped? false
         acc []]
    (if (>= i (count s))
      [(str/trim (apply str acc)) i]
      (let [ch (.charAt s i)]
        (cond
          escaped?        (recur (inc i) false (conj acc ch))
          (= ch "\\")     (recur (inc i) true (conj acc ch))
          (= ch "\"")     [(str/trim (apply str acc)) (inc i)]
          :else           (recur (inc i) false (conj acc ch)))))))

(defn- parse-fields
  "Parses key = {value} / \"value\" / bareword pairs inside a BibTeX entry body."
  [body]
  (let [n (count body)]
    (loop [i 0
           fields {}]
      (if (>= i n)
        fields
        (let [rem-str (subs body i)
              m (re-find #"^[\s,]*([A-Za-z0-9_:-]+)\s*=\s*" rem-str)]
          (if-not m
            fields
            (let [k (keyword (str/lower-case (second m)))
                  val-start (+ i (count (first m)))]
              (if (>= val-start n)
                fields
                (let [first-ch (.charAt body val-start)
                      [val next-i]
                      (cond
                        (= first-ch "{")  (read-balanced-braces body (inc val-start))
                        (= first-ch "\"") (read-quoted body (inc val-start))
                        :else             (let [bm (re-find #"^[^,\s\}]+" (subs body val-start))
                                                w (or bm "")]
                                            [w (+ val-start (count w))]))]
                  (recur next-i (assoc fields k (str/replace val #"\s+" " "))))))))))))

(defn- bib-type->category [btype]
  (case (str/lower-case btype)
    "article" :peer-reviewed
    ("dataset" "misc" "software") :data
    :other))

(defn- clean-tex [s]
  (when s
    (-> s
        (str/replace #"[\{\}]" "")
        (str/replace #"--+" "–")
        str/trim)))

(defn parse-bibtex
  "Parses a raw .bib string into normalized publication maps compatible with the UI."
  [raw-bib]
  (let [n (count raw-bib)]
    (loop [i 0
           entries []]
      (let [at-idx (.indexOf raw-bib "@" i)]
        (if (neg? at-idx)
          entries
          (let [rem-str (subs raw-bib at-idx)
                hdr (re-find #"^@([A-Za-z]+)\s*\{\s*([^,\s]+)\s*," rem-str)]
            (if-not hdr
              (recur (inc at-idx) entries)
              (let [btype (str/lower-case (nth hdr 1))
                    cite-key (nth hdr 2)
                    body-start (+ at-idx (count (first hdr)))
                    [body next-i] (read-balanced-braces raw-bib body-start)
                    f (parse-fields body)
                    doi (clean-tex (:doi f))
                    url (or (clean-tex (:url f))
                            (when-not (str/blank? doi)
                              (str "https://doi.org/" doi)))
                    year-num (js/parseInt (or (:year f) "0") 10)]
                (recur next-i
                       (conj entries
                             {:id cite-key
                              :bib-type btype
                              :category (bib-type->category btype)
                              :year (if (js/isNaN year-num) (:year f) year-num)
                              :title (clean-tex (or (:title f) "Untitled"))
                              :authors (clean-tex (or (:author f) ""))
                              :venue (clean-tex (or (:journal f)
                                                    (:booktitle f)
                                                    (:howpublished f)
                                                    (:school f)
                                                    (:institution f)
                                                    (:publisher f)
                                                    ""))
                              :volume (clean-tex (:volume f))
                              :number (clean-tex (:number f))
                              :pages (clean-tex (:pages f))
                              :doi doi
                              :url url
                              :topics ["Imported BibTeX"]}))))))))))
