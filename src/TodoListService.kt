import java.time.LocalDate
import java.util.Locale

class TodoListService {
    private val todoList: TodoList = TodoList()

    fun showAllTasks() {
        if (todoList.tasks.isEmpty()) {
            println("нет задач")
            return
        }
        todoList.tasks.forEach { printTask(it) }
    }

    fun addTask() {
        println("Введите данные: ")
        val id = (todoList.tasks.maxOfOrNull { it.id } ?: 0) + 1
        println("Введите title: ")
        val title = readln()
        println("Введите description: ")
        val description = readln()
        println("Введите category: ")
        val category = readln()
        println("Введите priority: ")
        val priority = Priority.valueOf(readln().uppercase())
        println("Введите dueDate: ")
        val dueDate = readln()
        val createdAt = LocalDate.now().toString()

        val task = Task(
            id,
            title,
            description,
            category,
            priority,
            dueDate,
            false,
            createdAt
        )
        todoList.add(task)
        println("Задача добавлена!")
    }

    fun searchTask() {
        println("Введите поиск по названию задачи (1): ")
        println("Введите поиск по категория (2): ")
        println("Введите поиск по приоритет (3): ")

        when (readln()) {
            "1" -> {
                println("Введите часть названия: ")
                val title = readln()
                val resTitle = todoList.tasks.filter { it.title.lowercase().contains(title) }
                printTasks(resTitle)
            }

            "2" -> {
                println("Введите категорию: ")
                val category = readln()
                val resCategory = todoList.tasks.filter { it.title.lowercase().contains(category) }
                printTasks(resCategory)
            }

            "3" -> {
                println("Доступные приоритеты: HIGH, MEDIUM, LOW")
                print("Введите приоритет: ")
                val priority = Priority.valueOf(readln().uppercase())
                val resPriority = todoList.tasks.filter { it.priority == priority }
                printTasks(resPriority)
            }
        }
    }

    fun makeComplete() {
        println("Введите id задачи: ")
        val id = readln().toInt()
        val task = todoList.tasks.find { it.id == id }
        if (task == null) {
            println("Задача не найдена")
            return
        }
        todoList.update(task.copy(isCompleted = true))
        println("Задача выполнена!")
    }

    fun deleteTask() {
        println("Введите id задачи: ")
        val id = readln().toInt()
        todoList.delete(id)
        println("Задача удалена")
    }

    fun stat() {
        val totalTasks = todoList.tasks.size
        val completeTask = todoList.tasks.count{it.isCompleted}
        val noCompleteTask = totalTasks - completeTask

        println("всего задач - ${totalTasks}")
        println("всего задач выполненых - ${completeTask}")
        println("всего задач не выполненых - ${noCompleteTask}")
    }

    fun printTask(task: Task) {
        println(
            """
            |----------------------------|
            ID: ${task.id}
            Название: ${task.title}
            Описание: ${task.description}
            Категория: ${task.category}
            Приоритет: ${task.priority}
            Дата выполнения: ${task.dueDate}
            Статус: ${if (task.isCompleted) "Выполнено" else "Не выполнено"}
            Создана: ${task.createdAt}
            |----------------------------|
            """
        )
    }

    fun printTasks(tasks : List<Task>)
    {
        if(tasks.isEmpty())
        {
            println("нет результата!")
        }
        println("результат: ")
        tasks.forEach { printTask(it) }
    }
}