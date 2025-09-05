package com.retail.agent.cartrecovery

sealed class Incentive {
    data class Percentage(val percent: Int, val maxDiscount: Double) : Incentive()
    object FreeShipping : Incentive()
}
