package eu.kanade.presentation.reader.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import eu.kanade.presentation.theme.TachiyomiPreviewTheme
import kotlinx.coroutines.delay
import mihon.icons.materialsymbols.MaterialSymbols
import mihon.icons.materialsymbols.rounded.Add
import mihon.icons.materialsymbols.rounded.Remove
import mihon.icons.materialsymbols.roundedfilled.Pause
import mihon.icons.materialsymbols.roundedfilled.PlayArrow
import mihon.presentation.core.util.isTabletUi
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.i18n.stringResource
import kotlin.time.Duration.Companion.seconds

/**
 * Buttons to speed up, start and slow down scrolling or turning pages on their own, above the chapter navigator.
 */
@Composable
fun AutoScrollControls(
    onFaster: () -> Unit,
    onStart: () -> Unit,
    onSlower: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Match with the chapter navigator
    val horizontalPadding = if (isTabletUi()) 24.dp else 8.dp
    val backgroundColor = MaterialTheme.colorScheme
        .surfaceColorAtElevation(3.dp)
        .copy(alpha = if (isSystemInDarkTheme()) 0.9f else 0.95f)
    val buttonColor = IconButtonDefaults.filledIconButtonColors(containerColor = backgroundColor)

    Column(modifier = modifier.padding(horizontal = horizontalPadding)) {
        FilledIconButton(onClick = onFaster, colors = buttonColor) {
            Icon(
                imageVector = MaterialSymbols.Rounded.Add,
                contentDescription = stringResource(MR.strings.action_auto_scroll_faster),
            )
        }
        FilledIconButton(onClick = onStart, colors = buttonColor) {
            Icon(
                imageVector = MaterialSymbols.RoundedFilled.PlayArrow,
                contentDescription = stringResource(MR.strings.action_start_auto_scroll),
            )
        }
        FilledIconButton(onClick = onSlower, colors = buttonColor) {
            Icon(
                imageVector = MaterialSymbols.Rounded.Remove,
                contentDescription = stringResource(MR.strings.action_auto_scroll_slower),
            )
        }
    }
}

/**
 * Buttons to pause, slow down and speed up auto scroll while it runs, around its [speed]. Fades out of the way of the
 * pages a few seconds after the speed or the pause last changed, still taking taps.
 */
@Composable
fun AutoScrollBar(
    speed: String,
    isPaused: Boolean,
    onTogglePause: () -> Unit,
    onSlower: () -> Unit,
    onFaster: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var isFaded by remember { mutableStateOf(false) }
    LaunchedEffect(speed, isPaused) {
        isFaded = false
        delay(3.seconds)
        isFaded = true
    }
    val alpha by animateFloatAsState(if (isFaded) 0.35f else 1f, label = "autoScrollBarAlpha")
    val backgroundColor = MaterialTheme.colorScheme
        .surfaceColorAtElevation(3.dp)
        .copy(alpha = if (isSystemInDarkTheme()) 0.9f else 0.95f)

    Row(
        modifier = modifier
            .alpha(alpha)
            .clip(CircleShape)
            .background(backgroundColor),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onTogglePause) {
            if (isPaused) {
                Icon(
                    imageVector = MaterialSymbols.RoundedFilled.PlayArrow,
                    contentDescription = stringResource(MR.strings.action_resume),
                )
            } else {
                Icon(
                    imageVector = MaterialSymbols.RoundedFilled.Pause,
                    contentDescription = stringResource(MR.strings.action_pause),
                )
            }
        }
        IconButton(onClick = onSlower) {
            Icon(
                imageVector = MaterialSymbols.Rounded.Remove,
                contentDescription = stringResource(MR.strings.action_auto_scroll_slower),
            )
        }
        Text(text = speed, style = MaterialTheme.typography.labelLarge)
        IconButton(onClick = onFaster) {
            Icon(
                imageVector = MaterialSymbols.Rounded.Add,
                contentDescription = stringResource(MR.strings.action_auto_scroll_faster),
            )
        }
    }
}

@Preview
@Composable
private fun AutoScrollBarPreview() {
    TachiyomiPreviewTheme {
        AutoScrollBar(speed = "8.5 s", isPaused = false, onTogglePause = {}, onSlower = {}, onFaster = {})
    }
}

@Preview
@Composable
private fun AutoScrollControlsPreview() {
    TachiyomiPreviewTheme {
        AutoScrollControls(onFaster = {}, onStart = {}, onSlower = {})
    }
}
