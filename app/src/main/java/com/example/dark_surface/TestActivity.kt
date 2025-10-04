package com.example.dark_surface

import androidx.appcompat.app.AppCompatActivity
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.ImageView
import android.widget.TextView
import android.view.LayoutInflater
import android.view.ViewGroup
import android.graphics.Color

class TestActivity : AppCompatActivity() {

	fun getInstalledApps(): List<AppInfo> {
		val pm = packageManager
		val apps = mutableListOf<AppInfo>()

		val packages = pm.getInstalledApplications(PackageManager.GET_META_DATA)
		for (app in packages) {
			// Filter out system apps
			if (pm.getLaunchIntentForPackage(app.packageName) != null) {
				val appName = pm.getApplicationLabel(app).toString()
				val icon = pm.getApplicationIcon(app)
				apps.add(AppInfo(appName, app.packageName, icon))
			}
		}
		return apps
	}

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)

		// Hide the title bar
		supportActionBar?.hide()
		// Make status bar transparent and draw behind it
		window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or 
			View.SYSTEM_UI_FLAG_LAYOUT_STABLE or 
			View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        window.statusBarColor = Color.TRANSPARENT
		window.navigationBarColor = Color.TRANSPARENT

		// Load the main_page.xml layout
		setContentView(R.layout.main_page)
		
		// Setting the dummy text for now
        val tv: TextView = findViewById(R.id.textView)
        tv.text = "This is gonna be the home page with all the app floating here"
	}
}
