package data
/* temparor data source*/
import model.FoodItem

object MenuData {

    fun getMenu(): MutableList<FoodItem> {
        return mutableListOf(
            FoodItem(1, "Burger", 120.0, "Fast Food", 10),
            FoodItem(2, "Pizza", 250.0, "Fast Food", 8),
            FoodItem(3, "Pasta", 180.0, "Italian", 6),
            FoodItem(4, "Biryani", 220.0, "Indian", 12),
            FoodItem(5, "Coke", 40.0, "Drink", 20)
        )
    }
}