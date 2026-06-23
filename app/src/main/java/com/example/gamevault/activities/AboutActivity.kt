package com.example.gamevault.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.gamevault.databinding.ActivityAboutBinding
import com.example.gamevault.util.DrawerNavigationHelper

/**
 * 앱 이름, 버전, 제작자, 프로젝트 설명을 표시하는 About 화면 Activity.
 */
class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    /**
     * ViewBinding을 초기화하고 툴바와 Navigation Drawer를 설정한다.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupDrawer()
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
            currentScreen = DrawerNavigationHelper.DrawerScreen.ABOUT
        )
    }
}
