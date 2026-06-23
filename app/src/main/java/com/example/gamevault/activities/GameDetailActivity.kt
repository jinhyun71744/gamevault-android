package com.example.gamevault.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.gamevault.databinding.ActivityGameDetailBinding
import com.example.gamevault.model.GameData
import com.example.gamevault.util.PreferenceManager

/**
 * Intent로 전달받은 게임의 상세 정보를 표시하는 Activity.
 * 진입 시 해당 게임 제목을 SharedPreferences에 저장한다.
 */
class GameDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameDetailBinding
    private lateinit var preferenceManager: PreferenceManager

    /**
     * ViewBinding을 초기화하고 툴바 및 게임 상세 정보를 설정한다.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceManager = PreferenceManager(this)

        setupToolbar()
        loadGameDetail()
    }

    /**
     * 상단 툴바를 설정하고, 뒤로가기 아이콘 클릭 시 이전 화면으로 돌아간다.
     */
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }

    /**
     * Intent에서 게임 제목을 받아 해당 게임 정보를 화면에 바인딩한다.
     * 게임을 찾지 못하면 안내 메시지를 표시하고 Activity를 종료한다.
     */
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
        /** Intent Extra 키: 게임 제목 */
        const val EXTRA_GAME_TITLE = "extra_game_title"
    }
}
