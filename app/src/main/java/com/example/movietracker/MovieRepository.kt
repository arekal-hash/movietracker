package com.example.movietracker

/** Жёстко заданные данные, общие для экранов «Главная», «Поиск» и «Оценка». */
object MovieRepository {

    val movies = listOf(
        Movie("Интерстеллар", "Фантастика", "2014", R.drawable.poster_1, "9.2"),
        Movie("Начало", "Триллер", "2010", R.drawable.poster_2, "8.8"),
        Movie("Унесённые призраками", "Аниме", "2001", R.drawable.poster_3, "9.4")
    )

    val series = listOf(
        Movie("Во все тяжкие", "Криминал", "2008", R.drawable.poster_1, "9.5"),
        Movie("Очень странные дела", "Фантастика", "2016", R.drawable.poster_2, "8.7")
    )

    val anime = listOf(
        Movie("Атака титанов", "Экшен", "2013", R.drawable.poster_3, "9.0")
    )

    val all: List<Movie> get() = movies + series + anime
}
