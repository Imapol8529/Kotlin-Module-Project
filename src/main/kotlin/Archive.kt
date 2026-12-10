data class Archive(var name: String) {
    val notes = mutableListOf<Note>()

    fun addNote(name: String, text: String) {
        val note = Note(name, text)
        notes.add(note)
        println("Заметка [$name] успешно создана")
    }
}
