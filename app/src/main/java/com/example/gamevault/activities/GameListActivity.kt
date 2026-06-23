package com.example.gamevault.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gamevault.adapter.GameAdapter
import com.example.gamevault.databinding.ActivityGameListBinding
import com.example.gamevault.model.GameData
import com.example.gamevault.util.DrawerNavigationHelper

/**
 * 게임 목록을 RecyclerView로 표시하는 Activity.
 * 카드 클릭 시 GameDetailActivity로 이동한다.
 */
class GameListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameListBinding

    /**
     * ViewBinding을 초기화하고 툴바, 드로어, 게임 목록을 설정한다.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupDrawer()
        setupRecyclerView()
    }

    /**
     * 상단 툴바를 설정하고, 햄버거 아이콘 클릭 시 Navigation Drawer를 연다.
     */
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener {
            DrawerNavigationHelper.toggleDrawer(binding.drawerLayout)
        }
    }

    /**
     * Navigation Drawer 메뉴 클릭 이벤트를 초기화한다.
     */
    private fun setupDrawer() {
        DrawerNavigationHelper.setupDrawer(
            activity = this,
            drawerLayout = binding.drawerLayout,
            navigationView = binding.navigationView,
            currentScreen = DrawerNavigationHelper.DrawerScreen.GAMES
        )
    }

    /**
     * RecyclerView에 게임 목록 어댑터를 연결하고,
     * 아이템 클릭 시 선택한 게임 제목을 Intent로 전달한다.
     */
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
