enum class OrderStatus(){
    PENDING,SHIPPED,DELIVERED,CANCELLED
}

class Order(var status:OrderStatus){
    fun changeStatu(newStatu:OrderStatus){
        when (newStatu){
            OrderStatus.DELIVERED -> {
                status = OrderStatus.SHIPPED
                println(status)

            }
            OrderStatus.SHIPPED -> {
                println(status)
                status = OrderStatus.DELIVERED
                println(status)
            }
            OrderStatus.PENDING -> {
                status = OrderStatus.SHIPPED
                println(status)

            }
            OrderStatus.CANCELLED -> {
                status = OrderStatus.DELIVERED
                println(status)
            }
        }


    }
}

fun main(){
    var order = Order(OrderStatus.DELIVERED)
    order.changeStatu(OrderStatus.SHIPPED)
 }