package com.retail.agent.cartrecovery

/**
 * Represents a customer's profile, including behavior and preferences.
 */
data class CustomerProfile(
    val customerId: String,
    val email: String,
    val name: String?,
    val preferences: Map<String, String> = emptyMap(),
    val purchaseHistory: List<String> = emptyList(),
    val abandonedCarts: List<String> = emptyList()
)
