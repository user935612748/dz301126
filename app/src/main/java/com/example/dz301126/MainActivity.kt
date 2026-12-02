package com.example.dz301126

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dz301126.ui.fragment.PlacesFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, PlacesFragment())
                .commit()
        }
    }
}