import kotlinx.coroutines.*

fun main(){
    runBlocking {
        println("Début de la programe !!")

        duxCoroutine()
        delay(4000)
        println("le programe est terminer")

    }
}

fun duxCoroutine(){
    val job = CoroutineScope(Job())
    job.launch {
        println("premier coroutin est lancer !!")
        delay(2000)
        println("premier coroutin est termine !!")
    }
    job.launch {
        println("deuxeme coroutin est lancer !!")
        delay(2000)
        println("deuxeme coroutin est termine !!")
    }
}