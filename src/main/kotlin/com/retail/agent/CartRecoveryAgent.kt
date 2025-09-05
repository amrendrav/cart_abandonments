package com.retail.agent.cartrecovery

import com.embabel.agent.api.annotation.Action
import com.embabel.agent.api.annotation.Agent
import com.retail.service.CustomerService
import org.springframework.stereotype.Component
import java.time.Duration

/**
 * Agent responsible for detecting abandoned carts and orchestrating personalized recovery campaigns.
 */
@Agent(description = "Recover abandoned carts through intelligent multi-channel campaigns")
@Component
class CartRecoveryAgent(
    private val cartService: CartService,
    private val customerService: CustomerService,
    private val campaignService: CampaignService
) {

    @Action
    fun detectAbandonedCarts(): List<AbandonedCart> =
        cartService.findAbandonedCarts(Duration.ofMinutes(30))

    @Action
    fun analyzeCustomerBehavior(cart: AbandonedCart): CustomerInsights =
        PromptRunner().createObject("""
            Analyze this abandoned cart and customer profile:
            Cart: ${'$'}{cart.items.joinToString { "${'$'}{it.productName} - $${'$'}{it.price}" }}
            Customer: ${'$'}{cart.customerId}
            
            Determine the likely abandonment reason and optimal recovery approach.
            Consider: price sensitivity, product preferences, timing patterns.
        """)

    @Action(toolGroups = ["EMAIL", "SMS"])
    fun createPersonalizedMessage(
        cart: AbandonedCart,
        insights: CustomerInsights
    ): RecoveryMessage =
        PromptRunner().createObject("""
            Create a personalized cart recovery message for:
            Customer: ${'$'}{insights.customerProfile.name}
            Abandonment reason: ${'$'}{insights.abandonmentReason}
            Preferred channel: ${'$'}{insights.preferredChannel}
            
            Include appropriate incentive and compelling call-to-action.
            Keep message concise and actionable.
        """)

    @Action
    fun calculateOptimalIncentive(cart: AbandonedCart, insights: CustomerInsights): Incentive {
        val cartValue = cart.items.sumOf { it.price }
        val customerTier = insights.customerProfile.preferences["loyaltyTier"] ?: ""
        return when {
            insights.priceSensitive && cartValue > 100 ->
                Incentive.Percentage(10, maxDiscount = 25.0)
            customerTier == "PREMIUM" ->
                Incentive.FreeShipping
            else ->
                Incentive.Percentage(5, maxDiscount = 10.0)
        }
    }

    @Action
    @AchievesGoal(description = "Cart recovery campaign has been executed successfully")
    fun executeRecoveryCampaign(
        cart: AbandonedCart,
        message: RecoveryMessage,
        incentive: Incentive
    ): RecoveryResult {
        val strategy = RecoveryStrategy(
            strategyId = "auto-generated",
            name = "Personalized Recovery",
            description = message.content,
            steps = listOf<RecoveryStep>() // Specify type explicitly
        )
        return campaignService.executeCampaign(cart, strategy)
    }
}
