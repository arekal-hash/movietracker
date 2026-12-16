package com.example.movietracker

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.annotation.ColorRes
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.example.movietracker.databinding.FragmentRatingBinding
import com.example.movietracker.databinding.ItemRatingBinding

class RatingFragment : Fragment() {

    private var _binding: FragmentRatingBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, s: Bundle?): View {
        _binding = FragmentRatingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        MovieRepository.movies.forEach { m -> binding.llRating.addView(buildRow(m)) }

        // Кнопка «+» — добавление (заглушка, но с реакцией UI)
        binding.btnAdd.setOnClickListener {
            Toast.makeText(requireContext(), R.string.add_clicked, Toast.LENGTH_SHORT).show()
        }
    }

    private fun buildRow(m: Movie): View {
        val row = ItemRatingBinding.inflate(layoutInflater, binding.llRating, false)
        row.tvTitle.text = m.title
        row.tvGenre.text = m.genre
        row.tvYear.text = m.year
        row.ivCover.setImageResource(m.coverRes)

        row.btnRate.setOnClickListener {
            val v = row.etRating.text.toString().toIntOrNull()
            if (v != null && v in 1..10) {
                showResult(row, getString(R.string.rating_saved, v), R.color.success)
                row.btnRate.setText(R.string.change_rating)   // смена текста кнопки
            } else {
                showResult(row, getString(R.string.wrong_rating), R.color.error)
            }
        }
        return row.root
    }

    /** Меняет текст, цвет и видимость строки с результатом. */
    private fun showResult(row: ItemRatingBinding, text: String, @ColorRes color: Int) {
        row.tvResult.text = text
        row.tvResult.setTextColor(ContextCompat.getColor(requireContext(), color))
        row.tvResult.isVisible = true
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
