class vehicule(
    var marque: String,
    var attribut: Int,
    var modele: String,

) {


    fun afficher_details() {
        println("Nom : $marque")
        println("Prénom : $modele")
        println("Adresse : $couleur")
        println("Âge : $kilometrage")
    }

    fun se_deplacer(nouveauMarque: String) {
        marque = nouveauMarque
    }



}
fun main() {
    val Car = Car("BMW",2002,"rouge", 400000)
    Car.afficherInfos()
    Car.updateMarque("kia")
    Car.updateModel(2020)
    Car.updateCouleur("blue")
    Car.updateKilometrage(35000000)

    Car.afficherInfos()
}
