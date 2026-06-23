package com.example.gamevault.util

import android.content.Context
import android.content.SharedPreferences

class PreferenceManager(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveLastGameTitle(title: String) {
        sharedPreferences.edit()
            .putString(KEY_LAST_GAME_TITLE, title)
            .apply()
    }

    fun getLastGameTitle(): String? {
        return sharedPreferences.getString(KEY_LAST_GAME_TITLE, null)
    }

    companion object {
        private const val PREF_NAME = "game_vault_prefs"
        private const val KEY_LAST_GAME_TITLE = "last_game_title"
    }
}
