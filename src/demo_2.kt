import kotlin.math.min

fun main(){
    addition()
    val result = addition(23,12)
    println(result)
    println("----------------")
    multiplicationTable1(24)
    println("==================")//function calls
    var arr = arrayOf(23,54,76,11,39,41)
    sortArray(arr)
    println("----------------------")
    evenOdd(arr)
    println("---------------------------")
    val minimumOfAll = findMinimum(arr)
    println("minimumOfAll = $minimumOfAll")
    println("-------------------")
    var maximumOfAll = findMaximum(arr)
    println("maximumOfAll = $maximumOfAll")
    println("--------------------")
    var sum = sumOfElements(arr)
    println("sum = $sum")
}

fun addition(){
    var n1 : Int = 10
    var n2 : Int = 20

    println(n1 + n2)
}

fun addition(n1 : Int, n2 : Int) : Int{
    return n1 + n2
}

fun multiplicationTable1(num : Int){
    for(i in 1..10){
        println(i * num)
    }
}

fun evenOdd(arr : Array<Int>){
    for (eachElement in arr){
        if (eachElement % 2 == 0){
            println("$eachElement is even number")
        }else{
            println("$eachElement is odd number")
        }
    }
}

fun findMinimum(arr : Array<Int>) : Int {
    var minimum = arr[0]
    for (eachElement in arr){
        if (minimum > eachElement){
            minimum = eachElement
        }
    }
    return minimum
}

fun findMaximum(arr : Array<Int>) : Int {
    var maximum = arr[0]
    for (eachElement in arr){
        if (maximum < eachElement){
            maximum = eachElement
        }
    }
    return maximum
}

fun sumOfElements(arr : Array<Int>): Int {
    var sum = 0
    for(eachElement in arr){
        sum += eachElement
    }
    return sum
}


fun sortArray(arr : Array<Int>){
    for(i in 0..<arr.size){
        for(j in 0..<arr.size - 1){
            if(arr[j] > arr[j + 1]){
                var temp = arr[j]
                arr[j] = arr[j + 1]
                arr[j + 1] = temp
            }
        }
    }

    for(i in arr){
        println(i)
    }
}
