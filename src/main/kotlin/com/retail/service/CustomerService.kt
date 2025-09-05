package com.retail.service

import com.retail.agent.cartrecovery.CustomerProfile
import org.springframework.stereotype.Service

@Service
interface CustomerService {
    fun getCustomerProfile(customerId: String): CustomerProfile
    fun updateCustomerEngagement(customerId: String, engagement: Engagement)
}

// Placeholder for Engagement
data class Engagement(
    val type: String,
    val timestamp: String,
    val details: String? = null
)
