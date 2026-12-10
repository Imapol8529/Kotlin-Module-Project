import java.util.Scanner

class MenuManager {
    private val scanner = Scanner(System.`in`)
    private val archiveList = ArchiveList()

    fun showMenu(title: String, list: List<Pair<String, () -> Unit>>) {
        while (true) {
            println(title)
            list.forEachIndexed { index, (name, _) ->
                println("$index. $name")
            }
            println("Введите номер")
            val input = scanner.nextLine().toIntOrNull()
            if (input != null && input in list.indices) {
                list[input].second()
                break
            } else
                println("Неправильно выбран номер")
        }
    }

    fun showArchiveMenu(archive: Archive) {
        val menuItems = listOf(
            "Создать заметку" to {
                createNote(archive)
                showArchiveMenu(archive)
            },
            "Посмотреть заметки" to {
                viewNoteList(archive)
            },
            "Назад к списку архивов" to {
                viewArchivesList()
            }
        )
        showMenu("\nАРХИВ: ${archive.name.uppercase()}", menuItems)
    }

    fun viewArchivesList() {
        if ((archiveList.archives.isEmpty())) {
            println("\nСписок архивов пуст\n")
            startMenu()
        } else {
            val archiveItems = archiveList.archives.mapIndexed { _, archive ->
                archive.name to { showArchiveMenu(archive) }
            } + ("Назад в главное меню" to { startMenu() })
            showMenu("\nВЫБЕРИТЕ АРХИВ:", archiveItems)
        }
    }

    fun viewNoteList(archive: Archive) {
        if (archive.notes.isEmpty()) {
            println("\nСписок заметок пуст\n")
            showArchiveMenu(archive)
        } else {
            val noteItems = archive.notes.mapIndexed { _, note ->
                note.name to {
                    showNote(note)
                    viewNoteList(archive)
                }
            } + ("Назад к списку архивов" to { viewArchivesList() })
            showMenu("\nСПИСОК ЗАМЕТОК", noteItems)
        }
    }

    fun createArchive() {
        println("Введите название архива")
        val input = scanner.nextLine()
        if (!input.isBlank()) {
            archiveList.addArchive(input)
            println("\nАрхив [$input] создан\n")
        } else
            println("\nНазвание не может быть пустым\n")
    }

    fun createNote(archive: Archive) {
        print("Введите название заметки:")
        val title = scanner.nextLine()
        print("Введите текст заметки:")
        val content = scanner.nextLine()
        if (title.isNotBlank() && content.isNotBlank()) {
            archive.addNote(title, content)
        } else {
            println("\nНазвание и текст не могут быть пустыми\n")
        }
    }

    private fun showNote(note: Note) {
        println("\n")
        println("Название: ${note.name}")
        println("Текст: ${note.text}")
    }
}