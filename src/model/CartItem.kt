package model

/*
  Represents an item inside the cart with quantity.
*/

data class CartItem(
    val food: FoodItem,
    var quantity: Int
)