package br.edu.ifsp.scl.sc3018237.pingpongscoreboard.viewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class PlacarStateFlowViewModel : ViewModel(){
    val pontosA = MutableStateFlow(0)
    val pontosB  = MutableStateFlow(0)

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