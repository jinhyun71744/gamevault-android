package com.example.gamevault.util

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.example.gamevault.R
import com.example.gamevault.activities.AboutActivity
import com.example.gamevault.activities.GameListActivity
import com.example.gamevault.activities.MainActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.navigation.NavigationView

/**
 * Navigation Drawer의 공통 동작을 처리하는 Helper object.
 * 화면 이동, 드로어 열기/닫기, 앱 종료 확인 다이얼로그를 담당한다.
 */
object DrawerNavigationHelper {

    /**
     * Navigation Drawer 메뉴 선택 이벤트를 설정한다.
     * 현재 화면과 동일한 메뉴 선택 시 중복 이동을 방지한다.
     *
     * @param activity 현재 Activity
     * @param drawerLayout DrawerLayout 인스턴스
     * @param navigationView NavigationView 인스턴스
     * @param currentScreen 현재 표시 중인 화면
     */
    fun setupDrawer(
        activity: AppCompatActivity,
        drawerLayout: DrawerLayout,
        navigationView: NavigationView,
        currentScreen: DrawerScreen
    ) {
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    drawerLayout.closeDrawer(GravityCompat.START)
                    if (currentScreen != DrawerScreen.HOME) {
                        navigateTo(activity, MainActivity::class.java)
                    }
                    true
                }

                R.id.nav_games -> {
                    drawerLayout.closeDrawer(GravityCompat.START)
                    if (currentScreen != DrawerScreen.GAMES) {
                        navigateTo(activity, GameListActivity::class.java)
                    }
                    true
                }

                R.id.nav_about -> {
                    drawerLayout.closeDrawer(GravityCompat.START)
                    if (currentScreen != DrawerScreen.ABOUT) {
                        navigateTo(activity, AboutActivity::class.java)
                    }
                    true
                }

                R.id.nav_exit -> {
                    drawerLayout.closeDrawer(GravityCompat.START)
                    showExitDialog(activity)
                    true
                }

                else -> false
            }
        }
    }

    /**
     * Navigation Drawer의 열림/닫힘 상태를 토글한다.
     *
     * @param drawerLayout DrawerLayout 인스턴스
     */
    fun toggleDrawer(drawerLayout: DrawerLayout) {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            drawerLayout.openDrawer(GravityCompat.START)
        }
    }

    /**
     * 지정된 Activity로 이동한다.
     * CLEAR_TOP과 SINGLE_TOP 플래그로 중복 스택 생성을 방지한다.
     */
    private fun navigateTo(activity: Activity, target: Class<*>) {
        val intent = Intent(activity, target)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        activity.startActivity(intent)
    }

    /**
     * 앱 종료 확인 AlertDialog를 표시한다.
     * YES 선택 시 앱 전체를 종료한다.
     */
    private fun showExitDialog(activity: Activity) {
        val dialog = MaterialAlertDialogBuilder(activity)
            .setTitle(R.string.exit_dialog_title)
            .setMessage(R.string.exit_dialog_message)
            .setPositiveButton(R.string.yes) { d, _ ->
                d.dismiss()
                activity.finishAffinity()
            }
            .setNegativeButton(R.string.no) { d, _ ->
                d.dismiss()
            }
            .show()

        dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE)
            .setTextColor(activity.getColor(R.color.steam_secondary))

        dialog.getButton(android.app.AlertDialog.BUTTON_NEGATIVE)
            .setTextColor(activity.getColor(R.color.steam_secondary))
    }

    /**
     * Navigation Drawer에서 관리하는 화면 종류를 나타내는 enum.
     */
    enum class DrawerScreen {
        HOME,
        GAMES,
        ABOUT
    }
}
