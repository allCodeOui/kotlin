class Personne(
    var nom: String,
    var prenom: String,
    var adresse: String,
    var age: Int
) {

    fun updateNom(nouveauNom: String) {
        nom = nouveauNom
    }

    fun updateAdresse(nouvelleAdresse: String) {
        adresse = nouvelleAdresse
    }

    fun updatePrenom(nouveauPrenom: String) {
        prenom = nouveauPrenom
    }

    fun updateAge(nouvelAge: Int) {
        age = nouvelAge
    }

    fun afficherInfos() {
        println("Nom : $nom")
        println("Prénom : $prenom")
        println("Adresse : $adresse")
        println("Âge : $age")
    }
}
fun main() {
    val personne = Personne("yassine", "ET-TAHERY", "Rabat", 40)
    personne.afficherInfos()
    personne.updateNom("allaoui")
    personne.updatePrenom("faysal")
    personne.updateAdresse("zagora")
    personne.updateAge(35)

    personne.afficherInfos()
}
