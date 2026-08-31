package br.edu.ifsp.scl.sc3018237.pingpongscoreboard.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class PlacarStateFlowViewModel : ViewModel(){
    val pontosA = MutableStateFlow(0)
    val pontosB  = MutableStateFlow(0)

    init {
        Log.d("PLACAR StateFlow", "ViewModel criado")
        Log.d("PLACAR StateFlow", "Pontos A recuperados: $pontosA")
        Log.d("PLACAR StateFlow", "Pontos B recuperados: $pontosB")
    }


    fun addPontoA(){
        pontosA.value++
    }
    fun addPontoB(){
        pontosB.value++
    }

    fun reiniciarPartida(){
        pontosA.value =0;
        pontosB.value= 0;
    }
}