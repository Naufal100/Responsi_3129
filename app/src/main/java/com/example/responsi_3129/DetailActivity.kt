package com.example.responsi_3129

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val title = intent.getStringExtra("title")
        val content = intent.getStringExtra("content")
        val priority = intent.getStringExtra("priority")

        val textViewTitle: TextView = findViewById(R.id.text_view_detail_title)
        val textViewContent: TextView = findViewById(R.id.text_view_detail_content)
        val textViewPriority: TextView = findViewById(R.id.text_view_detail_priority)

        textViewTitle.text = title
        textViewContent.text = content
        textViewPriority.text = priority
    }
}