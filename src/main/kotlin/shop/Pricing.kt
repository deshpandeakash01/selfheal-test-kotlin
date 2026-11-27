package shop

/** Shared constants. Prices are whole cents, so all arithmetic is exact. */
object Pricing {
    /** Tax rate in percent. */
    const val DEFAULT_TAX_RATE = 18

    /** Order total (cents) from which shipping is free. */
    const val FREE_SHIPPING_FROM = 50000

    /** Shipping fee (cents) below the threshold. */
    const val SHIPPING_FEE = 4900
}
