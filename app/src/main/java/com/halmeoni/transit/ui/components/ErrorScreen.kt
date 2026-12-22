package com.halmeoni.transit.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.halmeoni.transit.ui.theme.OdysseyColors
import com.halmeoni.transit.ui.theme.OdysseySpacing

@Composable
fun ErrorScreen(
    errorMessage: String,
    onRetry: () -> Unit,
    onGoHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OdysseyColors.Canvas)
            .padding(OdysseySpacing.Lg),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OdysseyCard(
            contentPadding = PaddingValues(
                horizontal = OdysseySpacing.Lg,
                vertical = OdysseySpacing.Xl
            )
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .background(
                            color = OdysseyColors.DangerRedContainer,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = OdysseyIcons.Warning,
                        contentDescription = null,
                        tint = OdysseyColors.DangerRed,
                        modifier = Modifier.size(34.dp)
                    )
                }
                Spacer(modifier = Modifier.height(OdysseySpacing.Md))
                Text(
                    text = errorMessage,
                    style = MaterialTheme.typography.titleLarge,
                    color = OdysseyColors.TextPrimary,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(OdysseySpacing.Xl))
        BigButton(
            text = "다시 시도",
            onClick = onRetry,
            backgroundColor = OdysseyColors.BrandPrimary,
            minHeight = 64.dp
        )
        Spacer(modifier = Modifier.height(OdysseySpacing.Sm))
        BigButton(
            text = "처음으로",
            onClick = onGoHome,
            backgroundColor = OdysseyColors.HomeGreen,
            minHeight = 64.dp
        )
    }
}
