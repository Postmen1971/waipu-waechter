package de.aze.waechter

import android.accessibilityservice.AccessibilityService
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.view.accessibility.AccessibilityEvent

/**
 * waipu-Wächter (waipu.tv 4K Stick, ohne Root):
 * Android schaltet aktivierte Bedienungshilfen bei jedem Start automatisch ein.
 * Kommt die waipu-App nach vorne, wird sofort der Startbildschirm (Projectivy) geöffnet.
 */
class WaechterService : AccessibilityService() {

    private val main = Handler(Looper.getMainLooper())
    private var last = 0L
    private val retry = Any()

    private fun zumStart() {
        val now = SystemClock.elapsedRealtime()
        if (now - last < 800) {
            // waipu hat sich gleich wieder nach vorne gesetzt → kurz danach nochmal
            main.removeCallbacksAndMessages(retry)
            main.postAtTime({ last = 0; zumStart() }, retry, SystemClock.uptimeMillis() + 900)
            return
        }
        last = now
        performGlobalAction(GLOBAL_ACTION_HOME)
    }

    override fun onAccessibilityEvent(e: AccessibilityEvent) {
        if (e.eventType == AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED &&
            e.packageName?.toString() == WAIPU
        ) zumStart()
    }

    override fun onInterrupt() {}

    companion object { const val WAIPU = "de.exaring.waipu" }
}
