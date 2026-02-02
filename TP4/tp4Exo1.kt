interface Vehicle{
    fun star()
    fun stop()
}
class Car2():Vehicle{
    override fun star() {
        println("started")
    }
    override fun stop() {
        println("stoped")
    }
}
class Bik():Vehicle{
    override fun star() {
        println("started")
    }
    override fun stop() {
        println("stoped")
    }
}

fun main(){
    var v1 = Car2()
    v1.star()
    v1.stop()
}

