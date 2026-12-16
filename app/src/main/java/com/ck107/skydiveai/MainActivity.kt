package com.ck107.skydiveai

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val promptInput = findViewById<EditText>(R.id.prompt_input)
        findViewById<Button>(R.id.send_button).setOnClickListener {
            if (promptInput.text.isBlank()) {
                promptInput.error = getString(R.string.prompt_required)
            } else {
                Toast.makeText(this, R.string.ai_service_unavailable, Toast.LENGTH_LONG).show()
            }
        }
    }
}
