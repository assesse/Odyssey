package com.halmeoni.transit.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.halmeoni.transit.domain.model.Destination
import com.halmeoni.transit.ui.components.BigButton
import com.halmeoni.transit.ui.components.OdysseyCard
import com.halmeoni.transit.ui.components.OdysseyIcons
import com.halmeoni.transit.ui.theme.OdysseyColors
import com.halmeoni.transit.ui.theme.OdysseySizes
import com.halmeoni.transit.ui.theme.OdysseySpacing

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onSelectDestination: (Destination) -> Unit,
    onGoHomeSelected: () -> Unit,
    onNavigateToPin: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.loadDestinations()
    }

    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OdysseyColors.Canvas)
    ) {
        // Brand Header Bar (5회 연속 탭 시 보호자 설정 진입)
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { viewModel.onLogoTapped(onNavigateToPin) },
            color = OdysseyColors.BrandPrimary,
            shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = OdysseySpacing.Lg, vertical = OdysseySpacing.Md),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "Odyssey 길찾기",
                    style = MaterialTheme.typography.headlineMedium,
                    color = OdysseyColors.TextOnDark
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "쉽고 빠른 대중교통 안내",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OdysseyColors.TextOnDark.copy(alpha = 0.82f)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = OdysseySpacing.Md, vertical = OdysseySpacing.Lg)
        ) {
            // Primary Hero CTA: 집으로 가기
            BigButton(
                text = "집으로 가기",
                subtitle = "현재 위치에서 우리 집으로",
                leadingIcon = OdysseyIcons.Home,
                trailingIcon = OdysseyIcons.ChevronRight,
                onClick = onGoHomeSelected,
                backgroundColor = OdysseyColors.HomeGreen,
                minHeight = OdysseySizes.SeniorHeroButtonMinHeight
            )

            Spacer(modifier = Modifier.height(OdysseySpacing.Lg))

            // Section Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = OdysseySpacing.Xxs),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "자주 가는 곳",
                    style = MaterialTheme.typography.labelLarge,
                    color = OdysseyColors.TextSecondary
                )
                if (uiState.destinations.isNotEmpty()) {
                    Text(
                        text = "${uiState.destinations.size}곳",
                        style = MaterialTheme.typography.labelMedium,
                        color = OdysseyColors.TextTertiary
                    )
                }
            }

            Spacer(modifier = Modifier.height(OdysseySpacing.Sm))

            // Fixed Destinations List or Empty State
            if (uiState.destinations.isEmpty()) {
                OdysseyCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(
                        horizontal = OdysseySpacing.Lg,
                        vertical = OdysseySpacing.Xxl
                    )
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(
                                    color = OdysseyColors.BrandPrimaryContainer,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = OdysseyIcons.Place,
                                contentDescription = null,
                                tint = OdysseyColors.BrandPrimary,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(OdysseySpacing.Md))
                        Text(
                            text = "등록된 목적지가 없어요",
                            style = MaterialTheme.typography.titleMedium,
                            color = OdysseyColors.TextPrimary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(OdysseySpacing.Xs))
                        Text(
                            text = "상단 제목을 5번 연속 눌러\n보호자 설정에서 목적지를 등록해 주세요.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = OdysseyColors.TextSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(OdysseySpacing.Sm),
                    contentPadding = PaddingValues(bottom = OdysseySpacing.Md)
                ) {
                    items(uiState.destinations) { destination ->
                        val subtitle = if (destination.name.isNotBlank() && destination.name != destination.displayName) {
                            destination.name
                        } else {
                            null
                        }
                        BigButton(
                            text = destination.displayName,
                            subtitle = subtitle,
                            leadingIcon = OdysseyIcons.Place,
                            trailingIcon = OdysseyIcons.ChevronRight,
                            onClick = { onSelectDestination(destination) },
                            backgroundColor = OdysseyColors.BrandPrimary,
                            minHeight = OdysseySizes.SeniorButtonMinHeight
                        )
                    }
                }
            }
        }
    }
}
