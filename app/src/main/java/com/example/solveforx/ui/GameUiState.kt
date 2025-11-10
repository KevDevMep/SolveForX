package com.example.solveforx.ui

data class GameUiState(
    val currentEquitation: String = "",
    val isGuessedXWrong: Boolean = false,
    val score: Int = 0,
    val currentEquationCount: Int = 1,
    val isGameOver: Boolean = false
)
