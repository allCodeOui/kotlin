class Box(var size: Int){
    inner class boxItem(var name: String){
        fun printDetails(){
            println("${size} $name")
        }
    }
}

fun main(){
//    var box = Box(343)
    var boxitem = Box(343).boxItem("box")
    boxitem.printDetails()
}