package com.retail.agent.cartrecovery

@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.RUNTIME)
annotation class AchievesGoal(val description: String)
