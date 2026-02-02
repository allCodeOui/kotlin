import kotlin.math.E

open class  Personne(var nom : String, var age: Int=24){
    open fun afficherDetails(){
        println("vous nom est :$nom, et votre age est : $age")
    }
}

class Eleve(nom: String, age: Int, var niveau: String):Personne(nom, age){
    override fun afficherDetails(){
        super.afficherDetails()
        println("niveau : $niveau")
    }
}

class Employe(nom: String, age: Int, var post : String):Personne(nom , age){
    override fun afficherDetails(){
        super.afficherDetails()
        println("et votre post est :$post")
    }
}


fun  main(){
    var el1  = Eleve("faysal", 20, "Licence")
    var p1 = Personne("yassine")
    var emp = Employe("simo", 23, "khdam osf")
    el1.afficherDetails()
    emp.afficherDetails()

    p1.afficherDetails()

}
