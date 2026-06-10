//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //task1()
    Task2().start()
}

fun task1() {
    println("ЗАДАНИЕ 1.")
    println("Написать функцию, которая принимает число и " +
            "возвращает true - если оно четное, и false - если нечетное.")

    while (true) {
        print("Введите число (или 'exit' для выхода):\n>")
        val input = readLine()

        if (input == null || input.lowercase() == "exit") {
            println("Выход.")
            break
        }

        val number = input.toIntOrNull()
        if (number != null) {
            println(if (isEven(number)) "Число $number — чётное" else "Число $number — нечётное")
        } else {
            println("Это не целое число, попробуйте ещё раз.")
        }
    }
}
fun isEven(n: Int): Boolean = n % 2 == 0