package com.example.gamevault.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gamevault.databinding.ActivityGameDetailBinding
import com.example.gamevault.model.GameData
import com.example.gamevault.util.PreferenceManager

class GameDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameDetailBinding
    private lateinit var preferenceManager: PreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceManager = PreferenceManager(this)

        setupToolbar()
        loadGameDetail()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    private fun loadGameDetail() {
        val gameTitle = intent.getStringExtra(EXTRA_GAME_TITLE)
        val game = GameData.findByTitle(gameTitle)

        if (game == null) {
            Toast.makeText(this, "Game not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        preferenceManager.saveLastGameTitle(game.title)

        binding.toolbar.title = game.title
        binding.ivGameImage.setImageResource(game.imageResId)
        binding.tvGameTitle.text = game.title
        binding.tvDeveloper.text = game.developer
        binding.tvGenre.text = game.genre
        binding.tvPrice.text = game.price
        binding.tvReleaseDate.text = game.releaseDate
        binding.tvDescription.text = game.description
    }

    companion object {
        const val EXTRA_GAME_TITLE = "extra_game_title"
    }
}
