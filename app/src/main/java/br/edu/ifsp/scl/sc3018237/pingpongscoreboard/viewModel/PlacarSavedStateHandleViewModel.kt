package br.edu.ifsp.scl.sc3018237.pingpongscoreboard.viewModel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class PlacarSavedStateHandleViewModel(
    val saveStateHandle: SavedStateHandle): ViewModel() {

    var pontosA by mutableStateOf(
        saveStateHandle["pontosA"]?:0
    )


    var pontosB by mutableStateOf(
        saveStateHandle["pontosB"] ?: 0
    )

    init {
        Log.d("PLACAR", "ViewModel criado")
        Log.d("PLACAR", "Pontos A recuperados: $pontosA")
        Log.d("PLACAR", "Pontos B recuperados: $pontosB")
    }

    fun addPontosA(){
        pontosA++
        saveStateHandle["pontosA"] = pontosA
        Log.d("PLACAR", "Salvando pontosA: $pontosA")
    }

    fun addPontosB(){
        pontosB++
        saveStateHandle["pontosB"] = pontosB
        Log.d("PLACAR", "Salvando pontosA: $pontosA")
    }

    fun reinicarPartida(){
        pontosA = 0
        pontosB = 0

        saveStateHandle["pontosA"] = 0
        saveStateHandle["pontosB"] = 0
    }

    override fun onCleared() {
        super.onCleared()
        Log.d("PLACAR", "ViewModel destruído")
    }



}