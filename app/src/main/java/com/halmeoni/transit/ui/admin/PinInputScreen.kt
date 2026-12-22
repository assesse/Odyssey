package com.halmeoni.transit.ui.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.halmeoni.transit.ui.components.OdysseyIcons
import com.halmeoni.transit.ui.components.TopBar
import com.halmeoni.transit.ui.theme.OdysseyColors
import com.halmeoni.transit.ui.theme.OdysseyRadius
import com.halmeoni.transit.ui.theme.OdysseySizes
import com.halmeoni.transit.ui.theme.OdysseySpacing

@Composable
fun PinInputScreen(
    viewModel: AdminViewModel,
    onAuthSuccess: () -> Unit,
    onCancel: () -> Unit
) {
    val enteredPin by viewModel.enteredPin.collectAsState()
    val pinError by viewModel.pinError.collectAsState()

    Scaffold(
        containerColor = OdysseyColors.Canvas,
        topBar = {
            TopBar(
                title = "보호자 인증",
                onBackClick = onCancel,
                onHomeClick = null
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = OdysseySpacing.Lg, vertical = OdysseySpacing.Md),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top prompt & PIN slots
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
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
                        imageVector = OdysseyIcons.Lock,
                        contentDescription = null,
                        tint = OdysseyColors.BrandPrimary,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.height(OdysseySpacing.Md))

                Text(
                    text = "PIN 4자리를 입력하세요",
                    style = MaterialTheme.typography.headlineSmall,
                    color = OdysseyColors.TextPrimary
                )

                Spacer(modifier = Modifier.height(OdysseySpacing.Lg))

                // 4 visual PIN slots
                Row(horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Sm)) {
                    for (i in 0 until 4) {
                        val isFilled = i < enteredPin.length
                        val borderColor = when {
                            pinError -> OdysseyColors.DangerRed
                            isFilled -> OdysseyColors.BrandPrimary
                            else -> OdysseyColors.BorderStrong
                        }
                        Box(
                            modifier = Modifier
                                .size(width = 48.dp, height = 56.dp)
                                .background(
                                    color = OdysseyColors.Surface,
                                    shape = RoundedCornerShape(OdysseyRadius.Md)
                                )
                                .border(
                                    width = if (isFilled || pinError) 2.dp else 1.5.dp,
                                    color = borderColor,
                                    shape = RoundedCornerShape(OdysseyRadius.Md)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isFilled) {
                                Box(
                                    modifier = Modifier
                                        .size(14.dp)
                                        .background(
                                            color = OdysseyColors.BrandPrimary,
                                            shape = CircleShape
                                        )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(OdysseySpacing.Sm))

                // Fixed-height error slot to prevent layout shift
                Box(
                    modifier = Modifier.height(28.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (pinError) {
                        Text(
                            text = "비밀번호가 올바르지 않습니다.",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = OdysseyColors.DangerRed
                        )
                    }
                }
            }

            // Bottom 3x4 numeric keypad
            val keypadRows = listOf(
                listOf("1", "2", "3"),
                listOf("4", "5", "6"),
                listOf("7", "8", "9"),
                listOf("CLEAR", "0", "")
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = OdysseySpacing.Xs),
                verticalArrangement = Arrangement.spacedBy(OdysseySpacing.Sm)
            ) {
                for (row in keypadRows) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Sm)
                    ) {
                        for (item in row) {
                            when (item) {
                                "" -> {
                                    Spacer(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(OdysseySizes.PinKeyHeight)
                                    )
                                }
                                "CLEAR" -> {
                                    Button(
                                        onClick = { viewModel.onPinClear() },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(OdysseySizes.PinKeyHeight),
                                        shape = RoundedCornerShape(OdysseyRadius.Md),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = OdysseyColors.SurfaceSubtle,
                                            contentColor = OdysseyColors.TextPrimary
                                        ),
                                        border = BorderStroke(1.dp, OdysseyColors.BorderSubtle),
                                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                                        contentPadding = PaddingValues(horizontal = OdysseySpacing.Xs, vertical = 0.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Icon(
                                                imageVector = OdysseyIcons.Backspace,
                                                contentDescription = null,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "지움",
                                                style = MaterialTheme.typography.labelLarge,
                                                maxLines = 1,
                                                softWrap = false
                                            )
                                        }
                                    }
                                }
                                else -> {
                                    Button(
                                        onClick = { viewModel.onPinDigitEntered(item, onAuthSuccess) },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(OdysseySizes.PinKeyHeight),
                                        shape = RoundedCornerShape(OdysseyRadius.Md),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = OdysseyColors.Surface,
                                            contentColor = OdysseyColors.TextPrimary
                                        ),
                                        border = BorderStroke(1.dp, OdysseyColors.BorderSubtle),
                                        elevation = ButtonDefaults.buttonElevation(
                                            defaultElevation = 1.dp,
                                            pressedElevation = 0.dp
                                        ),
                                        contentPadding = PaddingValues(0.dp)
                                    ) {
                                        Text(
                                            text = item,
                                            fontSize = 26.sp,
                                            lineHeight = 32.sp,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
