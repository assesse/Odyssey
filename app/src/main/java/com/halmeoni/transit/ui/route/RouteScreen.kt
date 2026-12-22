package com.halmeoni.transit.ui.route

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.halmeoni.transit.domain.model.RealtimeArrival
import com.halmeoni.transit.domain.model.RealtimeStatus
import com.halmeoni.transit.domain.model.RouteRequest
import com.halmeoni.transit.domain.model.RouteStep
import com.halmeoni.transit.domain.model.StepType
import com.halmeoni.transit.ui.components.BadgeVariant
import com.halmeoni.transit.ui.components.BigButton
import com.halmeoni.transit.ui.components.LoadingScreen
import com.halmeoni.transit.ui.components.OdysseyCard
import com.halmeoni.transit.ui.components.OdysseyIcons
import com.halmeoni.transit.ui.components.OdysseyOutlinedActionButton
import com.halmeoni.transit.ui.components.OdysseyStatusBadge
import com.halmeoni.transit.ui.components.TopBar
import com.halmeoni.transit.ui.theme.OdysseyColors
import com.halmeoni.transit.ui.theme.OdysseyRadius
import com.halmeoni.transit.ui.theme.OdysseySizes
import com.halmeoni.transit.ui.theme.OdysseySpacing
import com.halmeoni.transit.ui.theme.OdysseyTransitColors
import kotlin.math.roundToInt

@Composable
fun RouteScreen(
    request: RouteRequest,
    viewModel: RouteViewModel,
    onGoHome: () -> Unit,
    onBack: () -> Unit,
    onNavigateToAdmin: (() -> Unit)? = null
) {
    val uiState by viewModel.uiState.collectAsState()

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val fineGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
        val coarseGranted = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] ?: false
        if (fineGranted || coarseGranted) {
            viewModel.loadRoute(request)
        }
    }

    LaunchedEffect(request) {
        viewModel.loadRoute(request)
    }

    when (val state = uiState) {
        is RouteUiState.Idle -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(OdysseyColors.Canvas)
            )
        }
        is RouteUiState.Loading -> {
            LoadingScreen(
                message = "${state.destinationTitle} 가는\n가장 편한 길을 찾고 있어요",
                onCancel = {
                    viewModel.cancelSearch()
                    onGoHome()
                }
            )
        }
        is RouteUiState.Error -> {
            Scaffold(
                containerColor = OdysseyColors.Canvas,
                topBar = {
                    TopBar(
                        title = "${state.destinationTitle} 가는 길",
                        onBackClick = onBack,
                        onHomeClick = onGoHome
                    )
                }
            ) { paddingValues ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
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
                                text = state.message,
                                style = MaterialTheme.typography.titleLarge,
                                color = OdysseyColors.TextPrimary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(OdysseySpacing.Xl))

                    when (state.errorType) {
                        RouteErrorType.PERMISSION_REQUIRED -> {
                            BigButton(
                                text = "위치 권한 허용하기",
                                onClick = {
                                    permissionLauncher.launch(
                                        arrayOf(
                                            Manifest.permission.ACCESS_FINE_LOCATION,
                                            Manifest.permission.ACCESS_COARSE_LOCATION
                                        )
                                    )
                                },
                                backgroundColor = OdysseyColors.BrandPrimary,
                                minHeight = 64.dp
                            )
                            Spacer(modifier = Modifier.height(OdysseySpacing.Sm))
                        }
                        RouteErrorType.LOCATION_SERVICE_DISABLED -> {
                            BigButton(
                                text = "다시 확인",
                                onClick = { viewModel.retry() },
                                backgroundColor = OdysseyColors.BrandPrimary,
                                minHeight = 64.dp
                            )
                            Spacer(modifier = Modifier.height(OdysseySpacing.Sm))
                        }
                        RouteErrorType.CONFIGURATION_REQUIRED -> {
                            if (onNavigateToAdmin != null) {
                                BigButton(
                                    text = "보호자 설정 열기",
                                    onClick = onNavigateToAdmin,
                                    backgroundColor = OdysseyColors.BrandPrimary,
                                    minHeight = 64.dp
                                )
                                Spacer(modifier = Modifier.height(OdysseySpacing.Sm))
                            }
                        }
                        else -> {
                            BigButton(
                                text = "다시 시도",
                                onClick = { viewModel.retry() },
                                backgroundColor = OdysseyColors.BrandPrimary,
                                minHeight = 64.dp
                            )
                            Spacer(modifier = Modifier.height(OdysseySpacing.Sm))
                        }
                    }

                    BigButton(
                        text = "처음으로 돌아가기",
                        onClick = onGoHome,
                        backgroundColor = OdysseyColors.HomeGreen,
                        minHeight = 64.dp
                    )
                }
            }
        }
        is RouteUiState.Success -> {
            val route = state.currentDisplayRoute

            Scaffold(
                containerColor = OdysseyColors.Canvas,
                topBar = {
                    TopBar(
                        title = "${state.destinationTitle} 가는 길",
                        onBackClick = onBack,
                        onHomeClick = onGoHome
                    )
                },
                bottomBar = {
                    RouteBottomActionBar(
                        showAlternativeButton = state.totalRouteCount > 1,
                        onAlternativeClick = { viewModel.toggleNextRoute() },
                        onGoHomeClick = onGoHome
                    )
                }
            ) { paddingValues ->
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(
                        horizontal = OdysseySpacing.Md,
                        vertical = OdysseySpacing.Sm
                    ),
                    verticalArrangement = Arrangement.spacedBy(OdysseySpacing.Sm)
                ) {
                    // 상단 2단 분리 요약 카드
                    item {
                        OdysseyCard {
                            // 1단: 총 소요시간 + 경로 번호 배지
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "총 약 ${route.totalTime}분",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = OdysseyColors.BrandPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )

                                if (state.totalRouteCount > 1) {
                                    Spacer(modifier = Modifier.width(OdysseySpacing.Xs))
                                    OdysseyStatusBadge(
                                        text = "경로 ${state.currentRouteIndex + 1} / ${state.totalRouteCount}",
                                        variant = BadgeVariant.Info,
                                        showDot = false
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(OdysseySpacing.Sm))
                            HorizontalDivider(color = OdysseyColors.BorderSubtle)
                            Spacer(modifier = Modifier.height(OdysseySpacing.Sm))

                            // 2단: 도보/환승 정보 + 실시간 갱신 버튼
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "도보 ${route.totalWalkDistance}m · 환승 ${route.transferCount}회",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = OdysseyColors.TextSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.weight(1f)
                                )

                                Spacer(modifier = Modifier.width(OdysseySpacing.Xs))

                                OdysseyOutlinedActionButton(
                                    text = "실시간 갱신",
                                    icon = OdysseyIcons.Refresh,
                                    onClick = { viewModel.refreshRealtime() },
                                    isLoading = state.isRealtimeLoading,
                                    contentColor = OdysseyColors.BrandPrimary,
                                    borderColor = OdysseyColors.BorderStrong
                                )
                            }
                        }
                    }

                    // 단계별 이동 안내 카드
                    itemsIndexed(route.steps) { index, step ->
                        StepCard(
                            stepNumber = index + 1,
                            step = step,
                            realtimeStatus = state.realtimeStatusMap[index]
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RouteBottomActionBar(
    showAlternativeButton: Boolean,
    onAlternativeClick: () -> Unit,
    onGoHomeClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = OdysseyColors.Surface,
        shadowElevation = 4.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            HorizontalDivider(color = OdysseyColors.BorderSubtle)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = OdysseySpacing.Md, vertical = OdysseySpacing.Sm),
                horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Sm)
            ) {
                if (showAlternativeButton) {
                    Button(
                        onClick = onAlternativeClick,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = OdysseySizes.BottomBarButtonHeight),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = OdysseyColors.BrandPrimaryDark,
                            contentColor = OdysseyColors.TextOnDark
                        ),
                        shape = RoundedCornerShape(OdysseyRadius.Md),
                        contentPadding = PaddingValues(horizontal = OdysseySpacing.Sm, vertical = OdysseySpacing.Xs)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = OdysseyIcons.SwapRoutes,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = "다른 경로",
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }

                Button(
                    onClick = onGoHomeClick,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = OdysseySizes.BottomBarButtonHeight),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = OdysseyColors.HomeGreen,
                        contentColor = OdysseyColors.TextOnDark
                    ),
                    shape = RoundedCornerShape(OdysseyRadius.Md),
                    contentPadding = PaddingValues(horizontal = OdysseySpacing.Sm, vertical = OdysseySpacing.Xs)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = OdysseyIcons.Home,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Text(
                            text = "처음으로",
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }
    }
}

fun getTransitLineColor(step: RouteStep): Color {
    return when (step.type) {
        StepType.BUS -> {
            when (step.lineType) {
                11 -> OdysseyTransitColors.BusTrunk
                12 -> OdysseyTransitColors.BusBranch
                13 -> OdysseyTransitColors.BusCircular
                14, 4, 6, 15 -> OdysseyTransitColors.BusExpress
                3 -> OdysseyTransitColors.BusTown
                else -> {
                    val busNo = step.routeName ?: ""
                    when {
                        busNo.startsWith("M") || busNo.startsWith("9") -> OdysseyTransitColors.BusExpress
                        busNo.contains("마을") || busNo.contains("종로") || busNo.contains("마포") || busNo.contains("강남") -> OdysseyTransitColors.BusTown
                        busNo.length == 4 -> OdysseyTransitColors.BusBranch
                        else -> OdysseyTransitColors.BusTrunk
                    }
                }
            }
        }
        StepType.SUBWAY -> {
            when (step.subwayCode) {
                1 -> OdysseyTransitColors.Line1
                2 -> OdysseyTransitColors.Line2
                3 -> OdysseyTransitColors.Line3
                4 -> OdysseyTransitColors.Line4
                5 -> OdysseyTransitColors.Line5
                6 -> OdysseyTransitColors.Line6
                7 -> OdysseyTransitColors.Line7
                8 -> OdysseyTransitColors.Line8
                9 -> OdysseyTransitColors.Line9
                101 -> OdysseyTransitColors.Arex
                102 -> OdysseyTransitColors.Shinbundang
                104 -> OdysseyTransitColors.GyeonguiJungang
                109, 116 -> OdysseyTransitColors.SuinBundang
                117 -> OdysseyTransitColors.Sillim
                else -> {
                    val name = step.routeName ?: ""
                    when {
                        name.contains("1호선") -> OdysseyTransitColors.Line1
                        name.contains("2호선") -> OdysseyTransitColors.Line2
                        name.contains("3호선") -> OdysseyTransitColors.Line3
                        name.contains("4호선") -> OdysseyTransitColors.Line4
                        name.contains("5호선") -> OdysseyTransitColors.Line5
                        name.contains("6호선") -> OdysseyTransitColors.Line6
                        name.contains("7호선") -> OdysseyTransitColors.Line7
                        name.contains("8호선") -> OdysseyTransitColors.Line8
                        name.contains("9호선") -> OdysseyTransitColors.Line9
                        name.contains("신분당") -> OdysseyTransitColors.Shinbundang
                        name.contains("수인분당") -> OdysseyTransitColors.SuinBundang
                        name.contains("경의중앙") -> OdysseyTransitColors.GyeonguiJungang
                        name.contains("공항철도") -> OdysseyTransitColors.Arex
                        name.contains("신림") -> OdysseyTransitColors.Sillim
                        else -> OdysseyTransitColors.Line1
                    }
                }
            }
        }
        else -> OdysseyColors.TextSecondary
    }
}

@Composable
private fun StepNumberBadge(stepNumber: Int) {
    Box(
        modifier = Modifier
            .size(OdysseySizes.StepBadgeSize)
            .background(
                color = OdysseyColors.BrandPrimaryContainer,
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stepNumber.toString(),
            style = MaterialTheme.typography.labelLarge,
            color = OdysseyColors.BrandPrimary,
            fontWeight = FontWeight.ExtraBold,
            maxLines = 1,
            softWrap = false
        )
    }
}

@Composable
fun StepCard(
    stepNumber: Int,
    step: RouteStep,
    realtimeStatus: RealtimeStatus? = null
) {
    OdysseyCard {
        when (step.type) {
            StepType.WALK -> {
                val distText = if (step.distance > 0) " (${step.distance.roundToInt()}m)" else ""
                Row(verticalAlignment = Alignment.CenterVertically) {
                    StepNumberBadge(stepNumber = stepNumber)
                    Spacer(modifier = Modifier.width(OdysseySpacing.Sm))
                    Text(
                        text = "도보 ${step.sectionTime}분$distText",
                        style = MaterialTheme.typography.titleLarge,
                        color = OdysseyColors.TextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                }

                if (step.startName.isNotBlank() && step.endName.isNotBlank()) {
                    Spacer(modifier = Modifier.height(OdysseySpacing.Xs))
                    Text(
                        text = "${step.startName} → ${step.endName}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OdysseyColors.TextSecondary,
                        modifier = Modifier.padding(start = OdysseySizes.StepBadgeSize + OdysseySpacing.Sm)
                    )
                }
            }

            StepType.BUS, StepType.SUBWAY -> {
                val isBus = step.type == StepType.BUS
                val lineColor = getTransitLineColor(step)
                val badgeLabel = step.routeName ?: if (isBus) "버스" else "지하철"
                val boardLabel = if (isBus) "탑승 정류장" else "탑승역"
                val alightLabel = if (isBus) "하차 정류장" else "하차역"
                val countLabel = if (step.stationCount > 0) {
                    if (isBus) "+${step.stationCount}개 정류장" else "+${step.stationCount}개 역"
                } else {
                    "이동"
                }

                // Header: [순번] [노선색 배지] 탑승 (앞 아이콘 없음)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    StepNumberBadge(stepNumber = stepNumber)
                    Spacer(modifier = Modifier.width(OdysseySpacing.Xs))

                    Surface(
                        shape = RoundedCornerShape(OdysseyRadius.Sm),
                        color = lineColor
                    ) {
                        Text(
                            text = badgeLabel,
                            style = MaterialTheme.typography.titleMedium,
                            color = OdysseyColors.TextOnDark,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                            maxLines = 1,
                            softWrap = false
                        )
                    }

                    Spacer(modifier = Modifier.width(OdysseySpacing.Xs))

                    Text(
                        text = "탑승",
                        style = MaterialTheme.typography.titleLarge,
                        color = OdysseyColors.TextPrimary,
                        maxLines = 1,
                        softWrap = false
                    )
                }

                Spacer(modifier = Modifier.height(OdysseySpacing.Md))

                // Timeline Body: 좌측 노선색 레일 + 우측 탑승/실시간/하차 정보
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                ) {
                    // Left timeline rail
                    Column(
                        modifier = Modifier
                            .width(20.dp)
                            .fillMaxHeight()
                            .padding(top = 6.dp, bottom = 6.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(11.dp)
                                .background(color = lineColor, shape = CircleShape)
                        )
                        Box(
                            modifier = Modifier
                                .width(3.dp)
                                .weight(1f)
                                .background(color = lineColor.copy(alpha = 0.45f))
                        )
                        Box(
                            modifier = Modifier
                                .size(11.dp)
                                .background(color = OdysseyColors.Surface, shape = CircleShape)
                                .border(width = 2.5.dp, color = lineColor, shape = CircleShape)
                        )
                    }

                    Spacer(modifier = Modifier.width(OdysseySpacing.Sm))

                    // Right details column
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = boardLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = OdysseyColors.TextTertiary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = step.startName,
                            style = MaterialTheme.typography.titleMedium,
                            color = OdysseyColors.TextPrimary
                        )

                        if (realtimeStatus != null && realtimeStatus !is RealtimeStatus.NotRequested) {
                            Spacer(modifier = Modifier.height(OdysseySpacing.Xs))
                            RealtimeArrivalCard(status = realtimeStatus)
                        }

                        Spacer(modifier = Modifier.height(OdysseySpacing.Sm))

                        Surface(
                            shape = RoundedCornerShape(OdysseyRadius.Pill),
                            color = lineColor.copy(alpha = 0.1f)
                        ) {
                            Text(
                                text = "↓ $countLabel",
                                style = MaterialTheme.typography.labelMedium,
                                color = lineColor,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp),
                                maxLines = 1,
                                softWrap = false
                            )
                        }

                        Spacer(modifier = Modifier.height(OdysseySpacing.Sm))

                        Text(
                            text = alightLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = OdysseyColors.TextTertiary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = step.endName,
                            style = MaterialTheme.typography.titleMedium,
                            color = OdysseyColors.BrandPrimary
                        )
                    }
                }
            }

            StepType.UNKNOWN -> {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    StepNumberBadge(stepNumber = stepNumber)
                    Spacer(modifier = Modifier.width(OdysseySpacing.Sm))
                    Text(
                        text = "이동 정보 확인 필요",
                        style = MaterialTheme.typography.titleMedium,
                        color = OdysseyColors.TextPrimary
                    )
                }
            }
        }
    }
}

@Composable
fun RealtimeArrivalCard(status: RealtimeStatus) {
    when (status) {
        is RealtimeStatus.NotRequested -> Unit

        is RealtimeStatus.Loading -> {
            Surface(
                shape = RoundedCornerShape(OdysseyRadius.Sm),
                color = OdysseyColors.SurfaceSubtle,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = OdysseySpacing.Sm, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(14.dp),
                        strokeWidth = 2.dp,
                        color = OdysseyColors.TextSecondary
                    )
                    Spacer(modifier = Modifier.width(OdysseySpacing.Xs))
                    Text(
                        text = "실시간 도착 정보 확인 중...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = OdysseyColors.TextSecondary
                    )
                }
            }
        }

        is RealtimeStatus.Available -> {
            Surface(
                shape = RoundedCornerShape(OdysseyRadius.Sm),
                color = OdysseyColors.HomeGreenContainer,
                border = BorderStroke(1.dp, OdysseyColors.HomeGreenBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = OdysseySpacing.Sm, vertical = 10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .background(color = OdysseyColors.HomeGreen, shape = CircleShape)
                        )
                        Text(
                            text = "실시간 도착",
                            style = MaterialTheme.typography.labelMedium,
                            color = OdysseyColors.HomeGreen
                        )
                    }

                    Spacer(modifier = Modifier.height(OdysseySpacing.Xxs))

                    when (val arr = status.arrival) {
                        is RealtimeArrival.Bus -> {
                            Text(
                                text = arr.firstMessage,
                                style = MaterialTheme.typography.titleMedium,
                                color = OdysseyColors.HomeGreenText
                            )
                            if (!arr.secondMessage.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = arr.secondMessage,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = OdysseyColors.HomeGreen
                                )
                            }
                        }
                        is RealtimeArrival.Subway -> {
                            val destPart = if (arr.destinationName.isNotBlank()) " · ${arr.destinationName}" else ""
                            Text(
                                text = "${arr.arrivalMessage}$destPart",
                                style = MaterialTheme.typography.titleMedium,
                                color = OdysseyColors.HomeGreenText
                            )
                            if (arr.currentPositionMsg.isNotBlank()) {
                                val cleanPos = arr.currentPositionMsg.removeSuffix(" 위치").trim()
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "현재 위치: $cleanPos",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = OdysseyColors.HomeGreen
                                )
                            }
                        }
                    }
                }
            }
        }

        is RealtimeStatus.Stale -> {
            Surface(
                shape = RoundedCornerShape(OdysseyRadius.Sm),
                color = OdysseyColors.WarningAmberContainer,
                border = BorderStroke(1.dp, OdysseyColors.WarningAmberBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = OdysseySpacing.Sm, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs)
                ) {
                    Icon(
                        imageVector = OdysseyIcons.Warning,
                        contentDescription = null,
                        tint = OdysseyColors.WarningAmber,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = "정보가 오래되었어요. 실시간 갱신을 눌러주세요.",
                        style = MaterialTheme.typography.labelLarge,
                        color = OdysseyColors.WarningAmber
                    )
                }
            }
        }

        is RealtimeStatus.NoData -> {
            RealtimeFallbackBanner(message = sanitizeRealtimeMessage(status.message, "현재 도착 정보가 없어요."))
        }

        is RealtimeStatus.Unsupported -> {
            RealtimeFallbackBanner(message = sanitizeRealtimeMessage(status.message, "이 구간은 실시간 정보가 지원되지 않아요."))
        }

        is RealtimeStatus.AuthenticationRequired -> {
            RealtimeFallbackBanner(message = sanitizeRealtimeMessage(status.message, "실시간 도착 정보 API 키 설정이 필요해요."))
        }

        is RealtimeStatus.NetworkError -> {
            RealtimeFallbackBanner(message = sanitizeRealtimeMessage(status.message, "실시간 정보를 가져오지 못했어요."))
        }
    }
}

@Composable
private fun RealtimeFallbackBanner(message: String) {
    Surface(
        shape = RoundedCornerShape(OdysseyRadius.Sm),
        color = OdysseyColors.SurfaceSubtle,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = OdysseySpacing.Sm, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(OdysseySpacing.Xs)
        ) {
            Icon(
                imageVector = OdysseyIcons.Info,
                contentDescription = null,
                tint = OdysseyColors.TextTertiary,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = OdysseyColors.TextSecondary
            )
        }
    }
}

/** Prevents raw technical error text (e.g., CLEARTEXT, hostnames, HTTP codes) from reaching senior UI. */
private fun sanitizeRealtimeMessage(raw: String, fallback: String): String {
    val trimmed = raw.trim()
    if (trimmed.isBlank()) return fallback
    val technicalKeywords = listOf("cleartext", "exception", "http", "socket", "timeout", "swopenapi", "apis.data", "ws.bus", "ssl", "json", "xml")
    return if (technicalKeywords.any { trimmed.contains(it, ignoreCase = true) }) fallback else trimmed
}
