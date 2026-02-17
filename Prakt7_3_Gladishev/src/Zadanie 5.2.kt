import kotlin.math.sqrt
fun main()
{
    try {
        print("Введите вещественное число x: ")
        val x = readln().toDouble()
        print("Введите вещественное число y: ")
        val y = readln().toDouble()
        print("Введите радиус r: ")
        val r = readln().toDouble()
        when {
            x == 0.0 || y == 0.0 -> {
                println("Значения не могут быть равны 0")
                return
            }
            else -> {
                val distance = sqrt(x * x + y * y)
                when {
                    distance <= r -> println("Принадлежит")
                    else -> println("Не принадлежит")
                }
            }
        }
    }
catch (e: NumberFormatException) {
    println("Неправильный формат ввода")
}
}