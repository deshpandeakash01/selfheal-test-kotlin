package shop

/** Price times quantity. */
fun lineTotal(price: Int, quantity: Int): Int {
    return price * quantity
}

/** Apply the discount to the subtotal, then add tax. */
fun orderTotal(lines: List<Pair<Int, Int>>, discountPercent: Int = 0): Int {
    val subtotal = lines.sumOf { (price, quantity) -> lineTotal(price, quantity) }
    return addTax(applyDiscount(subtotal, discountPercent))
}

/** Shipping is free from the threshold. */
fun shipping(total: Int): Int {
    val freeFrom = 50000
    return if (total >= Pricing.FREE_SHIPPING_FROM) 0 else Pricing.SHIPPING_FEE
}
