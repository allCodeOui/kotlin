import kotlinx.coroutines.*

fun main(){
    runBlocking {
        println("debut de programe!!!")
        val job = CoroutineScope(SupervisorJob())
        job.launch {
            println("tach1...")
            delay(500)
            throw Exception("error message")
        }

        job.launch {
            delay(1000)
            println("tach2...")
        }

        delay(1500)
        println("le programe est terminer")
    }

}