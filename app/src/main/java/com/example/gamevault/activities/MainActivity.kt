package com.example.gamevault.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.gamevault.R
import com.example.gamevault.databinding.ActivityMainBinding
import com.example.gamevault.util.DrawerNavigationHelper
import com.example.gamevault.util.PreferenceManager

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var preferenceManager: PreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceManager = PreferenceManager(this)

        setupToolbar()
        setupDrawer()
        loadLastViewedGame()
    }

    override fun onResume() {
        super.onResume()
        loadLastViewedGame()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener {
            DrawerNavigationHelper.toggleDrawer(binding.drawerLayout)
        }
    }

    private fun setupDrawer() {
        DrawerNavigationHelper.setupDrawer(
            activity = this,
            drawerLayout = binding.drawerLayout,
            navigationView = binding.navigationView,
            currentScreen = DrawerNavigationHelper.DrawerScreen.HOME
        )
    }

    private fun loadLastViewedGame() {
        val lastGameTitle = preferenceManager.getLastGameTitle()
        binding.tvLastViewedGame.text = lastGameTitle ?: getString(R.string.no_recently_viewed_game)
    }
}
