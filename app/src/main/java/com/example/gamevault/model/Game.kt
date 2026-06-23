package com.example.gamevault.model

/**
 * 게임 정보를 담는 데이터 클래스.
 * 목록 및 상세 화면에서 공통으로 사용한다.
 *
 * @property imageResId 게임 썸네일 drawable 리소스 ID
 * @property title 게임 제목
 * @property developer 개발사
 * @property genre 장르
 * @property price 가격
 * @property releaseDate 출시일
 * @property description 게임 설명
 */
data class Game(
    val imageResId: Int,
    val title: String,
    val developer: String,
    val genre: String,
    val price: String,
    val releaseDate: String,
    val description: String
)
