import kotlinx.coroutines.*

fun main(){
 runBlocking {
    launch {
        println("Début de la coroutine")
    }

    GlobalScope.launch {
        verifierDisponibilite()
        preparerCommande()

        livrerRepas()
        }
    }

    println("le programe est terminer")
    }

suspend fun verifierDisponibilite(){
    println("en cours de  la vérification des ingrédients")
    delay(2000)
}


suspend fun preparerCommande(){
    println("la préparation de la commande.")
    delay(5000)
}
suspend fun livrerRepas() = withContext(Dispatchers.IO) {
    println("Livraison du repas en cours...")
    delay(3000)
    println("Repas livre.")
}