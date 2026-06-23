package com.example.gamevault.util

import android.content.Context
import android.content.SharedPreferences

/**
 * SharedPreferences를 통해 최근 본 게임 정보를 저장·조회하는 유틸리티 클래스.
 */
class PreferenceManager(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    /**
     * 최근 본 게임 제목을 SharedPreferences에 저장한다.
     *
     * @param title 저장할 게임 제목
     */
    fun saveLastGameTitle(title: String) {
        sharedPreferences.edit()
            .putString(KEY_LAST_GAME_TITLE, title)
            .apply()
    }

    /**
     * SharedPreferences에서 최근 본 게임 제목을 조회한다.
     *
     * @return 저장된 게임 제목, 없으면 null
     */
    fun getLastGameTitle(): String? {
        return sharedPreferences.getString(KEY_LAST_GAME_TITLE, null)
    }

    companion object {
        /** SharedPreferences 파일 이름 */
        private const val PREF_NAME = "game_vault_prefs"

        /** 최근 본 게임 제목 저장 키 */
        private const val KEY_LAST_GAME_TITLE = "last_game_title"
    }
}
