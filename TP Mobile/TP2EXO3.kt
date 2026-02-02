class Car(
    var marque: String,
    var modele: Int,
    var couleur: String,
    var kilometrage: Int
) {

    fun updateMarque(nouveauMarque: String) {
        marque = nouveauMarque
    }

    fun updateModel(nouvellemodele: Int) {
        modele = nouvellemodele
    }

    fun updateCouleur(nouveaucouleur: String) {
        couleur =nouveaucouleur
    }

    fun updateKilometrage(nouvelleKilometrage: Int) {
        kilometrage = nouvelleKilometrage
    }

    fun afficherInfos() {
        println("Nom : $marque")
        println("Prénom : $modele")
        println("Adresse : $couleur")
        println("Âge : $kilometrage")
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
