data class User(var id:Int, var name: String, var email: String){

}
var filterList = mutableListOf<User>()
fun fillter(list:List<User>){
    list.forEach {user -> user.email.contains( "@gmail.com")
        filterList.add(user)
    }

    for (user in filterList) {
        println("- ${user.name}")
    }
}

fun main() {
    val users = listOf(
        User(1, "Alice", "alice@gmail.com"),
        User(2, "Bob", "bob@yahoo.com"),
        User(3, "Charlie", "charlie@gmail.com"),
        User(4, "David", "david@outlook.com")
    )

    fillter(users)
}