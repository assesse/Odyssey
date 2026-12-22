package com.halmeoni.transit.ui.confirm

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.halmeoni.transit.ui.components.BigButton
import com.halmeoni.transit.ui.components.OdysseyCard
import com.halmeoni.transit.ui.components.OdysseyIcons
import com.halmeoni.transit.ui.components.TopBar
import com.halmeoni.transit.ui.theme.OdysseyColors
import com.halmeoni.transit.ui.theme.OdysseyRadius
import com.halmeoni.transit.ui.theme.OdysseySpacing

@Composable
fun ConfirmScreen(
    destinationName: String,
    onConfirm: () -> Unit,
    onCancel: () -> Unit,
    onGoHome: () -> Unit
) {
    val isHome = destinationName.contains("집")

    Scaffold(
        containerColor = OdysseyColors.Canvas,
        topBar = {
            TopBar(
                title = "목적지 확인",
                onBackClick = onCancel,
                onHomeClick = onGoHome
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = OdysseySpacing.Lg, vertical = OdysseySpacing.Xl)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            OdysseyCard(
                contentPadding = PaddingValues(
                    horizontal = OdysseySpacing.Lg,
                    vertical = OdysseySpacing.Xxl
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
                                color = if (isHome) OdysseyColors.HomeGreenContainer else OdysseyColors.BrandPrimaryContainer,
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isHome) OdysseyIcons.Home else OdysseyIcons.Place,
                            contentDescription = null,
                            tint = if (isHome) OdysseyColors.HomeGreen else OdysseyColors.BrandPrimary,
                            modifier = Modifier.size(32.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(OdysseySpacing.Lg))

                    Text(
                        text = withRoParticle(destinationName),
                        style = MaterialTheme.typography.displayLarge,
                        color = if (isHome) OdysseyColors.HomeGreen else OdysseyColors.BrandPrimary,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(OdysseySpacing.Xs))

                    Text(
                        text = "길 안내를 시작할까요?",
                        style = MaterialTheme.typography.headlineSmall,
                        color = OdysseyColors.TextPrimary,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(OdysseySpacing.Xxl))

            BigButton(
                text = "네, 길 찾기",
                onClick = onConfirm,
                backgroundColor = OdysseyColors.HomeGreen,
                minHeight = 76.dp
            )

            Spacer(modifier = Modifier.height(OdysseySpacing.Sm))

            OutlinedButton(
                onClick = onCancel,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 60.dp),
                shape = RoundedCornerShape(OdysseyRadius.Lg),
                border = BorderStroke(1.5.dp, OdysseyColors.BorderStrong),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = OdysseyColors.Surface,
                    contentColor = OdysseyColors.TextPrimary
                ),
                contentPadding = PaddingValues(
                    horizontal = OdysseySpacing.Lg,
                    vertical = OdysseySpacing.Sm
                )
            ) {
                Text(
                    text = "아니오, 돌아가기",
                    style = MaterialTheme.typography.titleLarge,
                    color = OdysseyColors.TextPrimary
                )
            }
        }
    }
}

/**
 * Appends natural Korean directional particle "로" or "으로" based on the last Hangul syllable.
 * Words ending with no jongseong or ㄹ(8) take "로"; all other Hangul jongseongs take "으로".
 */
private fun withRoParticle(name: String): String {
    val trimmed = name.trim()
    if (trimmed.isEmpty()) return name
    val last = trimmed.last()
    return if (last in '\uAC00'..'\uD7A3') {
        val jongseong = (last.code - 0xAC00) % 28
        if (jongseong == 0 || jongseong == 8) "${trimmed}로" else "${trimmed}으로"
    } else {
        "${trimmed}(으)로"
    }
}
