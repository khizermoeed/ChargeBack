package com.cb.chargeback.data

import androidx.annotation.DrawableRes


data class Subscription(
    val id: String,
    val title: String,
    val amount: String,
    val provider: String,
    val dueInDays: Int? = null,
    @DrawableRes val logoRes: Int? = null
)

data class Summary(
    val subscriptionsCost: String,
    val totalCost: String,
    val graphPoints: List<Float>
)