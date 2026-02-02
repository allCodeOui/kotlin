
class Library(var  libraryName: String){
    inner class Book(var title: String, var author: String){
        fun afficher(){
            println("nom de la library est $libraryName, un book de title $title, et author : $author")
        }
    }
}

fun main(){
    val library = Library("Ma Bibliothèque")
    val b1 = library.Book("MA BOOK", "AUTHOR")  // Create Book from library instance
    b1.afficher()
}