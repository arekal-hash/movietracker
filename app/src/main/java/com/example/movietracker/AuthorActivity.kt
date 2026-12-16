package com.example.movietracker

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.updateLayoutParams
import androidx.core.view.updatePadding
import com.example.movietracker.databinding.ActivityAuthorBinding

class AuthorActivity : AppCompatActivity() {

    private var _binding: ActivityAuthorBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
        _binding = ActivityAuthorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Не даём статус-бару и панели навигации перекрыть заголовок и кнопку «Назад»
        val topBarPadding = binding.topBar.paddingTop
        val backMargin = (binding.btnBack.layoutParams as ViewGroup.MarginLayoutParams).bottomMargin
        binding.root.doOnSystemBars { top, bottom ->
            binding.topBar.updatePadding(top = topBarPadding + top)
            binding.btnBack.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                bottomMargin = backMargin + bottom
            }
        }

        binding.btnBack.setOnClickListener { finish() }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
