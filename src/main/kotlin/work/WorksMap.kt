package work

interface WorksMap {
    fun pushWorks(vararg works: Work)

    fun getWorkOrNull(id: String): Work?
}

class WorksMapImpl: WorksMap {
    private val worksMap = HashMap<String, Work>()

    override fun pushWorks(vararg works: Work) {
        works.forEach { worksMap.put(it.id, it) }
    }

    override fun getWorkOrNull(id: String): Work? {
        return worksMap.get(id)
    }
}