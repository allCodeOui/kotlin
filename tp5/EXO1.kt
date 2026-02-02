sealed class Payment(){

}
class CashPayment(var amount: Int,var cardNumber: Int):Payment(){

}
class CardPayment(var amount: Int,var  cardNumber: Int):Payment(){

}

class DigitalPayment(var amount: Int,var cardNumber: Int):Payment(){

}

fun Payment(payment: Payment){
    when (payment){
        is CardPayment -> {
            println("Type de paiement : Carte bancaire")
            println("Montant : ${payment.amount}€")
        }
        is CashPayment -> {
            println("Type de paiement : Espèces")
            println("Montant : ${payment.amount}€")
        }
        is DigitalPayment -> {
            println("Type de paiement : Paiement numérique")
            println("Montant : ${payment.amount}€")
        }
    }
}

fun main(){
    var card = CardPayment(34, 4343)
    var cash = CashPayment(34, 4343)
    var digit = DigitalPayment(34, 4343)

    Payment(card)
    Payment(cash)
    Payment(digit)
}