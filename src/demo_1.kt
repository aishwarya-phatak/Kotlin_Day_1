fun main() {
    var number = 32
    multiplicationTable(number)
    creationOfArrays()
}

fun creationOfArrays() {
    val numbers = arrayOf(2, 23, 87, 54, 90)
    val languages = arrayOf("Java", "Kotlin", "Scala", "Groovy", "Swift")
    for (eachNumber in numbers) {
        println(eachNumber * 10)
    }

    for (i in 0..<numbers.size-1){
        println(i)
    }

    for (language in languages) {
        println(language)
    }
}

fun multiplicationTable(num : Int){
    for(i in 1..10) {
        println(i * num)
    }
    println("--------------------")
    for (i in 10 downTo 1) {
        println(i * num)
    }
    println("==============")
    var range1 = 13.downTo(1).reversed().step(2)
    for (i in range1) {
        println(i)
    }
    println("==============")
    var range2 = 1..10.plus(10)
    for(i in range2) {
        println(i)
    }
}