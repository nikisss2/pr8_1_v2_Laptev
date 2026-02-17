fun main () {
        try {
            println("Заполним информацию:")
            val Bugs: Bugs = Bugs()

            print("\nВведите имя: ")
            Bugs.name = readLine().toString()
            print("\nВведите скорость: ")
            Bugs.speed = readLine()!!.toDouble()
            print("\nВведите цвет: ")
            Bugs.color = readLine().toString()
            print("\nВведите пищу: ")
            Bugs.food = readLine().toString()
            print("\nВведите среду обитания: ")
            Bugs.area = readLine().toString()
            print("\nВведите кол-во ног: ")
            Bugs.countLegs = readLine()!!.toInt()
            print("\nЕсть ли у него крылья? (true/false): ")
            Bugs.isWings = readLine().toBoolean()

            if (Bugs.countLegs < 0) {
                print("\nКоличество ног должно быть не меньше 0")
                return
            }

            print("\nКакую информацию хотите вывести (1-6): \n1.Имя\n2.Скорость\n3.Цвет\n4.Пища\n5.Среда обитания\n6.Вся информация\nОтвет: ")
            val choice: String = readLine().toString()

            when(choice) {
                "1" -> println("Название: ${Bugs.name}")
                "2" -> println("Скорость: ${Bugs.speed}")
                "3" -> println("Цвет: ${Bugs.color}")
                "4" -> println("Пища: ${Bugs.food}")
                "5" -> println("Среда обитания: ${Bugs.area}")
                "6" -> Bugs.print()
                else -> println("Нет такого варианта ответа")
            }

            print("\nВыберите функцию (1-2): \n1. Паук или нет\n2. Умение летать\nОтвет: ")
            val choice1: String = readLine().toString()

            when(choice1) {
                "1" -> Bugs.isSpider()
                "2" -> Bugs.isFlight()
                else -> println("Нет такого варианта ответа")
            }

        } catch (e: NumberFormatException){
            println("Неккоректный ввод")
        }
}