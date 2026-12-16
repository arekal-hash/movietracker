package com.example.movietracker

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * При targetSdk 35+ приложение рисуется под системными панелями (edge-to-edge),
 * а android:statusBarColor из темы больше не действует. Поэтому цвет статус-бара
 * задаёт верхняя панель экрана, а здесь мы узнаём высоту системных панелей,
 * чтобы сдвинуть содержимое. Insets не поглощаются — BottomNavigationView
 * сам учтёт нижнюю панель навигации.
 */
fun View.doOnSystemBars(block: (top: Int, bottom: Int) -> Unit) {
    ViewCompat.setOnApplyWindowInsetsListener(this) { _, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        block(bars.top, bars.bottom)
        insets
    }
}
