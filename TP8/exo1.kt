import kotlin.collections.mutableListOf

enum class Animals(){
    TERRESTRE,VOLANT,AQUATIQUE
}
interface Volant{
    fun voler(){
        println("l'animal est voler")
    }
}

interface Aquatique{
    fun nager(){
        println("l'animal est nage")
    }
}

sealed class Animal(var nom: String, var espece: String, var type:Animals){

}

data class Terrestre(var nom:String, var espece:String, var type:Animals):Animal(nom, espece, type){

}
//data class VolantAnimal(nom: String, espece: String, type: Animals):Animal(nom, espece, type), Volant{
//
//}
//data class AquatiqueAnimal(nom: String, espece: String, type: Animals):Animal(nom, espece, type), Aquatique{
//
//}
fun ajouterAnimal( list: MutableList<Animal>,  obj:Animal){
        list.add(obj)
}

var animaux = mutableListOf<Animal>()
fun main(){

}