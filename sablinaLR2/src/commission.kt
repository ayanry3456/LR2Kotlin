fun main() {
    println(calculateCommission("VISA", 20000, 5000))
    println(calculateCommission("Maestro", 0, 60000))
    println(calculateCommission("Maestro", 70000, 2000))
    println(calculateCommission("VK Pay", 0, 15000))
    println(calculateCommission("MasterCard", 74000, 2000))
}

fun calculateCommission(
    cardType: String = "VK Pay",
    transferredBefore: Int = 0,
    transferAmount: Int
): Double {
    val limit = 75_000
    return when (cardType) {
        "VK Pay" -> 0.0
        "MasterCard", "Maestro" -> {
            if (transferredBefore + transferAmount <= limit) {
                0.0
            } else {
                val commission = transferAmount * 0.006 + 20
                commission
            }
        }
        else -> {
            val commission = transferAmount * 0.0075 + 35
            commission
        }
    }
}