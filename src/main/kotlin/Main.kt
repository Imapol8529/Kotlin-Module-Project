private val menuManager = MenuManager()

val items = listOf(
    "Создать архив" to {
        menuManager.createArchive()
        startMenu()
    },
    "Выбрать архив" to {
        menuManager.viewArchivesList()
    },
    "Выход" to {
        closeProgram()
    }
)

fun main() {
    startMenu()
}

fun startMenu() {
    menuManager.showMenu("\nГЛАВНОЕ МЕНЮ", items)
}

fun closeProgram() {
    println("\nЗавершение программы")
    return
}

