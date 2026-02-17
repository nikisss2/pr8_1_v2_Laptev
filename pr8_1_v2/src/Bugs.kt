class Bugs {
    var name: String = ""
    var speed: Double = 0.0
    var color: String = ""
    var food: String = ""
    var area: String = ""
    var countLegs: Int = 0
    var isWings: Boolean = false

    fun constructor (name: String, speed: Double, color: String, food: String, area: String, countLegs: Int, isWings: Boolean) {
        this.name = name
        this.speed = speed
        this.color = color
        this.food = food
        this.area = area
        this.countLegs = countLegs
        this.isWings = isWings
    }

    fun print() {
        println("Название: $name, \nСкорость: $speed, \nЦвет: $color, \nПища: $food, \nСреда обитания: $area")
    }

    fun isSpider(){
        if (countLegs == 8){
            print("\nНасекомое паукообразное")
        } else {
            print("\nНасекомое не паукообразное")
        }
    }

    fun isFlight (){
        if (isWings){
            print("\nНасекомое умеет летать")
        } else {
            print("\nНасекомое не умеет летать")
        }
    }
}

