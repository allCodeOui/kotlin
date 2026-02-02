open  class Forme(var couleur: String){
    open fun afficherInfo(){
        println("la couleur de ce forme est : $couleur")
    }
}

class Cercle(couleur: String, var rayon: Int):Forme(couleur){
    override fun afficherInfo(){
        super.afficherInfo()
        println("le rayon est : $rayon")
    }
}

class Rectangle(couleur: String, var largeur: Int, var hauteur: Int):Forme(couleur){
    override fun afficherInfo(){
        super.afficherInfo()
        println("e largeur est : $largeur, et la hauteur est :$hauteur")
    }
}

fun main(){
    var cer1 = Cercle("red", 33)

    var cer2 = Cercle("black", 33)

    var rec = Rectangle("black", 20, 20)

    cer1.afficherInfo()
    println("---------------------------------------")
    rec.afficherInfo()
}


