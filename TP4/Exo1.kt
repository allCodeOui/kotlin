class MaClasse constructor(val x: Int =23 ,var y:Int =x+5){
//    init {
//        val x =23
//        var y = x + 5
//    }
    fun affiche(){
        println(x)
        println(y)
    }
}

class Personne1(var nom :String, var prenom : String, var adresse :String , var age :Int){
    fun UpdateNom(newNom :String){
        nom = newNom
    }
    fun UpdatePrenom(newPrenom :String){
//        prenom = newPrenom
        prenom.replace("$prenom", newPrenom, ignoreCase = true)
    }
    fun UpdateAge(newAge: Int){
        age = newAge
    }
    fun UpdatAdresse(newAdresse: String){
        adresse = newAdresse
    }
}

class Car(var marque: String, var modele: String, var couleur:String, var kilometrage: Int){
    fun UpdateMarque(newMarque: String){
        marque = newMarque
    }
    fun UpdateModele(newModele: String){
        modele = newModele
    }
    fun UpdateCouleur(newCouleur: String){
        couleur = newCouleur
    }

    fun UpdateKilometrage(newKilometrage: Int){
        kilometrage = newKilometrage
    }

    fun affiche(){
        println("Marque : $marque et Modele : $modele et de couleur $couleur avec un kilometrage : $kilometrage")
    }
}


class Forme(var nom: String){
    fun surface(){
    }
    fun perimetre(){
    }
    fun afficher_details(){
        println(nom)
    }
}
class carree(nom: String, var x: Int,)

