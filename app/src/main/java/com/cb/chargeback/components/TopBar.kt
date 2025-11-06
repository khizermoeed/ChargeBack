package com.cb.chargeback.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TopBar(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical =  16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(2f))
        IconButton(
            onClick = { /* TODO */ },
            modifier = Modifier
                .size(48.dp) // ensures perfect circle
                .background(
                    color = Color(0xFFEFF3F6),
                    shape = CircleShape
                )
        ) {

            Icon(
                imageVector = Icons.Default.Notifications,
                contentDescription = "Alerts",
                tint = Color(0xFF1A1A1A)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.Top)
                    .offset(x = (6).dp, y = (-6).dp)
                    .size(10.dp)
                    .background(Color.Red, CircleShape)
                    .border(1.dp, Color.White, CircleShape) // adds white outline for clarity
            )

        }

    }
}