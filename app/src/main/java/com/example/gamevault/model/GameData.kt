package com.example.gamevault.model

import com.example.gamevault.R

/**
 * 앱에서 사용하는 더미 게임 데이터를 제공하는 object.
 * 게임 목록 조회 및 제목 기반 검색 기능을 포함한다.
 */
object GameData {

    /** 화면에 표시할 6개 게임의 더미 데이터 목록 */
    val gameList: List<Game> = listOf(
        Game(
            imageResId = R.drawable.hollow_knight,
            title = "Hollow Knight",
            developer = "Team Cherry",
            genre = "Metroidvania",
            price = "16,500원",
            releaseDate = "2017-02-24",
            description = "A challenging action-adventure game set in a vast underground kingdom filled with mysterious creatures and ancient secrets."
        ),
        Game(
            imageResId = R.drawable.hades,
            title = "Hades",
            developer = "Supergiant Games",
            genre = "Roguelike Action",
            price = "26,000원",
            releaseDate = "2020-09-17",
            description = "Battle out of the Underworld in this fast-paced roguelike dungeon crawler inspired by Greek mythology."
        ),
        Game(
            imageResId = R.drawable.stardew_valley,
            title = "Stardew Valley",
            developer = "ConcernedApe",
            genre = "Farming RPG",
            price = "16,000원",
            releaseDate = "2016-02-26",
            description = "Build your dream farm, raise animals, grow crops, and become part of a vibrant rural community."
        ),
        Game(
            imageResId = R.drawable.celeste,
            title = "Celeste",
            developer = "Extremely OK Games",
            genre = "Platformer",
            price = "21,000원",
            releaseDate = "2018-01-25",
            description = "Help Madeline survive her inner struggles on her journey to the top of Celeste Mountain."
        ),
        Game(
            imageResId = R.drawable.dead_cells,
            title = "Dead Cells",
            developer = "Motion Twin",
            genre = "Roguevania",
            price = "25,000원",
            releaseDate = "2018-08-07",
            description = "A fast-paced action platformer combining roguelike progression and metroidvania exploration."
        ),
        Game(
            imageResId = R.drawable.cuphead,
            title = "Cuphead",
            developer = "Studio MDHR",
            genre = "Run and Gun",
            price = "21,000원",
            releaseDate = "2017-09-29",
            description = "A classic run-and-gun action game inspired by 1930s cartoons with challenging boss battles."
        )
    )

    /**
     * 게임 제목으로 일치하는 Game 객체를 검색한다.
     *
     * @param title 검색할 게임 제목
     * @return 일치하는 게임, 없으면 null
     */
    fun findByTitle(title: String?): Game? {
        return gameList.find { it.title == title }
    }
}
