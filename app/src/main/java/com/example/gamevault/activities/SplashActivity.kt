package com.example.gamevault.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.gamevault.databinding.ActivitySplashBinding

/**
 * 앱 시작 시 로고와 앱 이름을 표시하는 스플래시 화면 Activity.
 * 일정 시간 대기 후 MainActivity로 이동한다.
 */
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    /**
     * 스플래시 레이아웃을 설정하고, 지정된 시간 후 메인 화면으로 전환한다.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, SPLASH_DELAY_MS)
    }

    companion object {
        /** 스플래시 화면 표시 시간 (밀리초) */
        private const val SPLASH_DELAY_MS = 2500L
    }
}
