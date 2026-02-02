package TP7


var ensembles = mutableSetOf<Int>(1,2, 3,4, 5,6,7, 8,9,10)

fun main(){
    ensembles.add(12)
    ensembles.add(13)
    ensembles.add(14)
    ensembles.forEach { ele -> println(ele) }
    println("-------------------------------------")
    ensembles.remove(3)
    ensembles.forEach { ele -> println(ele) }
    println("-------------------------------------")

    println("is exist : " + ensembles.contains(4))
    println("-------------------------------------")
    ensembles.forEach { ele -> println(ele) }

}