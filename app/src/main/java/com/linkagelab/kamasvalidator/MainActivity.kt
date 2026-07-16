package com.linkagelab.kamasvalidator

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val items = listOf(
            "적절한 대체텍스트",
            "명도대비",
            "명확한 지시사항",
            "컨트롤 크기와 간격"
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.adapter = MainAdapter(items) { item ->
            val intent = when (item) {
                "적절한 대체텍스트" -> Intent(this, AltTextActivity::class.java)
                "명도대비" -> Intent(this, ContrastActivity::class.java)
                "명확한 지시사항" -> Intent(this, InstructionsActivity::class.java)
                "컨트롤 크기와 간격" -> Intent(this, ControlSizeActivity::class.java)
                else -> null
            }
            intent?.let { startActivity(it) }
        }
    }
}