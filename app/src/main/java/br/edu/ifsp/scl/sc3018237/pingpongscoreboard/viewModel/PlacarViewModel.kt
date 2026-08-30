package br.edu.ifsp.scl.sc3018237.pingpongscoreboard.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class PlacarViewModel : ViewModel() {

    var pontosA by mutableStateOf(0)
    private  set
    var pontosB  by mutableStateOf(0)

    fun addPontoA(){
        pontosA++
    }
    fun addPontoB(){
        pontosB++
    }

    fun reiniciarPartida(){
        pontosA = 0
        pontosB  = 0
    }

}