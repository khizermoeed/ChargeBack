package com.cb.chargeback.data

import kotlinx.coroutines.delay

class FakeRepository {
    suspend fun fetchSummary(): Summary {
        delay(200)
        return Summary(
            subscriptionsCost = "$185",
            totalCost = "$185",
            graphPoints = listOf(30f, 40f, 35f, 55f, 45f, 70f)
        )
    }

    suspend fun fetchUpcoming(): List<Subscription> {
        delay(200)
        return listOf(
            Subscription(id = "1", title = "Paramount+", amount = "$13", provider = "Paramount", dueInDays = 2),
            Subscription(id = "2", title = "Disney Plus", amount = "$7", provider = "Disney", dueInDays = 2),
            Subscription(id = "3", title = "Netflix", amount = "$15", provider = "Netflix", dueInDays = null)
        )
    }

    suspend fun fetchRecentlyPaid(): List<Subscription> {
        delay(200)
        return listOf(
            Subscription(id = "4", title = "Netflix", amount = "$12", provider = "Netflix", dueInDays = null),
            Subscription(id = "5", title = "Spotify", amount = "$9", provider = "Spotify", dueInDays = null)
        )
    }
}