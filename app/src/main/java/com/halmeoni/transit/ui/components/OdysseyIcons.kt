package com.halmeoni.transit.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Place
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Centralized vector icon registry for Odyssey Design System (ODS v1.0).
 * Replaces platform-inconsistent emojis across all UI chrome.
 */
object OdysseyIcons {
    val Back: ImageVector = Icons.AutoMirrored.Rounded.ArrowBack
    val ChevronRight: ImageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight
    val Home: ImageVector = Icons.Rounded.Home
    val Refresh: ImageVector = Icons.Rounded.Refresh
    val Add: ImageVector = Icons.Rounded.Add
    val Edit: ImageVector = Icons.Rounded.Edit
    val Delete: ImageVector = Icons.Rounded.Delete
    val ArrowUp: ImageVector = Icons.Rounded.KeyboardArrowUp
    val ArrowDown: ImageVector = Icons.Rounded.KeyboardArrowDown
    val Lock: ImageVector = Icons.Rounded.Lock
    val Place: ImageVector = Icons.Rounded.Place
    val Warning: ImageVector = Icons.Rounded.Warning
    val CheckCircle: ImageVector = Icons.Rounded.CheckCircle
    val Info: ImageVector = Icons.Rounded.Info
    val Close: ImageVector = Icons.Rounded.Close
    val Settings: ImageVector = Icons.Rounded.Settings

    /** Custom 24dp Backspace icon (not included in material-icons-core). */
    val Backspace: ImageVector by lazy {
        ImageVector.Builder(
            name = "OdysseyBackspace",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(21f, 6f)
                horizontalLineTo(9f)
                lineTo(3f, 12f)
                lineTo(9f, 18f)
                horizontalLineTo(21f)
                close()
                moveTo(12.5f, 9.5f)
                lineTo(17.5f, 14.5f)
                moveTo(17.5f, 9.5f)
                lineTo(12.5f, 14.5f)
            }
        }.build()
    }

    /** Custom 24dp SwapRoutes icon (horizontal opposite arrows). */
    val SwapRoutes: ImageVector by lazy {
        ImageVector.Builder(
            name = "OdysseySwapRoutes",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Top arrow -> right
                moveTo(4f, 8f)
                horizontalLineTo(19f)
                moveTo(15f, 4.5f)
                lineTo(19f, 8f)
                lineTo(15f, 11.5f)
                // Bottom arrow -> left
                moveTo(20f, 16f)
                horizontalLineTo(5f)
                moveTo(9f, 12.5f)
                lineTo(5f, 16f)
                lineTo(9f, 19.5f)
            }
        }.build()
    }

    /** Custom 24dp Key icon for API key configuration cards. */
    val Key: ImageVector by lazy {
        ImageVector.Builder(
            name = "OdysseyKey",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                // Circle head centered at (8, 12) with r = 4
                moveTo(12f, 12f)
                arcTo(4f, 4f, 0f, isMoreThanHalf = true, isPositiveArc = false, 4f, 12f)
                arcTo(4f, 4f, 0f, isMoreThanHalf = true, isPositiveArc = false, 12f, 12f)
                // Shaft & teeth
                moveTo(12f, 12f)
                horizontalLineTo(21f)
                moveTo(18f, 12f)
                verticalLineTo(15.5f)
                moveTo(21f, 12f)
                verticalLineTo(15f)
            }
        }.build()
    }

    /** Custom 24dp Save icon for settings save button. */
    val Save: ImageVector by lazy {
        ImageVector.Builder(
            name = "OdysseySave",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(19f, 21f)
                horizontalLineTo(5f)
                arcTo(2f, 2f, 0f, false, true, 3f, 19f)
                verticalLineTo(5f)
                arcTo(2f, 2f, 0f, false, true, 5f, 3f)
                horizontalLineTo(16f)
                lineTo(21f, 8f)
                verticalLineTo(19f)
                arcTo(2f, 2f, 0f, false, true, 19f, 21f)
                close()
                moveTo(7f, 21f)
                verticalLineTo(14f)
                horizontalLineTo(17f)
                verticalLineTo(21f)
                moveTo(7f, 3f)
                verticalLineTo(8f)
                horizontalLineTo(15f)
            }
        }.build()
    }

    /** Custom 24dp BarChart icon for API usage stats card. */
    val BarChart: ImageVector by lazy {
        ImageVector.Builder(
            name = "OdysseyBarChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = null,
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(4f, 20f)
                horizontalLineTo(20f)
                moveTo(7f, 20f)
                verticalLineTo(13f)
                moveTo(12f, 20f)
                verticalLineTo(6f)
                moveTo(17f, 20f)
                verticalLineTo(10f)
            }
        }.build()
    }
}
