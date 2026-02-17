import kotlin.math.abs
fun main()
{
    try {
    println("Введите коэффиценты первой прямой")
    print("Введите коэффцент k: ")
    val k = readln().toDouble()
    print("Введите коэффцент b: ")
    val b = readln().toDouble()
    println("Введите коэфиценты второй прямой")
    print("Введите коэффцент c: ")
    val c = readln().toDouble()
    print("Введите коэффцент d: ")
    val d = readln().toDouble()
    when {
        k ==0.0 || b == 0.0|| c == 0.0|| d == 0.0 -> {
            println("Значения недолжны быть = 0")
            return
        }
        else -> {
            when {
                abs(k-c) < 1e-10 -> {
                    when {
                        abs(b-d) < 1e-10 ->  println("прямые совпадают, бесконечное множество точек")
                        else -> println("прямые паралельны, точек пересечения нет")
                    }
                }
                else -> {
                    val x = (d - b) / (k - c)
                    val y = (k * x + b)
                    val roundx = String.format("%.2f", x)
                    val roundy = String.format("%.2f", y)
                    println("прямые совпадаются в 1 точке ($roundx;$roundy)")
                }
            }
        }
    }
    }
    catch (e: NumberFormatException) {
        println("Неправильный формат ввода")
    }
}