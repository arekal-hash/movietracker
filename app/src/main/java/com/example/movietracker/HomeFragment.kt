package com.example.movietracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.movietracker.databinding.FragmentHomeBinding
import com.example.movietracker.databinding.ItemMovieBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Клики по вкладкам меняют цвет, фон вкладки и содержимое списка
        binding.tabMovies.setOnClickListener { selectTab(binding.tabMovies); showList(MovieRepository.movies) }
        binding.tabSeries.setOnClickListener { selectTab(binding.tabSeries); showList(MovieRepository.series) }
        binding.tabAnime.setOnClickListener { selectTab(binding.tabAnime); showList(MovieRepository.anime) }

        selectTab(binding.tabMovies)
        showList(MovieRepository.movies)
    }

    private fun selectTab(selected: TextView) {
        val ctx = requireContext()
        listOf(binding.tabMovies, binding.tabSeries, binding.tabAnime).forEach {
            it.setTextColor(ContextCompat.getColor(ctx, R.color.tab_inactive))
            it.setBackgroundResource(0)
        }
        selected.setTextColor(ContextCompat.getColor(ctx, R.color.text_primary))
        selected.setBackgroundResource(R.drawable.bg_card)
    }

    private fun showList(list: List<Movie>) {
        binding.llMovies.removeAllViews()
        list.forEach { m ->
            val item = ItemMovieBinding.inflate(layoutInflater, binding.llMovies, false)
            item.tvTitle.text = m.title
            item.tvGenre.text = m.genre
            item.tvYear.text = m.year
            item.tvRating.text = getString(R.string.avg_rating, m.avgRating)
            item.ivCover.setImageResource(m.coverRes)
            binding.llMovies.addView(item.root)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
