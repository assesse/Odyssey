package com.halmeoni.transit.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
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
fun LoadingScreen(
    message: String = "길을 찾고 있어요...",
    onCancel: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OdysseyColors.Canvas)
            .padding(OdysseySpacing.Xl),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OdysseyCard(
            contentPadding = PaddingValues(
                horizontal = OdysseySpacing.Xl,
                vertical = OdysseySpacing.Xxl
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = OdysseySpacing.Xs),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .size(56.dp)
                        .align(Alignment.CenterHorizontally),
                    strokeWidth = 5.dp,
                    color = OdysseyColors.BrandPrimary,
                    trackColor = OdysseyColors.BrandPrimaryContainer
                )
                Spacer(modifier = Modifier.height(OdysseySpacing.Lg))
                Text(
                    text = message,
                    style = MaterialTheme.typography.headlineSmall,
                    color = OdysseyColors.TextPrimary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(OdysseySpacing.Xs))
                Text(
                    text = "잠시만 기다려 주세요",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OdysseyColors.TextSecondary,
                    textAlign = TextAlign.Center
                )
            }
        }

        if (onCancel != null) {
            Spacer(modifier = Modifier.height(OdysseySpacing.Lg))
            BigButton(
                text = "취소",
                onClick = onCancel,
                backgroundColor = OdysseyColors.DangerRed,
                minHeight = 60.dp
            )
        }
    }
}
