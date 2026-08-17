fun main() {
    val firstText = "10"
    val secondText = "20"
    val thirdText = "15.5"

    val firstNumber: Int = firstText.toInt()
    val secondNumber: Int = secondText.toInt()
    val thirdNumber: Double = thirdText.toDouble()

    val sum = firstNumber + secondNumber + thirdNumber
    val result: String = sum.toString()

    println("First number: $firstNumber")
    println("Second number: $secondNumber")
    println("Third number: $thirdNumber")
    println("Sum: $sum")
    println("Formatted result: $result")
}

