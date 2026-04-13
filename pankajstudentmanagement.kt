data class Student(
    val id: Int,
    val name: String,
    var attendance: String = "Not Marked"
)

fun main() {
    val students = mutableListOf<Student>()

    while (true) {
        println("\n--- Student Attendance Management System ---")
        println("1. Add Student")
        println("2. Mark Attendance")
        println("3. View Attendance")
        println("4. Search Student")
        println("5. Exit")
        print("Enter your choice: ")

        when (readLine()?.toIntOrNull()) {

            1 -> {
                print("Enter Student ID: ")
                val id = readLine()?.toIntOrNull() ?: continue

                print("Enter Student Name: ")
                val name = readLine() ?: continue

                students.add(Student(id, name))
                println("Student added successfully!")
            }

            2 -> {
                print("Enter Student ID to mark attendance: ")
                val id = readLine()?.toIntOrNull() ?: continue

                val student = students.find { it.id == id }

                if (student != null) {
                    print("Enter attendance (Present/Absent): ")
                    student.attendance = readLine() ?: "Not Marked"
                    println("Attendance marked successfully!")
                } else {
                    println("Student not found!")
                }
            }

            3 -> {
                println("\n--- Attendance Report ---")
                for (student in students) {
                    println("ID: ${student.id}, Name: ${student.name}, Attendance: ${student.attendance}")
                }
            }

            4 -> {
                print("Enter Student ID to search: ")
                val id = readLine()?.toIntOrNull() ?: continue

                val student = students.find { it.id == id }
                if (student != null) {
                    println("ID: ${student.id}")
                    println("Name: ${student.name}")
                    println("Attendance: ${student.attendance}")
                } else {
                    println("Student not found!")
                }
            }

            5 -> {
                println("Exiting system... Thank you!")
                break
            }

            else -> println("Invalid choice! Please try again.")
        }
    }
}
