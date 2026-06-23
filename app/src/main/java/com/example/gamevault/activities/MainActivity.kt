package com.example.gamevault.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.gamevault.R
import com.example.gamevault.databinding.ActivityMainBinding
import com.example.gamevault.util.DrawerNavigationHelper
import com.example.gamevault.util.PreferenceManager

/**
 * 앱 홈 화면 Activity.
 * 환영 메시지, 최근 본 게임 표시, Navigation Drawer를 제공한다.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var preferenceManager: PreferenceManager

    /**
     * ViewBinding을 초기화하고 툴바, 드로어, 최근 본 게임 정보를 설정한다.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferenceManager = PreferenceManager(this)

        setupToolbar()
        setupDrawer()
        loadLastViewedGame()
    }

    /**
     * 화면 복귀 시 SharedPreferences에서 최근 본 게임 정보를 다시 불러온다.
     */
    override fun onResume() {
        super.onResume()
        loadLastViewedGame()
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
            currentScreen = DrawerNavigationHelper.DrawerScreen.HOME
        )
    }

    /**
     * SharedPreferences에 저장된 최근 본 게임 제목을 화면에 표시한다.
     * 저장된 값이 없으면 기본 안내 문구를 표시한다.
     */
    private fun loadLastViewedGame() {
        val lastGameTitle = preferenceManager.getLastGameTitle()
        binding.tvLastViewedGame.text = lastGameTitle ?: getString(R.string.no_recently_viewed_game)
    }
}
