package com.retail.agent.cartrecovery

import org.springframework.stereotype.Service

@Service
interface CampaignService {
    fun executeCampaign(cart: AbandonedCart, strategy: RecoveryStrategy): RecoveryResult
}
