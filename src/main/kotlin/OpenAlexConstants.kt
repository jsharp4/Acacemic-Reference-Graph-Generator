object OpenAlexConstants {
    enum class WorksFields(val fieldString: String) {
            ID("id"),
            DISPLAY_NAME("display_name"),
            PUBLICATION_YEAR("publication_year"),
            REFERENCES("referenced_works"),
            IDs("ids")
    }

    val params = QueryParameters(
            "https://api.openalex.org/works",
            searchTag = "?search=",
            selectTag = "&select=",
            perPageTag = "&per-page=",
            sortTag = "&sort="
    )

    enum class SortOptions(val fieldString: String) {
        RELEVANCE("relevance_score:desc"),
        CITATION_COUNT("cited_by_count:desc")
    }

}