package com.fastspring.example.androidwithwebview.fs

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.fastspring.example.androidwithwebview.MainActivity
import com.fastspring.example.androidwithwebview.R

class CheckoutCallbackActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_checkout_callback)
        val tv = findViewById<TextView>(R.id.paramsText)
        val uri: Uri? = intent?.data
        val display = buildString {
            if (uri != null) {
                appendLine("Scheme: ${uri.scheme}")
                appendLine("Host: ${uri.host}")
                appendLine("Path: ${uri.path}")
                appendLine("Last segment: ${uri.lastPathSegment}")

                // Query params (note: keys can repeat)
                appendLine("Query params:")
                val names = uri.queryParameterNames
                if (names.isEmpty()) appendLine("  (none)")
                for (name in names) {
                    val values = uri.getQueryParameters(name) // returns List<String>
                    appendLine("  $name = ${values.joinToString()}")
                }
            }else{
                appendLine("No URI data")
            }
        }
        tv.text = display
        Log.d("DeepLink", display)

        findViewById<TextView>(R.id.to_main).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}