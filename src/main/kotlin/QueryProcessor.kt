import kotlinx.serialization.json.JsonElement

interface QueryProcessor {
    fun processQueryResponse(response: QueryResponse)
}

class QueryProcessorImpl : QueryProcessor {
    override fun processQueryResponse(response: QueryResponse) {

    }

    private fun parseResponseToObject(response: JsonElement) {

    }

}