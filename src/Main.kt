import data.MenuData
import service.*
import util.FileManager
import java.io.File
import java.security.MessageDigest

/*
  Entry point of application.
  Controls overall flow between Customer and Admin modes.
  Password is stored as SHA-256 hash in file.
*/

// ===== Console Colors =====
const val RESET = "\u001B[0m"
const val BLUE = "\u001B[34m"
const val CYAN = "\u001B[36m"
const val GREEN = "\u001B[32m"
const val RED = "\u001B[31m"
const val YELLOW = "\u001B[33m"

// ===== Password Hashing =====
fun hash(input: String): String {
    val bytes = MessageDigest.getInstance("SHA-256")
        .digest(input.toByteArray())
    return bytes.joinToString("") { "%02x".format(it) }
}

val passwordFile = File("admin.txt")

fun loadPassword(): String {
    if (!passwordFile.exists()) {
        passwordFile.writeText(hash("admin123"))
    }
    return passwordFile.readText().trim()
}

fun savePassword(newPassword: String) {
    passwordFile.writeText(hash(newPassword))
}

// ================= MAIN =================

fun main() {

    val menu = MenuData.getMenu()
    val menuService = MenuService(menu)
    val cartService = CartService()
    val analyticsService = AnalyticsService()

    while (true) {

        println("\n${BLUE}====================================${RESET}")
        println("${CYAN}      Smart Restaurant System${RESET}")
        println("${BLUE}====================================${RESET}")

        println("${GREEN}1.${RESET} Customer Mode")
        println("${GREEN}2.${RESET} Admin Mode")
        println("${GREEN}3.${RESET} Exit")

        print("Choose option: ")

        when (readLine()?.toIntOrNull()) {

            1 -> runCustomer(menuService, cartService, analyticsService)

            2 -> runAdmin(cartService, analyticsService)

            3 -> {
                println("${YELLOW}Exiting application...${RESET}")
                return
            }

            else -> println("${RED}Invalid option.${RESET}")
        }
    }
}

// ================= CUSTOMER MODE =================

fun runCustomer(
    menuService: MenuService,
    cartService: CartService,
    analyticsService: AnalyticsService
) {

    while (true) {

        println("\n${CYAN}----- Customer Menu -----${RESET}")
        println("1. View Menu")
        println("2. Add to Cart")
        println("3. View Cart")
        println("4. Checkout")
        println("5. View Orders")
        println("6. Back")

        print("Choose option: ")

        when (readLine()?.toIntOrNull()) {

            1 -> menuService.showMenu()

            2 -> {
                try {
                    print("Enter item ID: ")
                    val id = readLine()?.toIntOrNull()

                    print("Enter quantity: ")
                    val qty = readLine()?.toIntOrNull()

                    if (id == null || qty == null) {
                        println("${RED}Invalid input.${RESET}")
                        continue
                    }

                    val item = menuService.findItemById(id)

                    if (item == null) {
                        println("${RED}Item not found.${RESET}")
                        continue
                    }

                    cartService.addToCart(item, qty)

                } catch (e: Exception) {
                    println("${RED}${e.message}${RESET}")
                }
            }

            3 -> cartService.viewCart()

            4 -> {
                val total = cartService.checkout()
                if (total > 0)
                    println("${GREEN}Final Amount: Rs.$total${RESET}")
            }

            5 -> analyticsService.showOrderHistory(cartService.getOrderHistory())

            6 -> return

            else -> println("${RED}Invalid option.${RESET}")
        }
    }
}

// ================= ADMIN MODE =================

fun runAdmin(cartService: CartService, analyticsService: AnalyticsService) {

    println("${CYAN}Enter admin password:${RESET}")
    val input = readLine()

    if (hash(input ?: "") != loadPassword()) {
        println("${RED}Wrong password.${RESET}")
        return
    }

    println("${GREEN}Access granted.${RESET}")

    while (true) {

        println("\n${CYAN}----- Admin Panel -----${RESET}")
        println("1. View Revenue")
        println("2. View Stored Orders")
        println("3. Change Password")
        println("4. Back")

        print("Choose option: ")

        when (readLine()?.toIntOrNull()) {

            1 -> analyticsService.showTotalRevenue(cartService.getOrderHistory())

            2 -> {
                val stored = FileManager.loadOrders()
                if (stored.isEmpty()) {
                    println("No stored orders.")
                } else {
                    stored.forEach { println(it) }
                }
            }

            3 -> {
                println("Enter new password:")
                val newPass = readLine()

                if (!newPass.isNullOrBlank()) {
                    savePassword(newPass)
                    println("${GREEN}Password updated successfully.${RESET}")
                } else {
                    println("${RED}Invalid password.${RESET}")
                }
            }

            4 -> return

            else -> println("${RED}Invalid option.${RESET}")
        }
    }
}