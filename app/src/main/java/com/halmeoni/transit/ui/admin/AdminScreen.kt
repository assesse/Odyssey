package com.halmeoni.transit.ui.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.halmeoni.transit.ui.components.BadgeVariant
import com.halmeoni.transit.ui.components.OdysseyCard
import com.halmeoni.transit.ui.components.OdysseyIcons
import com.halmeoni.transit.ui.components.OdysseyOutlinedActionButton
import com.halmeoni.transit.ui.components.OdysseySectionHeader
import com.halmeoni.transit.ui.components.TopBar
import com.halmeoni.transit.ui.theme.OdysseyColors
import com.halmeoni.transit.ui.theme.OdysseyRadius
import com.halmeoni.transit.ui.theme.OdysseySpacing

@Composable
fun AdminScreen(
    viewModel: AdminViewModel,
    onGoHome: () -> Unit
) {
    val settings by viewModel.settings.collectAsState()

    Scaffold(
        containerColor = OdysseyColors.Canvas,
        topBar = {
            TopBar(
                title = "보호자 설정",
                onBackClick = onGoHome,
                onHomeClick = onGoHome
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(OdysseySpacing.Md),
            verticalArrangement = Arrangement.spacedBy(OdysseySpacing.Md)
        ) {
            // 1. 집 위치 설정
            OdysseyCard {
                OdysseySectionHeader(
                    title = "집 위치 설정",
                    icon = OdysseyIcons.Home,
                    badgeText = if (settings.isHomeConfigured) "등록 완료" else "미등록",
                    badgeVariant = if (settings.isHomeConfigured) BadgeVariant.Success else BadgeVariant.Danger
                )

                Spacer(modifier = Modifier.height(OdysseySpacing.Sm))

                OutlinedTextField(
                    value = settings.homeAddressInput,
                    onValueChange = { viewModel.onHomeAddressChanged(it) },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = MaterialTheme.typography.bodyLarge,
                    label = { Text("집 주소") },
                    placeholder = { Text("예: 서울시 종로구 세종대로 1") },
                    isError = settings.homeAddressError != null,
                    supportingText = settings.homeAddressError?.let { { Text(it) } },
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(OdysseySpacing.Xs))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs)
                ) {
                    OutlinedTextField(
                        value = settings.homeLatInput,
                        onValueChange = { viewModel.onHomeLatChanged(it) },
                        modifier = Modifier.weight(1f),
                        textStyle = MaterialTheme.typography.bodyLarge,
                        label = { Text("위도") },
                        placeholder = { Text("37.5665") },
                        isError = settings.homeLatError != null,
                        supportingText = settings.homeLatError?.let { { Text(it) } },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = settings.homeLngInput,
                        onValueChange = { viewModel.onHomeLngChanged(it) },
                        modifier = Modifier.weight(1f),
                        textStyle = MaterialTheme.typography.bodyLarge,
                        label = { Text("경도") },
                        placeholder = { Text("126.9780") },
                        isError = settings.homeLngError != null,
                        supportingText = settings.homeLngError?.let { { Text(it) } },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true
                    )
                }
            }

            // 2. 고정 목적지 관리
            OdysseyCard {
                OdysseySectionHeader(
                    title = "고정 목적지",
                    icon = OdysseyIcons.Place,
                    badgeText = "${settings.destinations.size} / 6",
                    badgeVariant = BadgeVariant.Info,
                    showBadgeDot = false
                )

                if (settings.destGeneralError != null) {
                    Spacer(modifier = Modifier.height(OdysseySpacing.Xs))
                    Text(
                        text = settings.destGeneralError!!,
                        color = OdysseyColors.DangerRed,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Spacer(modifier = Modifier.height(OdysseySpacing.Sm))

                if (settings.destinations.isEmpty()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(OdysseyRadius.Md),
                        color = OdysseyColors.SurfaceSubtle
                    ) {
                        Text(
                            text = "등록된 목적지가 없어요.\n아래 버튼을 눌러 추가해 주세요.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = OdysseyColors.TextSecondary,
                            modifier = Modifier.padding(OdysseySpacing.Md)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs)) {
                        settings.destinations.forEachIndexed { index, dest ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(OdysseyRadius.Md),
                                color = OdysseyColors.SurfaceSubtle,
                                border = BorderStroke(1.dp, OdysseyColors.BorderSubtle)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(OdysseySpacing.Sm)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${index + 1}. ${dest.displayName}",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = OdysseyColors.BrandPrimary,
                                            maxLines = 1,
                                            softWrap = false
                                        )
                                        if (dest.name.isNotBlank() && dest.name != dest.displayName) {
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = "(${dest.name})",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = OdysseyColors.TextSecondary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(2.dp))

                                    Text(
                                        text = "${dest.latitude}, ${dest.longitude}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = OdysseyColors.TextTertiary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )

                                    Spacer(modifier = Modifier.height(OdysseySpacing.Xs))
                                    HorizontalDivider(color = OdysseyColors.BorderSubtle)
                                    Spacer(modifier = Modifier.height(OdysseySpacing.Xs))

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            IconButton(
                                                onClick = { viewModel.moveDestinationUp(dest.id) },
                                                enabled = index > 0
                                            ) {
                                                Icon(
                                                    imageVector = OdysseyIcons.ArrowUp,
                                                    contentDescription = "위로 이동",
                                                    tint = if (index > 0) OdysseyColors.TextPrimary else OdysseyColors.BorderStrong
                                                )
                                            }
                                            IconButton(
                                                onClick = { viewModel.moveDestinationDown(dest.id) },
                                                enabled = index < settings.destinations.size - 1
                                            ) {
                                                Icon(
                                                    imageVector = OdysseyIcons.ArrowDown,
                                                    contentDescription = "아래로 이동",
                                                    tint = if (index < settings.destinations.size - 1) OdysseyColors.TextPrimary else OdysseyColors.BorderStrong
                                                )
                                            }
                                        }

                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            OdysseyOutlinedActionButton(
                                                text = "수정",
                                                icon = OdysseyIcons.Edit,
                                                onClick = { viewModel.openEditDestinationDialog(dest) },
                                                contentColor = OdysseyColors.BrandPrimary,
                                                borderColor = OdysseyColors.BorderStrong
                                            )
                                            OdysseyOutlinedActionButton(
                                                text = "삭제",
                                                icon = OdysseyIcons.Delete,
                                                onClick = { viewModel.deleteDestination(dest.id) },
                                                contentColor = OdysseyColors.DangerRed,
                                                borderColor = OdysseyColors.DangerRed.copy(alpha = 0.5f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (settings.destinations.size < 6) {
                    Spacer(modifier = Modifier.height(OdysseySpacing.Sm))
                    Button(
                        onClick = { viewModel.openAddDestinationDialog() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = OdysseyColors.BrandPrimary,
                            contentColor = OdysseyColors.TextOnDark
                        ),
                        shape = RoundedCornerShape(OdysseyRadius.Md),
                        contentPadding = PaddingValues(horizontal = OdysseySpacing.Md, vertical = OdysseySpacing.Sm)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = OdysseyIcons.Add,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "새 목적지 추가",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }
            }

            // 3. ODsay 경로탐색 키
            ApiKeyCard(
                title = "ODsay 경로탐색 키",
                description = "대중교통 경로 탐색에 필요한 필수 인증키입니다.",
                label = "ODsay API Key",
                value = settings.apiKeyInput,
                isConfigured = settings.isApiKeyConfigured,
                onValueChange = { viewModel.onApiKeyChanged(it) }
            )

            // 4. 실시간 버스 인증키
            ApiKeyCard(
                title = "실시간 버스 인증키",
                description = "서울/경기 버스 도착정보 (공공데이터포털 일반 인증키).",
                label = "공공데이터 버스 키 (선택)",
                value = settings.busApiKeyInput,
                isConfigured = settings.isBusApiKeyConfigured,
                onValueChange = { viewModel.onBusApiKeyChanged(it) }
            )

            // 5. 실시간 지하철 인증키
            ApiKeyCard(
                title = "실시간 지하철 인증키",
                description = "수도권 전철 도착정보 (서울 열린데이터광장 인증키).",
                label = "서울 지하철 키 (선택)",
                value = settings.subwayApiKeyInput,
                isConfigured = settings.isSubwayApiKeyConfigured,
                onValueChange = { viewModel.onSubwayApiKeyChanged(it) }
            )

            // 6. 비밀번호 (PIN) 변경
            OdysseyCard {
                OdysseySectionHeader(
                    title = "비밀번호(PIN) 변경",
                    icon = OdysseyIcons.Lock
                )
                Spacer(modifier = Modifier.height(OdysseySpacing.Xs))
                Text(
                    text = "변경할 때만 새 4자리 숫자를 입력해 주세요.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = OdysseyColors.TextSecondary
                )
                Spacer(modifier = Modifier.height(OdysseySpacing.Sm))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs)
                ) {
                    OutlinedTextField(
                        value = settings.newPinInput,
                        onValueChange = { viewModel.onNewPinChanged(it) },
                        modifier = Modifier.weight(1f),
                        textStyle = MaterialTheme.typography.bodyLarge,
                        label = { Text("새 PIN") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = settings.confirmPinInput,
                        onValueChange = { viewModel.onConfirmPinChanged(it) },
                        modifier = Modifier.weight(1f),
                        textStyle = MaterialTheme.typography.bodyLarge,
                        label = { Text("새 PIN 확인") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        singleLine = true
                    )
                }

                if (settings.pinChangeError != null) {
                    Spacer(modifier = Modifier.height(OdysseySpacing.Xxs))
                    Text(
                        text = settings.pinChangeError!!,
                        color = OdysseyColors.DangerRed,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            // 7. API 사용 통계
            OdysseyCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = OdysseyIcons.BarChart,
                            contentDescription = null,
                            tint = OdysseyColors.BrandPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "오늘 경로 조회",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = OdysseyColors.TextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = "${settings.apiCallCount}회",
                        style = MaterialTheme.typography.titleMedium,
                        color = OdysseyColors.BrandPrimary,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            if (settings.saveErrorMessage != null) {
                Text(
                    text = settings.saveErrorMessage!!,
                    color = OdysseyColors.DangerRed,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // 8. 전체 저장 버튼
            Button(
                onClick = {
                    if (viewModel.saveAllSettings()) {
                        onGoHome()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 60.dp),
                shape = RoundedCornerShape(OdysseyRadius.Lg),
                colors = ButtonDefaults.buttonColors(
                    containerColor = OdysseyColors.HomeGreen,
                    contentColor = OdysseyColors.TextOnDark
                ),
                contentPadding = PaddingValues(horizontal = OdysseySpacing.Lg, vertical = OdysseySpacing.Md)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs)
                ) {
                    Icon(
                        imageVector = OdysseyIcons.Save,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "설정 저장하기",
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }

            Spacer(modifier = Modifier.height(OdysseySpacing.Xs))
        }
    }

    // Add / Edit Destination Dialog
    if (settings.isDestDialogVisible) {
        AlertDialog(
            onDismissRequest = { viewModel.closeDestinationDialog() },
            containerColor = OdysseyColors.Surface,
            title = {
                Text(
                    text = if (settings.editingDestId != null) "목적지 수정" else "새 목적지 추가",
                    style = MaterialTheme.typography.titleLarge,
                    color = OdysseyColors.TextPrimary
                )
            },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs)
                ) {
                    OutlinedTextField(
                        value = settings.destShortNameInput,
                        onValueChange = { viewModel.onDestShortNameChanged(it) },
                        textStyle = MaterialTheme.typography.bodyLarge,
                        label = { Text("표시 이름") },
                        placeholder = { Text("예: 병원") },
                        isError = settings.destShortNameError != null,
                        supportingText = settings.destShortNameError?.let { { Text(it) } },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = settings.destFullNameInput,
                        onValueChange = { viewModel.onDestFullNameChanged(it) },
                        textStyle = MaterialTheme.typography.bodyLarge,
                        label = { Text("상세 명칭") },
                        placeholder = { Text("예: 서울대학교병원") },
                        isError = settings.destFullNameError != null,
                        supportingText = settings.destFullNameError?.let { { Text(it) } },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = settings.destLatInput,
                        onValueChange = { viewModel.onDestLatChanged(it) },
                        textStyle = MaterialTheme.typography.bodyLarge,
                        label = { Text("위도") },
                        placeholder = { Text("예: 37.5796") },
                        isError = settings.destLatError != null,
                        supportingText = settings.destLatError?.let { { Text(it) } },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = settings.destLngInput,
                        onValueChange = { viewModel.onDestLngChanged(it) },
                        textStyle = MaterialTheme.typography.bodyLarge,
                        label = { Text("경도") },
                        placeholder = { Text("예: 126.9990") },
                        isError = settings.destLngError != null,
                        supportingText = settings.destLngError?.let { { Text(it) } },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { viewModel.saveDestinationFromDialog() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OdysseyColors.BrandPrimary,
                        contentColor = OdysseyColors.TextOnDark
                    ),
                    shape = RoundedCornerShape(OdysseyRadius.Sm)
                ) {
                    Text("저장", style = MaterialTheme.typography.labelLarge)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { viewModel.closeDestinationDialog() }
                ) {
                    Text(
                        "취소",
                        style = MaterialTheme.typography.labelLarge,
                        color = OdysseyColors.TextSecondary
                    )
                }
            }
        )
    }
}

@Composable
private fun ApiKeyCard(
    title: String,
    description: String,
    label: String,
    value: String,
    isConfigured: Boolean,
    onValueChange: (String) -> Unit
) {
    OdysseyCard {
        OdysseySectionHeader(
            title = title,
            icon = OdysseyIcons.Key,
            badgeText = if (isConfigured) "설정됨" else "미설정",
            badgeVariant = if (isConfigured) BadgeVariant.Success else BadgeVariant.Danger
        )
        Spacer(modifier = Modifier.height(OdysseySpacing.Xs))
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = OdysseyColors.TextSecondary
        )
        Spacer(modifier = Modifier.height(OdysseySpacing.Sm))
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            textStyle = MaterialTheme.typography.bodyLarge,
            label = { Text(label) },
            singleLine = true
        )
    }
}
