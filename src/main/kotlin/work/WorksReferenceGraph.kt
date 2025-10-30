package work

interface WorksReferenceGraph {
    fun pushWorks(vararg works: Work)

    fun getRefsOfWork(workId: String): Set<String>

    fun getKeys(): Set<String>
}

class WorksReferenceGraphImpl: WorksReferenceGraph {
    private val map = HashMap<String, Set<String>>()

    override fun pushWorks(vararg works: Work) {
        works.forEach {
            map.put(it.id, it.refs.toSet())
        }
    }

    override fun getRefsOfWork(workId: String): Set<String> {
        if (map.containsKey(workId)) {
            return map.get(workId)!!
        }
        return setOf()
    }

    override fun getKeys(): Set<String> {
        return map.keys
    }
}