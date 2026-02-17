fun main() {
    try {
        print("Введите четырехзначное число: ")
        var num = readln().toInt()
        if (num < 1000 || num > 9999)
        {
            println("число должно быть ЧЕТЫРЕХЗНАЧНЫМ!")
            return
        }
        var result = 1
        repeat(4)
        {
            val digit = num % 10
            result *= digit
            num /= 10
        }
        println("произведение цифр = $result")
    } catch (e: NumberFormatException) {
        println("Неправильный формат ввода")
    }
}