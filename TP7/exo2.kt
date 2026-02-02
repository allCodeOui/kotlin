package TP7


var lists = mutableListOf<String>("hey", "hello mama",  "hello", "welcome")


fun main(){
    lists.add("me")
    lists.forEach { ele -> println(ele) }
    println("--------------------------------------------------------")
    lists.remove("hey")
    lists.forEach { ele -> println(ele) }
    println("--------------------------------------------------------")
    println(lists.find { it.containsSubstring("hello") })
    println("--------------------------------------------------------")
    println(lists.size)
}
