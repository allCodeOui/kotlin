data class Product(var name: String,var price: Int, var quantity: Int){
    fun prixTotal(): Int{
        return price * quantity
    }
    fun afficherDetails(){
        println("nom de product : $name de prix : $price DH , la quntite : $quantity")
    }
}

fun main(){
    var p1 = Product("tfah", 45, 55)
    var p2 = Product("banan", 40, 12)
    var p3 = Product("tfah", 10, 10)
    println(p1.prixTotal())
    println(p2.prixTotal())
    println(p3.prixTotal())

    p1.afficherDetails()
    p2.afficherDetails()
    p3.afficherDetails()
}