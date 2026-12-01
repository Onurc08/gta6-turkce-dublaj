
package com.gta6.turkcedublaj

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var status: TextView
    private lateinit var projectionManager: MediaProjectionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        projectionManager = getSystemService(
            Context.MEDIA_PROJECTION_SERVICE
        ) as MediaProjectionManager

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(18, 28, 42))
        }

        val title = TextView(this).apply {
            text = "GTA 6 TÜRKÇE DUBLAJ"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "Sistem hazır. PS Remote Play'i açabilirsin."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(10, 30, 10, 30)
        }

        val captureButton = makeButton("EKRAN YAKALAMA İZNİ")
        captureButton.setOnClickListener {
            startActivityForResult(
                projectionManager.createScreenCaptureIntent(), 100
            )
        }

        val overlayButton = makeButton("YEŞİL ÇERÇEVE İZNİ")
        overlayButton.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            } else {
                status.text = "Ekran üzerinde gösterim izni hazır."
            }
        }

        val startButton = makeButton("ÇEVİRİYİ BAŞLAT")
        startButton.setOnClickListener {
            status.text = "Önce ekran yakalama iznini vermelisin."
        }

        val stopButton = makeButton("ÇEVİRİYİ DURDUR")
        stopButton.setOnClickListener {
            status.text = "Çeviri durduruldu."
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(captureButton)
        layout.addView(overlayButton)
        layout.addView(startButton)
        layout.addView(stopButton)

        setContentView(layout)
    }

    private fun makeButton(label: String): Button {
        return Button(this).apply {
            text = label
            textSize = 14f
            isAllCaps = false
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 10, 0, 10)
            }
        }
    }

    @Deprecated("Legacy activity result callback")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK && data != null) {
            status.text = "Ekran yakalama izni verildi!"
        } else if (requestCode == 100) {
            status.text = "Ekran yakalama izni verilmedi."
        }
    }
}
