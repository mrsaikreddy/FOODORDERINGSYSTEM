package service

import model.Order

/*
  Provides revenue and frequency analysis.
*/

class AnalyticsService {

    fun showOrderHistory(orders: List<Order>) {

        if (orders.isEmpty()) {
            println("No orders placed yet.")
            return
        }

        orders.forEachIndexed { index, order ->
            println("\nOrder #${index + 1}")
            order.items.forEach {
                println("${it.food.name} x${it.quantity}")
            }
            println("Total: Rs.${order.totalAmount}")
        }
    }

    fun showTotalRevenue(orders: List<Order>) {
        val revenue = orders.sumOf { it.totalAmount }
        println("Total Revenue: Rs.$revenue")
    }

    fun showMostOrderedItem(orders: List<Order>) {

        val frequency = mutableMapOf<String, Int>()

        for (order in orders) {
            for (item in order.items) {
                frequency[item.food.name] =
                    frequency.getOrDefault(item.food.name, 0) + item.quantity
            }
        }

        val maxItem = frequency.maxByOrNull { it.value }

        if (maxItem != null) {
            println("Most Ordered Item: ${maxItem.key} (${maxItem.value} times)")
        }
    }
}