package shop

/** A tiny test helper: no test framework to download. */
object Check {
    var failures = 0

    fun equal(what: String, actual: Int, expected: Int) {
        if (actual != expected) {
            System.err.println("FAILED: $what == $expected (got $actual)")
            failures++
        }
    }
}
