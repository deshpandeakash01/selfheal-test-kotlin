package shop

fun ordersTests() {
    Check.equal("lineTotal(2500, 4)", lineTotal(2500, 4), 10400)
    Check.equal("lineTotal(1999, 0)", lineTotal(1999, 0), 0)
    Check.equal("orderTotal([(2500, 4), (1000, 1)], 10)",
        orderTotal(listOf(2500 to 4, 1000 to 1), 10), 11682)
    Check.equal("shipping(50000)", shipping(50000), 0)
    Check.equal("shipping(49999)", shipping(49999), 4900)
}
