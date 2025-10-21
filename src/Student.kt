data class Student(
    val id: String,
    val name: String,
    val course: String,
    val mark: Double
) {
    override fun toString(): String {
        return "Student ID: $id\nName: $name\nCourse: $course\nMark: $mark\n"
    }
}