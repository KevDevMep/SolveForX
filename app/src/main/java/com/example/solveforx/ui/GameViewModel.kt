package com.example.solveforx.ui

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.solveforx.data.allEquations
import com.example.solveforx.data.answers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import androidx.compose.runtime.getValue
import com.example.solveforx.data.MAX_NO_OF_EQUATIONS
import com.example.solveforx.data.SCORE_INCREASE


class GameViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(GameUiState())
    private var usedEquations: MutableSet<String> = mutableSetOf()
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()
    init {
        resetGame()
    }
    private lateinit var currentEquation: String
    private lateinit var currentAnswer: String
    var userGuess by mutableStateOf("")
        private set
    private fun pickRandomEquation(): String {
        val index = (0..49).random()
        currentEquation = allEquations.elementAt(index)
        currentAnswer = answers[index]
        if (usedEquations.contains(currentEquation)) {
            return pickRandomEquation()
        } else {
            usedEquations.add(currentEquation)
            return currentEquation
        }
    }

    fun resetGame() {
        usedEquations.clear()
        _uiState.value = GameUiState(currentEquitation = pickRandomEquation())
    }

    fun updateUserGuess(guessedWord: String) {
        userGuess = guessedWord
    }

    private fun updateGameState(updatedScore: Int) {
        if (usedEquations.size == MAX_NO_OF_EQUATIONS) {
            _uiState.update { currentState -> currentState.copy(
                isGuessedXWrong = false,
                score = updatedScore,
                isGameOver = true
            ) }
        } else {
            _uiState.update { currentState ->
                currentState.copy(
                    isGuessedXWrong = false,
                    currentEquitation = pickRandomEquation(),
                    score = updatedScore,
                    currentEquationCount = currentState.currentEquationCount.inc()
                )
            }
        }

    }

    fun checkUserGuess() {
        if (userGuess == currentAnswer) {
            val updatedScore = uiState.value.score.plus(SCORE_INCREASE)
            updateGameState(updatedScore)
        } else {
            _uiState.update { currentState ->
                currentState.copy(isGuessedXWrong = true)
            }
        }
        updateUserGuess("")
    }

    fun skipEquation() {
        updateGameState(_uiState.value.score)
        updateUserGuess("")
    }
}