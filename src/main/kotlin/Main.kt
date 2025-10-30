import file.WorksFileWriterImpl
import kotlinx.coroutines.runBlocking
import work.ReferencesWorksGraphDisplayer
import work.Work
import work.WorksMap
import work.WorksMapImpl
import work.WorksReferenceGraph
import work.WorksReferenceGraphImpl
import java.io.File
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
fun main (vararg args: String) {

    val openAlexQueryExecutor = QueryExecutorImpl(
        OpenAlexConstants.params,
        RestAPICallerImpl()
    )

    val fortificationQuery = Query(
        AndSearchQuery(
            queryStrings = listOf("fortification", "supplement", "goiter")
        ),
        SelectedFields(listOf(
            OpenAlexConstants.WorksFields.DISPLAY_NAME.fieldString,
            OpenAlexConstants.WorksFields.PUBLICATION_YEAR.fieldString,
            OpenAlexConstants.WorksFields.REFERENCES.fieldString,
            OpenAlexConstants.WorksFields.ID.fieldString,
            OpenAlexConstants.WorksFields.IDs.fieldString,
        )),
        10,
        listOf(OpenAlexConstants.SortOptions.RELEVANCE)
    )

    val steviaDiabetesQuery: Query = Query(
        AndSearchQuery(
            nestedQueries = listOf(
                OrSearchQuery(
                    listOf("pyruvate", "pepck", "insulin", "diabetes")
                ),
                OrSearchQuery(listOf("steviol", "stevioside"))
            )
        ),
        selectedFields = SelectedFields(listOf(OpenAlexConstants.WorksFields.IDs.fieldString,
            OpenAlexConstants.WorksFields.DISPLAY_NAME.fieldString,
            OpenAlexConstants.WorksFields.PUBLICATION_YEAR.fieldString,
            OpenAlexConstants.WorksFields.REFERENCES.fieldString,
            OpenAlexConstants.WorksFields.ID.fieldString,)),
        resultsPerPage = 50,
        sortBy = listOf(OpenAlexConstants.SortOptions.RELEVANCE)
    )

    val spinachIntelligentPackagingQuery: Query = Query(
        AndSearchQuery(
            listOf("lettuce"),
            listOf(
                OrSearchQuery(listOf("intelligent packaging", "smart packaging"))
            )
        ),
            selectedFields = SelectedFields(listOf(OpenAlexConstants.WorksFields.IDs.fieldString,
                OpenAlexConstants.WorksFields.DISPLAY_NAME.fieldString,
                OpenAlexConstants.WorksFields.PUBLICATION_YEAR.fieldString,
                OpenAlexConstants.WorksFields.REFERENCES.fieldString,
                OpenAlexConstants.WorksFields.ID.fieldString,)),
            resultsPerPage = 50,
            sortBy = listOf(OpenAlexConstants.SortOptions.RELEVANCE)
        )

    val worksMap: WorksMap = WorksMapImpl()
    val worksReferenceGraph: WorksReferenceGraph = WorksReferenceGraphImpl()

    val worksFileWriter = WorksFileWriterImpl()

    runBlocking {
        val works = openAlexQueryExecutor.query(spinachIntelligentPackagingQuery).response
        //println(works)

        val fileName = "searches/${spinachIntelligentPackagingQuery.searchQuery}-${Clock.System.now()}"

        worksFileWriter.writeWorksFile(works, File(fileName))

        print(works.joinToString(" ") {
            it.ids.doi.toString()
        })

        worksMap.pushWorks(*works.toTypedArray())
        worksReferenceGraph.pushWorks(*works.toTypedArray())
        ReferencesWorksGraphDisplayer().displayGraph(worksMap, worksReferenceGraph)
    }



}
