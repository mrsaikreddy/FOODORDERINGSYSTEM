package service

import model.*
import util.FileManager

/*
  Handles core business logic:
  - Cart operations
  - Stock validation
  - Discount
  - Thread safety
*/

class CartService {

    private val cart = mutableListOf<CartItem>()
    private val orderHistory = mutableListOf<Order>()

    @Synchronized
    fun addToCart(food: FoodItem, quantity: Int) {

        if (quantity <= 0) {
            throw IllegalArgumentException("Quantity must be positive.")
        }

        if (food.stock < quantity) {
            throw InsufficientStockException("Not enough stock available.")
        }

        val existing = cart.find { it.food.id == food.id }

        if (existing != null) {
            existing.quantity += quantity
        } else {
            cart.add(CartItem(food, quantity))
        }

        food.stock -= quantity
        println("Item added successfully.")
    }

    fun viewCart() {
        if (cart.isEmpty()) {
            println("Cart is empty.")
            return
        }

        println("\n---- Cart ----")
        cart.forEach {
            println("${it.food.name} x${it.quantity} - Rs.${it.food.price * it.quantity}")
        }
    }

    @Synchronized
    fun checkout(): Double {

        if (cart.isEmpty()) {
            println("Cart is empty.")
            return 0.0
        }

        var total = cart.sumOf { it.food.price * it.quantity }

        if (total > 500) {
            println("10% discount applied.")
            total *= 0.9
        }

        val order = Order(cart.toList(), total)
        orderHistory.add(order)
        FileManager.saveOrder(order)

        cart.clear()
        println("Order placed successfully.")

        return total
    }

    fun getOrderHistory(): List<Order> = orderHistory
}