package com.retail.agent.cartrecovery

/**
 * Represents the performance metrics of a recovery campaign.
 */
data class RecoveryResult(
    val strategyId: String,
    val cartId: String,
    val recovered: Boolean,
    val recoveryTimeMinutes: Int?,
    val revenueRecovered: Double?,
    val stepsTaken: List<String>,
    val timestamp: String
)
