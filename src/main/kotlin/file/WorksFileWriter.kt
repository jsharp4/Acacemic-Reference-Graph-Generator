package file

import kotlinx.serialization.json.Json
import work.Work
import java.io.File

interface WorksFileWriter {
    fun writeWorksFile(works: List<Work>, destinationFile: File)
}

class WorksFileWriterImpl : WorksFileWriter {
    override fun writeWorksFile(works: List<Work>, destinationFile: File) {
        works.forEach {
            destinationFile.appendText(Json.encodeToString(it) + "\n")
        }
    }
}