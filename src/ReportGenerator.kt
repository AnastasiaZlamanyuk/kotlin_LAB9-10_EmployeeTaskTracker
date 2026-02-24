interface ReportGenerator {
    fun generateReport(): String
}

fun main() {
    val reportGenerator: List<ReportGenerator> = listOf(
        Employee("Пупкин Виктор Степанович", "Продавец", 15000, 3),
        DevelopmentDepartment(),
    )
    for (i in reportGenerator) {
        println(i.generateReport())
        println()
    }
}