import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import work.Work

interface QueryExecutor {
    suspend fun query(query: Query  ): QueryResponse
}

data class QueryResponse(
    val response: List<Work>
)

data class QueryParameters(
    val url: String,
    val searchTag: String,
    val selectTag: String,
    val perPageTag: String,
    val sortTag: String,
)

data class Query(
    val searchQuery: SearchQuery,
    val selectedFields: SelectedFields,
    val resultsPerPage: Int,
    val sortBy: List<OpenAlexConstants.SortOptions>
)

data class SelectedFields(val fields: List<String>) {
    override fun toString(): String {
        return fields.joinToString(",")
    }
}

class QueryExecutorImpl(
    val queryParams: QueryParameters,
    val restApiCaller: RestAPICaller
) : QueryExecutor {

    private fun constructUrlString(queryParams: QueryParameters, query: Query): String {
        val fullSearchString = queryParams.url + queryParams.searchTag + query.searchQuery

        val fullSearchStringWithSelectedFields = fullSearchString + queryParams.selectTag + query.selectedFields

        val fullSearchStringWithPaging = fullSearchStringWithSelectedFields + queryParams.perPageTag + query.resultsPerPage

        val fullSearchStringWithSorting = fullSearchStringWithPaging + queryParams.sortTag +
                query.sortBy.joinToString(",") {
                    it.fieldString
                }

        return fullSearchStringWithSorting.replace(" ", "%20")
    }

    override suspend fun query(query: Query): QueryResponse {
        val formattedUrl = constructUrlString(queryParams, query)

        println(formattedUrl)

        return QueryResponse(restApiCaller.getRequest(formattedUrl))
    }
}