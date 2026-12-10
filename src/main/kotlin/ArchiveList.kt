class ArchiveList {
    val archives = mutableListOf<Archive>()

    fun addArchive(name: String) {
        val archive = Archive(name)
        archives.add(archive)
    }
}