open  class Appareil(var marque: String, var allume: Boolean=false){
    init {
        println("appaeil est cree avec un marqure $marque")
    }
    open fun allumer(){
        if (allume == false){
            allume = true
        }
    }
}

class Telephone(marque: String, allume: Boolean, var numTelephone : String):Appareil(marque, allume){
 init {
     println("le telephobe a ete creer et de num : $numTelephone")
 }
}

class Ordinateur(marque: String, allume: Boolean, var systemeDexploitation: String):Appareil(marque, allume){
    init {
        println("ordinateur a été créé de system : $systemeDexploitation")
    }
}

fun main(){
    var tel1 = Telephone("redime", true, "0633884041")
    var or1 = Ordinateur("ordinature", true, "windows")
}