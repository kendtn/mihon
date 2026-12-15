package eu.kanade.tachiyomi.ui.reader

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration

/**
 * Whether the reader scrolls or turns pages on its own. A touch holds it while the finger is down and for a moment
 * after, so a drag or a pinch doesn't fight it.
 */
@Stable
class AutoScrollState {

    var isRunning by mutableStateOf(false)
        private set

    /** Paused from the on-screen controls, until played again. */
    var isPaused by mutableStateOf(false)
        private set

    var isHeldByTouch by mutableStateOf(false)
        private set

    private var resumeJob: Job? = null

    val isMoving: Boolean
        get() = isRunning && !isPaused && !isHeldByTouch

    fun start() {
        resumeJob?.cancel()
        isPaused = false
        isHeldByTouch = false
        isRunning = true
    }

    fun stop() {
        resumeJob?.cancel()
        isPaused = false
        isHeldByTouch = false
        isRunning = false
    }

    fun pause() {
        isPaused = true
    }

    fun togglePause() {
        isPaused = !isPaused
    }

    fun onTouchDown() {
        resumeJob?.cancel()
        isHeldByTouch = true
    }

    /** Carries on [resumeDelay] after the last finger lifts, on [scope]. */
    fun onTouchUp(resumeDelay: Duration, scope: CoroutineScope) {
        resumeJob = scope.launch {
            delay(resumeDelay)
            isHeldByTouch = false
        }
    }
}
