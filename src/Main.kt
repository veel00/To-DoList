fun main() {
    val todo = TodoListService()

    while (true) {
        println("=== TO-DO LIST ===")
        println("1. Показать все задачи")
        println("2. Добавить задачу")
        println("3. Найти задачу")
        println("4. Отметить как выполненную")
        println("5. Удалить задачу")
        println("6. Статистика")
        println("0. Выход")
        print("Выберите действие: ")

        when (readlnOrNull().orEmpty().trim()) {
            "1" -> {
                todo.showAllTasks()
            }

            "2" -> {
                todo.addTask()
            }

            "3" -> {
                todo.searchTask()
            }

            "4" -> {
                todo.makeComplete()
            }

            "5" -> {
               todo.deleteTask()
            }

            "6" -> {
                todo.stat()
            }

            "0" -> {
                println("До свидания!")
                break
            }
        }
        println()
    }
}