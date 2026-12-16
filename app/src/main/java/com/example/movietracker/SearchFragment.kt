package com.example.movietracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.ColorRes
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.example.movietracker.databinding.FragmentSearchBinding
import com.example.movietracker.databinding.ItemMovieBinding

class SearchFragment : Fragment() {
    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, s: Bundle?): View {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSearch.setOnClickListener {
            val query = binding.etSearch.text.toString().trim()
            binding.llResults.removeAllViews()

            if (query.isEmpty()) {
                showStatus(getString(R.string.search_empty_query), R.color.error)
                return@setOnClickListener
            }

            val found = MovieRepository.all.filter { it.title.contains(query, ignoreCase = true) }
            if (found.isEmpty()) {
                showStatus(getString(R.string.search_not_found), R.color.error)
            } else {
                showStatus(getString(R.string.search_found, found.size), R.color.success)
                found.forEach { m ->
                    val item = ItemMovieBinding.inflate(layoutInflater, binding.llResults, false)
                    item.tvTitle.text = m.title
                    item.tvGenre.text = m.genre
                    item.tvYear.text = m.year
                    item.tvRating.text = getString(R.string.avg_rating, m.avgRating)
                    item.ivCover.setImageResource(m.coverRes)
                    binding.llResults.addView(item.root)
                }
            }
        }
    }

    /** Меняет текст, цвет и видимость строки статуса. */
    private fun showStatus(text: String, @ColorRes color: Int) {
        binding.tvSearchStatus.text = text
        binding.tvSearchStatus.setTextColor(ContextCompat.getColor(requireContext(), color))
        binding.tvSearchStatus.isVisible = true
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
