interface Animal{
    var name: String
    fun makeSound(){}
}
class Dog(override var name: String, var sound: String):Animal{
//    override var name: String = "dog"
    override fun makeSound() {
        println(sound)
    }
}
class Cat2(override var name: String, var sound: String):Animal{
    //    override var name: String = "cat"
    override fun makeSound() {
        println(sound)
    }
}

fun main(){
    var an1 = Dog("dog", "how how")
    an1.makeSound()
}