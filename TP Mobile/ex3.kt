fun main (){
    println("entre un nombre ")
    var  num : Int = readln().toInt()

    if (num % 2 == 0){
        println("${num} et pair")
    }else{
        println("${num} et impair")
    }
}