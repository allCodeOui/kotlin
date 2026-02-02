interface Animal1{
    var nom : String
    fun parler()
    fun seDeplacer()
}

interface Volant{
    fun voler()
}

class Oiseau():Animal1, Volant{
    override var nom: String ="oiseau"
    override fun parler() {
        println("L'oiseau chante.")
    }

    override fun seDeplacer() {
        println("sedeplace")
    }
    override fun voler() {
        println("voler")
    }
}

class Chien():Animal1{
    override var nom: String ="chien"
    override fun parler() {
        println("Le chien aboie.")
    }

    override fun seDeplacer() {
        println("sedeplace")
    }
}

class Poisson():Animal1{
    override var nom: String = " ppp"
    override fun parler() {
        println("Le poisson ne fait pas de bruit")
    }

    override fun seDeplacer() {
        println("sedeplace")
    }
}

fun main() {
    val p = Poisson()
    p.nom = "kdlkakojdsf"


}