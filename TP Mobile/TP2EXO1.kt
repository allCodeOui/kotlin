class MaClass(var x: Int = 25, var y: Int = x + 5) {
    fun affich() {
        println(x)
        println(y)
    }
}

fun main() {
    val instance = MaClass()
    instance.affich()
}
