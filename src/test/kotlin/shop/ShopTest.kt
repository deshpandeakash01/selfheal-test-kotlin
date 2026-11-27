package shop

fun shopTests() {
    Check.equal("addTax(10000)", addTax(10000), 11800)
    Check.equal("addTax(10000, 5)", addTax(10000, 5), 10500)
    Check.equal("applyDiscount(10000, 10)", applyDiscount(10000, 10), 9000)
    Check.equal("applyDiscount(10000, 0)", applyDiscount(10000, 0), 10000)
}
