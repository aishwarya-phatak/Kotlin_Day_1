fun main(){
    swapWithoutThird()
}

fun swapWithoutThird(){
    var n1 = 12
    var n2 = 24
    println("Before swap : $n1 and $n2")
    n1 += n2
    n2 = n1 - n2
    n1 -= n2

    println("After swap : $n1 and $n2")
}