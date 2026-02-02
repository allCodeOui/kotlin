open  class Vehicule(var marque: String){
    init {
        println("vehicule created!! est : $marque")
    }
}
class Voiture(marque: String, var nombrePortes: Int):Vehicule(marque){
    init {
        println("voiture created!!")
    }
}
class Camion(marque: String, var capaciteCharge: Int):Vehicule(marque){
    init{ println("Camion created!!") }
}
fun main(){
    var v1 = Vehicule("motour")
    var v2 = Voiture("voiture", 6)
//    var v3 = Camion("camion", 545665)
}

