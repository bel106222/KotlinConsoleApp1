public class Task2 {

    val title: String = "ЗАДАНИЕ 2.\n" +
            "Написать функцию fun analyzeNumbers(vararg numbers: Int): String\n" +
            "Требования:\n" +
            "- Если чисел не передано — вернуть `\"Пусто\"`.\n" +
            "- Если передано ровно 1 число:\n" +
            "- 0 → `\"Ноль\"`\n" +
            "- положительное → `\"Положительное\"`\n" +
            "- отрицательное → `\"Отрицательное\"`\n" +
            "- Если передано от 2 до 5 чисел → `\"Несколько чисел\"`\n" +
            "- Если больше 5 чисел → `\"Много чисел\"`\n" +
            "Используй одновременно:\n" +
            "- `vararg`\n" +
            "- `when`\n"

    fun analyzeNumbers(vararg numbers: Int): String = when {
        numbers.isEmpty() -> "Пусто"
        numbers.size == 1 -> when (numbers[0]) {
            0 -> "Ноль"
            in 1..Int.MAX_VALUE -> "Положительное"
            else -> "Отрицательное"
        }
        numbers.size in 2..5 -> "Несколько чисел"
        else -> "Много чисел"
    }

    fun start() {
        println(title)
        println(analyzeNumbers())                   // Пусто
        println(analyzeNumbers(0))                  // Ноль
        println(analyzeNumbers(42))                 // Положительное
        println(analyzeNumbers(-7))                 // Отрицательное
        println(analyzeNumbers(1, 2))               // Несколько чисел
        println(analyzeNumbers(1, 2, 3, 4, 5, 6))   // Много чисел
    }
}