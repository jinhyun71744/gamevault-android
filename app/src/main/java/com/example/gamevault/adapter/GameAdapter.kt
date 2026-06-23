package com.example.gamevault.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.gamevault.databinding.ItemGameBinding
import com.example.gamevault.model.Game

/**
 * RecyclerView에서 게임 목록을 CardView 형태로 표시하는 Adapter.
 * ViewHolder 패턴과 ViewBinding을 사용한다.
 *
 * @param games 표시할 게임 목록
 * @param onItemClick 게임 카드 클릭 시 호출되는 콜백
 */
class GameAdapter(
    private val games: List<Game>,
    private val onItemClick: (Game) -> Unit
) : RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    /**
     * 게임 목록 아이템의 View를 보유하고 데이터를 바인딩하는 ViewHolder.
     */
    inner class GameViewHolder(
        private val binding: ItemGameBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        /**
         * 게임 데이터를 카드 UI에 연결하고 클릭 리스너를 설정한다.
         */
        fun bind(game: Game) {
            binding.ivGameThumbnail.setImageResource(game.imageResId)
            binding.tvGameTitle.text = game.title
            binding.tvGameDeveloper.text = game.developer
            binding.tvGameGenre.text = game.genre
            binding.tvGamePrice.text = game.price

            binding.root.setOnClickListener {
                onItemClick(game)
            }
        }
    }

    /**
     * 새 ViewHolder를 생성한다.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val binding = ItemGameBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return GameViewHolder(binding)
    }

    /**
     * 지정된 위치의 게임 데이터를 ViewHolder에 바인딩한다.
     */
    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        holder.bind(games[position])
    }

    /**
     * 게임 목록의 전체 아이템 개수를 반환한다.
     */
    override fun getItemCount(): Int = games.size
}
