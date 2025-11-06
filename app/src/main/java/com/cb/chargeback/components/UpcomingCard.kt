package com.cb.chargeback.components
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun UpcomingCard(title: String, amount: String, dueInDays: Int?) {
    Card(modifier = Modifier
        .width(140.dp)
        .height(90.dp), shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors()) {
        Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Text(text = title)
            Text(text = amount)
        }
    }
}