package TP7
var list = mutableListOf<Int>(1,2,4,5,)
fun main(){
    list.add(3)
    list.forEach { ele -> println(ele)}
    list.sort()
    println("----------------")
    list.forEach { ele -> println(ele)}
    var immutableList = list.toMutableList()
    immutableList.add(0)
    println("----------------")
    immutableList.forEach { ele -> println(ele)}
    immutableList.sort()






}