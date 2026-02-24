class Employee(
    fullName: String,
    position: String,
    salary: Int,
    yearsOfExperience: Int
) : ReportGenerator {
    var fullName: String = fullName
        get() = field
    var position: String = position
        get() = field
    var salary: Int = salary
        get() = field
        set(value) {
            if (value < 0) {
                println("Вы ввели отрицательное число -> значение стало 0")
                field = 0
            } else {
                field = value
            }
        }
    var yearsOfExperience: Int = yearsOfExperience
        get() = field
        set(value) {
            if (value > 50) {
                field = 50
            } else {
                field = value
            }
        }

    override fun generateReport(): String {
        return "Данные о сотруднике\n ФИО: $fullName\n Должность: $position\n Зарплата: $salary\n Опыт работы: $yearsOfExperience"
    }
}

fun main() {
    val employee = Employee("Пупкин Виктор Степанович", "Продавец", 15000, 3)
    println("Данные сотрудника:")
    println("ФИО: ${employee.fullName}")
    println("Должность: ${employee.position}")
    println("Зарплата: ${employee.salary}")
    println("Опыт работы: ${employee.yearsOfExperience}")
    println()
    println("Проверка с неккоректными данными")
    employee.salary = -200000
    employee.yearsOfExperience = 100
    println("Зарплата: ${employee.salary}")
    println("Опыт работы: ${employee.yearsOfExperience}")
}