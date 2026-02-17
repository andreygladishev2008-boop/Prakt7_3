import kotlin.math.PI
import kotlin.math.pow
fun main() {
    try {
        print("Введите r цилиндра(м): ")
        val r = readln().toDouble()
        print("Введите h цилиндра(м): ")
        val h = readln().toDouble()
        if (r <= 0 || h <= 0)
        {
            println("r и h должны быть > 0!")
            return
        }
        val result = PI * r.pow(2) * h
        println("Объем цилиндра равен $result м^3")
    } catch (e: NumberFormatException) {
        println("Неправильный формат ввода")
    }
}