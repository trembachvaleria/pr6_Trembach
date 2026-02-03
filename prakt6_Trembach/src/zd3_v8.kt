import java.lang.NumberFormatException

fun main()
{
    try {
        var a = 0.0
        var b = 0.0
        var Valid = false
        while (!Valid)
        {
            println("Введите вес первого пакета(кг):")
            val in1 = readln()
            try {
                a = in1.toDouble()
                if (a >= 0.0)
                {
                    Valid = true
                }
                else
                {
                    println("Неправильный вес первого пакета")
                }
            }catch (e: NumberFormatException)
            {
                println("Неверный формат числа")
            }
        }
        Valid = false
        while (!Valid)
        {
            println("Введите вес второго пакета(кг):")
            val in2 = readln()
            try {
                b = in2.toDouble()
                if (b >= 0.0)
                {
                    Valid = true
                }
                else
                {
                    println("Неправильный вес второго пакета")
                }
            }catch (e: NumberFormatException)
            {
                println("Неверный формат числа")
            }
        }
        when{
            a > b -> println("Первый пакет тяжелее")
            b > a -> println("Второй пакет тяжелее")
            else -> println("Пакеты одинаковые")
        }
    }catch (e: NumberFormatException)
    {
        println("Неверный формат числа")
    }

}