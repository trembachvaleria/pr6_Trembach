import java.lang.NumberFormatException

fun main()
{
    try {
        var a: Double
        var b: Double
        println("Введите первое число")
        a = readln()!!.toDouble()
        println("Введите второе число")
        b = readln()!!.toDouble()
        when (a)
        {
            in -99.9..10.9 -> println("Первое число двузначное")
            in 10.9..99.9 -> println("Первое число двузначное")
            else -> println("Первое число не двузначное")
        }
        when (b)
        {
            in -9.9..9.9 -> println("Второе число однозначное")
            else -> println("Второе число не однозначное")
        }
    }catch (e: NumberFormatException)
    {
        println("Неверный формат числа")
    }

}