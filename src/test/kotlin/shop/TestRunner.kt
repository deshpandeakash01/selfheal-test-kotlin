package shop

import kotlin.system.exitProcess

/** Runs every test; exits with 1 if any check failed. */
fun main() {
    shopTests()
    ordersTests()
    if (Check.failures > 0) {
        System.err.println("${Check.failures} check(s) failed")
        exitProcess(1)
    }
    println("all checks passed")
}
