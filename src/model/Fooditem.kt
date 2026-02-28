package model

/*
  Represents a single food item in the system.
  Stock is mutable because it changes when orders are placed.
*/

data class FoodItem(
    val id: Int,
    val name: String,
    val price: Double,
    val category: String,
    var stock: Int
)