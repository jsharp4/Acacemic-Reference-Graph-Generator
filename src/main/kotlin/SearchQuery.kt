interface SearchQuery {
    val queryType: SearchQueryType
    val queryStrings: List<String>
    val nestedQueries: List<SearchQuery>
}

abstract class AbstractSearchQuery(
    override val queryStrings: List<String>,
    override val nestedQueries: List<SearchQuery>
) : SearchQuery {
    override fun toString(): String {
        val stringsToAdd = mutableListOf<String>()
        stringsToAdd.addAll(queryStrings)
        stringsToAdd.addAll(nestedQueries.map { it.toString() })

        return "(" + stringsToAdd.joinToString(" $queryType ") + ")"
/*        if (queryStrings.isNotEmpty()) {
            val flatStringsJoined = queryStrings.joinToString(" ${this.queryType.name} ")
            baseString += flatStringsJoined
        }

        if (nestedQueries.isNotEmpty()) {
            val nestedQueriesJoined = nestedQueries.joinToString(") ${this.queryType.name} (")
            baseString += " ${this.queryType.name} (" + nestedQueriesJoined + ")"
        }
        return baseString*/
    }
}

enum class SearchQueryType(val value: String) {
    AND("AND"),
    OR("OR"),
    NOT("AND")
}

class AndSearchQuery(
    override val queryStrings: List<String> = emptyList(),
    override val nestedQueries: List<SearchQuery> = emptyList()
): AbstractSearchQuery(queryStrings, nestedQueries) {
    override val queryType = SearchQueryType.AND
}

class OrSearchQuery(
    override val queryStrings: List<String> = emptyList(),
    override val nestedQueries: List<SearchQuery> = emptyList()
): AbstractSearchQuery(queryStrings, nestedQueries) {
    override val queryType = SearchQueryType.OR
}



