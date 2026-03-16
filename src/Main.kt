//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Hello World!")
    val marksForSub1 = 45.4f
    val marksForSub2 = 23.23f
    val marksForSub3 = 34.23f
    val total = totalCalculation(marksForSub1,marksForSub2,marksForSub3)
    println("Total marks : $total")
    val percentage = percentageCalculation(total)
    println("Result of Student is : $percentage")

    addition1(14,15)
    basics1()
}

fun basics1(){
    var numberOne : Int = 100           //var - used for variables
    val numberTwo : Int = 45            // val - used for constants
    var numberThree = numberOne + numberTwo
    println("Result is : $numberThree")

    var name : String = "Suved"
    var lastName : String = "Rewadkar"
    println(name + lastName)

    var percentage : Float = 100.0f
    var price : Double = 234.0
}

fun addition1(a : Int, b : Int){
    println("Addition is : $a + $b")
    println("Addition result is : ${a + b}")
}

fun totalCalculation(m1 : Float, m2 : Float, m3 : Float) : Float{
    return  m1 + m2 + m3
}

fun percentageCalculation(total: Float) : Float{
    return ((total / (150.0f)) * 100.0f)
}