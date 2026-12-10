package de.aze.waechter

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

/** Zeigt, ob der Wächter an ist, und öffnet die Bedienungshilfen zum Einschalten. */
class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (32 * resources.displayMetrics.density).toInt()
        status = TextView(this).apply { textSize = 22f; setTextColor(Color.WHITE); gravity = Gravity.CENTER }
        val hint = TextView(this).apply {
            textSize = 15f; setTextColor(Color.LTGRAY); gravity = Gravity.CENTER
            text = "Einschalten: Bedienungshilfen → „waipu-Wächter“ → An.\n" +
                "Oder per ADB (bisherigen Wert vorne lassen, damit Projectivy bleibt):\n" +
                "settings put secure enabled_accessibility_services \"<bisher>:de.aze.waechter/.WaechterService\""
        }
        val btn = Button(this).apply {
            text = "Bedienungshilfen öffnen"
            setOnClickListener {
                runCatching {
                    startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                }
            }
        }
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#0E1B2E")); setPadding(pad, pad, pad, pad)
            addView(status); addView(hint); addView(btn)
        })
        btn.requestFocus()
    }

    override fun onResume() {
        super.onResume()
        val list = Settings.Secure.getString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES) ?: ""
        val an = list.split(':').any { it.startsWith("$packageName/") }
        status.text = if (an) "✓ waipu-Wächter ist an" else "waipu-Wächter ist aus"
        status.setTextColor(if (an) Color.parseColor("#3EE6C1") else Color.parseColor("#FFB07A"))
    }
}
