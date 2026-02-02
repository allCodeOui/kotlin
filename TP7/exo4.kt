package TP7
var userMap = mutableMapOf("faysal" to 19, "yassine" to 20, "hammid" to 15)
fun main(){
    userMap.put("wissal" , 25)
    userMap.forEach { ele -> println(ele) }
    print("---------------------------------")
    userMap.remove("yassine")
    println(userMap.forEach { ele -> println(ele) })
    println("---------------------------------")
    println("is exist :" + userMap.containsValue(20))
    println("-----------------------------")
    println(userMap.forEach { ele -> println(ele) })
}