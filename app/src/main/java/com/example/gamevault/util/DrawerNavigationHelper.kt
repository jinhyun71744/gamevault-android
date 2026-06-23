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

object DrawerNavigationHelper {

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

    fun toggleDrawer(drawerLayout: DrawerLayout) {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            drawerLayout.openDrawer(GravityCompat.START)
        }
    }

    private fun navigateTo(activity: Activity, target: Class<*>) {
        val intent = Intent(activity, target)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        activity.startActivity(intent)
    }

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

    enum class DrawerScreen {
        HOME,
        GAMES,
        ABOUT
    }
}
