package TP9

fun calculatore(){
    print("Enter a number 1 : ")
    var nb1 = readln().toInt()
    print("Enter a number 2 : ")
    var nb2 = readln().toInt()!!
    println("Addition : " + nb2.plus(nb1))
    println("--------------")
    println("Soustraction : " + nb1.minus(nb2))
    println("--------------")
    println("Multiplication : " + nb1 * nb2)
    println("--------------")
    try {
        println("Division : " + nb1 / nb2)
    }catch (e : Exception){
        println("Exception error")
    }
    println("--------------")
    if (nb1>nb2){
        println("le premier nombre est supérieur au second")
    }else if (nb1 == nb2){
        println("le second nombre est equals le premier")
    }else{
        println("le second nombre est supérieur au premier")
    }
    println("--------------")
    if (nb1.plus(nb2)%2 == 0){
        println(" la somme des deux nombres est paire")
    }else{
        println("la somme des deux nombres est impaire.")
    }
}



fun main(){
    calculatore()
}