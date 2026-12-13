package com.wazeclusterhud

import android.app.Presentation
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.view.Display
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class DriverScreenPresentation(
    outerContext: Context,
    display: Display,
    private val mirrorHorizontal: Boolean = false
) : Presentation(outerContext, display) {

    private lateinit var instructionView: TextView
    private lateinit var detailsView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundColor(Color.BLACK)
            setPadding(48, 48, 48, 48)
            if (mirrorHorizontal) {
                scaleX = -1f
            }
        }

        instructionView = TextView(context).apply {
            textSize = 36f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        detailsView = TextView(context).apply {
            textSize = 22f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
            setPadding(0, 16, 0, 0)
        }

        root.addView(instructionView)
        root.addView(detailsView)
        setContentView(root)

        updateNavigation(
            WazeNotificationListener.latestInstruction,
            WazeNotificationListener.latestDetails
        )
    }

    fun updateNavigation(instruction: String, details: String) {
        instructionView.text = instruction.ifBlank { "Waiting for Waze..." }
        detailsView.text = details
    }
}
