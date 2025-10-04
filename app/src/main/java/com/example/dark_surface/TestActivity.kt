package com.example.dark_surface

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class TestActivity : Activity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		val tv = TextView(this)
		tv.text = "This is TestActivity (drawer icon)"
		setContentView(tv)
	}
}
