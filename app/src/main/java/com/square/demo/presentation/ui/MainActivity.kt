package com.nic.demo.presentation.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.nic.demo.presentation.repo.RepoFragment
import com.square.demo.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // ❌ REMOVE manual fragment transaction — Navigation will handle it
    }
}
