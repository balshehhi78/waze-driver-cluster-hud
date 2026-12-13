package com.wazeclusterhud

import android.content.Context
import android.content.Intent
import android.hardware.display.DisplayManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var presentation: DriverScreenPresentation? = null
    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 40, 40, 40)
        }

        statusText = TextView(this).apply {
            textSize = 18f
            text = "Waze Cluster HUD Ready"
        }

        val btnNotifications = Button(this).apply {
            text = "Grant Notification Access"
            setOnClickListener {
                startActivity(Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"))
            }
        }

        val btnOverlay = Button(this).apply {
            text = "Grant Overlay Permission"
            setOnClickListener {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            }
        }

        val btnLaunchScreen = Button(this).apply {
            text = "Launch Driver Screen"
            setOnClickListener {
                launchOnSecondaryDisplay()
            }
        }

        layout.addView(statusText)
        layout.addView(btnNotifications)
        layout.addView(btnOverlay)
        layout.addView(btnLaunchScreen)
        setContentView(layout)
    }

    private fun launchOnSecondaryDisplay() {
        val displayManager = getSystemService(Context.DISPLAY_SERVICE) as DisplayManager
        val secondaryDisplay = displayManager.displays.firstOrNull { it.displayId != 0 }

        if (secondaryDisplay == null) {
            statusText.text = "No secondary display detected"
            return
        }

        presentation?.dismiss()
        presentation = DriverScreenPresentation(this, secondaryDisplay).apply {
            show()
        }
        statusText.text = "Showing on display #${secondaryDisplay.displayId}"
    }

    override fun onDestroy() {
        presentation?.dismiss()
        super.onDestroy()
    }
}
