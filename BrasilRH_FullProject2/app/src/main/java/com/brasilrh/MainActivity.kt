package com.brasilrh

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(60,60,60,60)
        }

        val title = TextView(this).apply {
            text = "BrasilRH"
            textSize = 28f
        }
        layout.addView(title)

        val btn = Button(this).apply {
            text = "Entrar"
        }
        layout.addView(btn)

        setContentView(layout)

        btn.setOnClickListener {
            val intent = Intent(this, WebActivity::class.java)
            intent.putExtra("url", "https://reliable-pothos-13ea0f.netlify.app/")
            startActivity(intent)
        }
    }
}
