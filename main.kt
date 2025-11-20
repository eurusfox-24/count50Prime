/**
 * A base class for all employees.
 * The 'name' property is public so it can be accessed from anywhere.
 * The 'baseSalary' is protected, accessible only to this class and its subclasses.
 */
open class Employee(
    val name: String,
    protected val baseSalary: Double
) {
    open fun calculateSalary(): Double = baseSalary
}

/**
 * A subclass for full-time employees that adds a bonus.
 */
class FullTimeEmployee(
    name: String,
    baseSalary: Double,
    private val bonus: Double
) : Employee(name, baseSalary) {
    override fun calculateSalary(): Double = super.calculateSalary() + bonus
}

/**
 * A subclass for part-time employees that earns based on hours worked.
 */
class PartTimeEmployee(
    name: String,
    baseSalary: Double,
    private val hourlyRate: Double,
    private val hoursWorked: Double
) : Employee(name, baseSalary) {
    override fun calculateSalary(): Double = hourlyRate * hoursWorked
}

fun main() {
    // Create instances of different employee types.
    val alice = FullTimeEmployee(name = "Alice", baseSalary = 80000.0, bonus = 5000.0)
    val bob = FullTimeEmployee(name = "Bob", baseSalary = 75000.0, bonus = 7500.0)
    val charlie = PartTimeEmployee(name = "Charlie", baseSalary = 0.0, hourlyRate = 50.0, hoursWorked = 800.0)
    val diana = PartTimeEmployee(name = "Diana", baseSalary = 0.0, hourlyRate = 60.0, hoursWorked = 450.0)

    // Store employees in a list and associate them with their calculated salaries.
    val employeeSalaries = listOf(alice, bob, charlie, diana)
        .associateBy({ it }, { it.calculateSalary() })

    // Loop through the map and display each employee’s salary.
    println("--- Employee Salary Report ---")
    for ((employee, salary) in employeeSalaries) {
        println("Employee: ${employee.name}, Total Salary: $%,.2f".format(salary))
    }
}
