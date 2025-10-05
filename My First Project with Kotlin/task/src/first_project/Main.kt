package first_project

fun main() {
    // Write your solution here
    println("Earned amount:")
    val itemToEarn = mapOf(
        "Bubblegum" to 202,
        "Toffee" to 118,
        "Ice cream" to 2250,
        "Milk chocolate" to 1680,
        "Doughnut" to 1075,
        "Pancake" to 80
    )

    var sum = 0
    for (item in itemToEarn) {
        println("${item.key}: $${item.value}")
        sum += item.value
    }

    println("Income: $$sum")

    println("Staff expenses:")
    val staffExpenses = readln().toInt()

    println("Other expenses:")
    val otherExpenses = readln().toInt()

    val totalExpenses = staffExpenses + otherExpenses
    println("Net income: $${sum - totalExpenses}")
}