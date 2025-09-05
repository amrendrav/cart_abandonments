package com.retail.agent.cartrecovery

/**
 * Represents a campaign execution plan for recovering abandoned carts.
 */
data class RecoveryStrategy(
    val strategyId: String,
    val name: String,
    val description: String?,
    val steps: List<RecoveryStep>
)

data class RecoveryStep(
    val stepOrder: Int,
    val action: String,
    val delayMinutes: Int,
    val messageTemplate: String
)
