package work

import org.graphstream.graph.Graph
import org.graphstream.graph.implementations.SingleGraph
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.min

class ReferencesWorksGraphDisplayer {

    companion object {
        val styleSheet = """
            node {
                fill-mode: dyn-plain;         /* dynamic color interpolation */
                fill-color: blue, red;        /* gradient from blue (0) to red (1) */
                size: 20px;                   /* optional */
                text-alignment: under;        /* optional */
            }
            edge {
                shape: line;                  /* edges stay default color/gray */
            }
            """.trimIndent()
    }
    fun displayGraph(map: WorksMap,
                     graph: WorksReferenceGraph,
                     ignoreItemsWithNoRefs: Boolean = true
    ) {
        System.setProperty("org.graphstream.ui", "swing")
        val displayGraph: Graph = SingleGraph("References Graph")

        val keysToGraph = getKeysToGraph(graph, ignoreItemsWithNoRefs)
        keysToGraph.forEach { key ->
            val node = displayGraph.addNode(key)
            val relativeAge = max(((map.getWorkOrNull(node.id)!!.publicationYear.toFloat() - 2000) / 25.0f), 0f)
            node.setAttribute("ui.color", relativeAge)
            node.setAttribute("ui.label", map.getWorkOrNull(node.id)!!.title
                .slice(0..min(30, map.getWorkOrNull(node.id)!!.title.length - 1)))
        }

        //val refsWithNodes = HashSet<String>()

        graph.getKeys().forEach { key ->
            graph.getRefsOfWork(key).forEach { ref ->
                //if (!keysToGraph.contains(ref) && !refsWithNodes.contains(ref)) {
                if (keysToGraph.contains(ref)) {
                    //displayGraph.addNode(ref)
                    //refsWithNodes.add(ref)
                //}
                displayGraph.addEdge("$key-$ref", key, ref)
                }
            }
        }

//        displayGraph.nodes().forEach { node ->
//            val relativeAge = (map.getWorkOrNull(node.id)!!.publicationYear.toFloat() - 1950) / 75.0f
//            node.setAttribute("ui.color", relativeAge)
//            node.setAttribute("ui.label", map.getWorkOrNull(node.id)!!.title)
//        }
        assignCoordinatesByYear(keysToGraph, map, displayGraph)
        displayGraph.setAttribute("ui.stylesheet", styleSheet)
        val viewer = displayGraph.display(false)
        val view = viewer.defaultView
        view.camera.viewPercent = 1.0

    }

    private fun getKeysToGraph(graph: WorksReferenceGraph, ignoreItemsWithNoRefs: Boolean): Set<String> {
        return if (ignoreItemsWithNoRefs) {
            graph.getKeys().filter {
                    key -> graph.getRefsOfWork(key).isNotEmpty()
            }.toSet()
        } else {
            graph.getKeys()
        }
    }

    private fun assignCoordinatesByYear(keysToGraph: Set<String>, worksMap: WorksMap, displayGraph: Graph) {
        val worksByYear = keysToGraph.groupBy {
            val year = worksMap.getWorkOrNull(it)!!.publicationYear
            (year / 3) * 3
        }

        val sortedWorksByYear = worksByYear.keys.sortedDescending()

        val totalYears = sortedWorksByYear.size
        val yStep = 1.0 / max(totalYears - 1, 1)
        val xSteps: Map<Int, Double> = worksByYear.entries.associate { (key, value) ->
            key to (1.0 / max(value.size - 1, 1))
        }

        sortedWorksByYear.forEachIndexed {
            rowIndex, year ->
            val works = worksByYear[year]
            val y = 1.0 - rowIndex * yStep
            works!!.forEachIndexed { colIndex, workKey ->
                val x = colIndex * xSteps[year]!!
                val node = displayGraph.getNode(workKey)
                node.setAttribute("xyz", x, y, 0)
            }
            val legendNodeId = "legend-$year"
            val legendLabel = "${year}–${year + 2}"
            val legendNode = displayGraph.addNode(legendNodeId)
            legendNode.setAttribute("ui.label", legendLabel)
            legendNode.setAttribute("xyz", -0.5, y, 0)
            legendNode.setAttribute("ui.style", "fill-color: white; size: 0px; text-size: 18px;")
        }

    }
}