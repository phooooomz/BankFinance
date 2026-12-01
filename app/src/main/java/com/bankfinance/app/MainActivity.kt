package com.bankfinance.app

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 60, 40, 40)
        }

        val title = TextView(this).apply {
            text = "Bank Finance"
            textSize = 28f
        }

        val status = TextView(this).apply {
            text = "สถานะ: ยังไม่ได้เชื่อมต่อการแจ้งเตือน"
            textSize = 16f
            setPadding(0, 30, 0, 30)
        }

        val button = Button(this).apply {
            text = "เปิดสิทธิ์การแจ้งเตือน"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
