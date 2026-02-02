sealed class OperationResult()

class Success(var errorMessage: String, var data:Person): OperationResult(){

}

class Failure(var errorMessage: String, var data: String): OperationResult(){

}

class Loading(var errorMessage: String, var data: String): OperationResult(){

}

class Person(var nom: String, var prenom: String, var age:Int){
    fun afficher(): String{
        return "$nom $prenom , votre age : $age"
    }
}

fun check(opr:OperationResult){
    when(opr){
        is Loading ->{
            println("opration is loding")
            println("${opr.data}")
        }
        is Failure ->{
            println("opration is Failure")
            println("${opr.data}")
        }
        is Success ->{
            println("opration is Success")
            println("${opr.data.afficher()}")
        }else -> {
            println("ocune opration!!")
        }
    }
}


fun  main(){
    var per = Person("elallaoui", "faysal", 30)
    var opr = Success("no error", per)

    check(opr)
}