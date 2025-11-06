package com.cb.chargeback

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cb.chargeback.components.BottomNav
import com.cb.chargeback.components.ChartCard
import com.cb.chargeback.components.SummaryCard
import com.cb.chargeback.components.TopBar
import com.cb.chargeback.components.UpcomingCard
import com.cb.chargeback.viewmodel.MainViewModel


@Composable
fun MainScreen(viewModel: MainViewModel) {
    val summary = viewModel.summary.collectAsState().value
    val upcoming = viewModel.upcoming.collectAsState().value
    val recent = viewModel.recent.collectAsState().value

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        TopBar(title = "Chargeback")

        Spacer(modifier = Modifier.height(8.dp))

        if (summary != null) {
            SummaryCard(subscriptions = summary.subscriptionsCost, total = summary.totalCost)
            ChartCard(points = summary.graphPoints)
        }

        Text(text = "Upcoming bills", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(upcoming) { item ->
                UpcomingCard(title = item.title, amount = item.amount, dueInDays = item.dueInDays)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(text = "Recently paid", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(8.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(recent) { item ->
                UpcomingCard(title = item.title, amount = item.amount, dueInDays = item.dueInDays)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        BottomNav()
    }
}