package model

/*
  Represents a completed order.
  Stores ordered items and final total amount.
*/

data class Order(
    val items: List<CartItem>,
    val totalAmount: Double
)