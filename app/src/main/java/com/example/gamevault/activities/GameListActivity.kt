package com.example.gamevault.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gamevault.adapter.GameAdapter
import com.example.gamevault.databinding.ActivityGameListBinding
import com.example.gamevault.model.GameData
import com.example.gamevault.util.DrawerNavigationHelper

class GameListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupDrawer()
        setupRecyclerView()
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
            currentScreen = DrawerNavigationHelper.DrawerScreen.GAMES
        )
    }

    private fun setupRecyclerView() {
        binding.rvGameList.layoutManager = LinearLayoutManager(this)
        binding.rvGameList.adapter = GameAdapter(GameData.gameList) { game ->
            val intent = Intent(this, GameDetailActivity::class.java).apply {
                putExtra(GameDetailActivity.EXTRA_GAME_TITLE, game.title)
            }
            startActivity(intent)
        }
    }
}
