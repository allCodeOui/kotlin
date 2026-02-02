package TP7

fun String.containsSubstring(substring: String): Boolean{
     return this.contains(substring)
}


fun main(){
    println("hello word ".containsSubstring("hello"))
}