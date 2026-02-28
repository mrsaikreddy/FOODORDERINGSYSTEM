package util

import model.*
import java.io.File

/*
  Handles file persistence.
  Stores orders in JSON-like format and
  converts them back into Order objects.
*/

object FileManager {

    private val file = File("orders.json")

    fun saveOrder(order: Order) {

        val json = buildString {
            append("{\"total\":${order.totalAmount},\"items\":[")
            order.items.forEachIndexed { index, item ->
                append("{\"name\":\"${item.food.name}\",")
                append("\"price\":${item.food.price},")
                append("\"qty\":${item.quantity}}")
                if (index != order.items.lastIndex) append(",")
            }
            append("]}")
        }

        file.appendText(json + "\n")
    }

    fun loadOrders(): List<Order> {

        if (!file.exists()) return emptyList()

        val orders = mutableListOf<Order>()

        file.readLines().forEach { line ->

            val total = Regex("\"total\":(\\d+\\.?\\d*)")
                .find(line)?.groupValues?.get(1)?.toDouble() ?: 0.0

            val items = mutableListOf<CartItem>()

            val itemRegex = Regex("\\{\"name\":\"(.?)\",\"price\":(\\d+\\.?\\d),\"qty\":(\\d+)}")

            itemRegex.findAll(line).forEach { match ->
                val name = match.groupValues[1]
                val price = match.groupValues[2].toDouble()
                val qty = match.groupValues[3].toInt()

                val food = FoodItem(0, name, price, "Unknown", 0)
                items.add(CartItem(food, qty))
            }

            orders.add(Order(items, total))
        }

        return orders
    }
}