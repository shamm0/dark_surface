package com.example.dark_surface

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContentView(R.layout.main_page) // Load XML layout

        val tv: TextView = findViewById(R.id.textView)
        tv.text = "This is gonna be the home page with all the app floating here"

	}
}
