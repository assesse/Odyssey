package com.halmeoni.transit.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.halmeoni.transit.ui.theme.OdysseyColors
import com.halmeoni.transit.ui.theme.OdysseyRadius
import com.halmeoni.transit.ui.theme.OdysseySizes
import com.halmeoni.transit.ui.theme.OdysseySpacing

@Composable
fun TopBar(
    title: String,
    onBackClick: (() -> Unit)? = null,
    onHomeClick: (() -> Unit)? = null
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = OdysseyColors.BrandPrimary,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = OdysseySizes.TopBarHeight)
                .padding(horizontal = OdysseySpacing.Sm, vertical = OdysseySpacing.Xs),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (onBackClick != null) {
                Button(
                    onClick = onBackClick,
                    modifier = Modifier
                        .heightIn(min = OdysseySizes.TopBarButtonHeight)
                        .defaultMinSize(minWidth = OdysseySizes.TopBarButtonMinWidth),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OdysseyColors.Surface,
                        contentColor = OdysseyColors.TextPrimary
                    ),
                    shape = RoundedCornerShape(OdysseyRadius.Sm),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = OdysseyIcons.Back,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "뒤로",
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
                Spacer(modifier = Modifier.width(OdysseySpacing.Sm))
            } else {
                Spacer(modifier = Modifier.width(OdysseySpacing.Xxs))
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = OdysseyColors.TextOnDark,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )

            if (onHomeClick != null) {
                Spacer(modifier = Modifier.width(OdysseySpacing.Sm))
                Button(
                    onClick = onHomeClick,
                    modifier = Modifier
                        .heightIn(min = OdysseySizes.TopBarButtonHeight)
                        .defaultMinSize(minWidth = OdysseySizes.TopBarButtonMinWidth),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OdysseyColors.HomeGreen,
                        contentColor = OdysseyColors.TextOnDark
                    ),
                    shape = RoundedCornerShape(OdysseyRadius.Sm),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = OdysseyIcons.Home,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "홈",
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }
    }
}
