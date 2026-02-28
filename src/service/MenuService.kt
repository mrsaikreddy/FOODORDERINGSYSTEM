package service

import model.FoodItem

class MenuService(private val menu: MutableList<FoodItem>) {

    fun showMenu() {
        println("\n---- Available Menu ----")
        for (item in menu) {
            println("${item.id}. ${item.name} - ₹${item.price} (Stock: ${item.stock})")
        }
    }

    fun findItemById(id: Int): FoodItem? {
        return menu.find { it.id == id }
    }
}