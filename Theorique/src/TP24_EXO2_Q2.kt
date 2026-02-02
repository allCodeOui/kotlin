import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.async


fun main(){
    runBlocking{

        println("somme : ${async{ 10 }.await() + async{ 20 }.await()}")

    }

}