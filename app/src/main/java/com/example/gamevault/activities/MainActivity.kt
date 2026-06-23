package com.example.gamevault.activities

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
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
        setupClickListeners()
        loadLastViewedGame()
    }

    /**
     * Toolbar Option Menu를 생성한다.
     */
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    /**
     * Toolbar Option Menu 항목 클릭 이벤트를 처리한다.
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {

            R.id.menu_app_info -> {

                val dialog = AlertDialog.Builder(this)
                    .setTitle(R.string.menu_app_info)
                    .setMessage(R.string.app_info_message)
                    .setPositiveButton(android.R.string.ok, null)
                    .create()

                dialog.show()

                dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setTextColor(getColor(R.color.steam_secondary))

                true
            }

            R.id.menu_version_info -> {
                Toast.makeText(
                    this,
                    R.string.version_toast,
                    Toast.LENGTH_SHORT
                ).show()

                true
            }

            else -> super.onOptionsItemSelected(item)
        }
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

    /**
     * 메인 화면 클릭 이벤트를 초기화한다.
     * 게임 둘러보기 문구를 클릭하면 게임 목록 화면으로 이동한다.
     */
    private fun setupClickListeners() {
        binding.tvWelcomeSubtitle.setOnClickListener {
            startActivity(
                Intent(this, GameListActivity::class.java)
            )
        }
    }
}
