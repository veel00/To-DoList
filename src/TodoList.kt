import java.io.File

class TodoList {
    private val file = File("tasks.txt")
    val tasks = mutableListOf<Task>()

    init {
        loadFile()
    }

    fun loadFile() {
        if (!file.exists()) {
            return
        }

        file.readLines().forEach { line ->
            val l = line.split("|")
            tasks.add(
                Task(
                    id = l[0].toInt(),
                    title = l[1],
                    description = l[2],
                    category = l[3],
                    priority = Priority.valueOf(l[4]),
                    dueDate = l[5],
                    isCompleted = l[6].toBoolean(),
                    createdAt = l[7]
                )
            )
        }
    }

    fun save() {
        file.writeText(tasks.joinToString("\n") {
            "${it.id}|" +
                    "${it.title}|" +
                    "${it.description}|" +
                    "${it.category}|" +
                    "${it.priority}|" +
                    "${it.dueDate}|" +
                    "${it.isCompleted}|" +
                    it.createdAt
        })
    }

    fun add(task: Task)
    {
        tasks.add(task)
        save()
    }

    fun delete(id: Int)
    {
        tasks.removeIf { it.id == id }
        save()
    }

    fun update(task: Task)
    {
        val index = tasks.indexOfFirst { it.id == task.id }
        tasks[index] = task
        save()
    }
}

