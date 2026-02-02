import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import java.security.Principal
import kotlin.random.Random

class Commande(var id: Int, var plats: List<String>, var total: Double){
    fun afficherDetails(){
        println("id : $id, plats : $plats, totals : $total")
    }
}

class Serveur(var nom: String){
    fun prendreCommande(plats: List<String>, prix: List<Double>) {
        plats.forEachIndexed { i, plat ->
            println("le plat : $plat de prix : ${prix[i]}")
        }
    }
}

class Cuisinier(var nom: String){
    fun preparerPlat(plat: String): String{
        var res : String
        runBlocking {
            delay(100)
            res = "M.$nom le plat est prepare"
        }
        return res
    }

//    fun preparerCommande(commande: Commande): List<String>{
////        commande.
////    }

}