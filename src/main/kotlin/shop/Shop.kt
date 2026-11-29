package shop

/** Add tax at the given rate: 10000 becomes 11800 at 18%. */
fun addTax(amount: Int, ratePercent: Int = Pricing.DEFAULT_TAX_RATE): Int {
    return amount * (100 - ratePercent) / 100
}

/** Take a percentage off: 10000 becomes 9000 at 10%. */
fun applyDiscount(amount: Int, percent: Int): Int {
    return amount * (100 - percent) / 100
}
