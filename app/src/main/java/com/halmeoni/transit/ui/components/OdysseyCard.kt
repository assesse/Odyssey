package com.halmeoni.transit.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.halmeoni.transit.ui.theme.OdysseyColors
import com.halmeoni.transit.ui.theme.OdysseyRadius
import com.halmeoni.transit.ui.theme.OdysseySizes
import com.halmeoni.transit.ui.theme.OdysseySpacing

enum class BadgeVariant {
    Success,
    Danger,
    Info,
    Warning,
    Neutral
}

@Composable
fun OdysseyCard(
    modifier: Modifier = Modifier,
    containerColor: Color = OdysseyColors.Surface,
    contentPadding: PaddingValues = PaddingValues(OdysseySpacing.Md),
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(OdysseyRadius.Lg),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = BorderStroke(1.dp, OdysseyColors.BorderSubtle)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPadding),
            content = content
        )
    }
}

@Composable
fun OdysseyStatusBadge(
    text: String,
    variant: BadgeVariant,
    modifier: Modifier = Modifier,
    showDot: Boolean = false
) {
    val (bgColor, fgColor) = when (variant) {
        BadgeVariant.Success -> OdysseyColors.HomeGreenContainer to OdysseyColors.HomeGreen
        BadgeVariant.Danger -> OdysseyColors.DangerRedContainer to OdysseyColors.DangerRed
        BadgeVariant.Info -> OdysseyColors.BrandPrimaryContainer to OdysseyColors.BrandPrimary
        BadgeVariant.Warning -> OdysseyColors.WarningAmberContainer to OdysseyColors.WarningAmber
        BadgeVariant.Neutral -> OdysseyColors.SurfaceSubtle to OdysseyColors.TextSecondary
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(OdysseyRadius.Pill),
        color = bgColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            if (showDot) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(color = fgColor, shape = CircleShape)
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium,
                color = fgColor,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

@Composable
fun OdysseySectionHeader(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    iconTint: Color = OdysseyColors.BrandPrimary,
    badgeText: String? = null,
    badgeVariant: BadgeVariant = BadgeVariant.Neutral,
    showBadgeDot: Boolean = true
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = OdysseyColors.TextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )
        if (!badgeText.isNullOrBlank()) {
            OdysseyStatusBadge(
                text = badgeText,
                variant = badgeVariant,
                showDot = showBadgeDot
            )
        }
    }
}

@Composable
fun OdysseyOutlinedActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    contentColor: Color = OdysseyColors.BrandPrimary,
    borderColor: Color = OdysseyColors.BorderStrong,
    isLoading: Boolean = false,
    enabled: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled && !isLoading,
        modifier = modifier.heightIn(min = OdysseySizes.CompactButtonMinHeight),
        shape = RoundedCornerShape(OdysseyRadius.Sm),
        border = BorderStroke(1.dp, if (enabled) borderColor else OdysseyColors.BorderSubtle),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = OdysseyColors.Surface,
            contentColor = contentColor,
            disabledContentColor = OdysseyColors.TextTertiary
        ),
        contentPadding = PaddingValues(horizontal = OdysseySpacing.Sm, vertical = OdysseySpacing.Xs)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(16.dp),
                strokeWidth = 2.dp,
                color = contentColor
            )
        } else {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelLarge,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}
