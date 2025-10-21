fun main() {
    val students = mutableListOf<Student>()

    while (true) {
        print("Enter student name (or 'quit' to exit): ")
        val name = readlnOrNull()?.trim().orEmpty()
        if (name.equals("quit", ignoreCase = true)) break

        print("Enter student ID: ")
        val id = readlnOrNull()?.trim().orEmpty()

        print("Enter course: ")
        val course = readlnOrNull()?.trim().orEmpty()

        print("Enter mark: ")
        val markInput = readlnOrNull()?.trim().orEmpty()
        val mark = markInput.toDoubleOrNull() ?: 0.0

        val student = Student(id, name, course, mark)
        students.add(student)
    }

    println("\n=== Student Details ===")
    students.forEach { println(it) }
}