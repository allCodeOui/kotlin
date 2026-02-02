fun gestionExam(){
    print("Enter a note 1 : ")
    var nt1 = readln()!!.toDouble()
    print("Enter a note 2 : ")
    var nt2 = readln()!!.toDouble()
    print("Enter a note 2 : ")
    var nt3 = readln()!!.toDouble()

    var moyenne = nt1.plus(nt2).plus(nt3) / 3
    println("la moyenne des trois notes : $moyenne")

    if (moyenne>10){
        println("est réussi")
    }
}


fun main(){
    gestionExam()
    print()
}
fun main(){
    println
}