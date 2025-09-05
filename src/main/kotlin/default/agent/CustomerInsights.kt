package com.retail.agent.cartrecovery

data class CustomerInsights(
    val abandonmentReason: String,
    val preferredChannel: String,
    val priceSensitive: Boolean,
    val customerProfile: CustomerProfile
)
