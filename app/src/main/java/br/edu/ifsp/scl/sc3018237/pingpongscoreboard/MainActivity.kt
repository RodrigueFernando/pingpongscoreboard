package br.edu.ifsp.scl.sc3018237.pingpongscoreboard


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3018237.pingpongscoreboard.ui.theme.PingPongScoreBoardTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import br.edu.ifsp.scl.sc3018237.pingpongscoreboard.viewModel.PlacarViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()
        setContent {
            val view: PlacarViewModel = viewModel()
            PingPongScoreBoard(view)

        }
    }
}


@Composable
fun PingPongScoreBoard(viewM: PlacarViewModel){
   // var pontosA by remember { mutableIntStateOf(0) }
    var pontosB by remember { mutableStateOf(0) }
    //var view = PlacarViewModel()
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Row() {
            Column(
                horizontalAlignment =Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Jogador A",
                    fontSize = 25.sp
                )
                Text(
                    //text = pontosA.toString(),
                     text = viewM.pontosA.toString(),
                    fontSize = 40.sp
                )
                Button(
                     onClick = {
                         viewM.addPontoA()
                     }
                ) {
                    Text(
                        text = "+1"
                    )
                }
            }

            Spacer(
                modifier = Modifier.width(10.dp)
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Jogador B",
                    fontSize = 25.sp
                )
                Text(
                    text = viewM.pontosB.toString(),
                    fontSize = 40.sp
                )
                Button(
                    onClick = {
                        viewM.addPontoB()
                    }
                ) {
                    Text(
                        "+1"
                    )
                }
            }


        }

        Spacer(
            modifier = Modifier.height(30.dp)
        )

        Button(
            onClick = {
                viewM.reiniciarPartida()
                pontosB =0
            }
        ) {
            Text(
                text = "Reinicar Partida"
            )
        }




    }
}

@Preview(showBackground = true)
@Composable
fun PingPongScoreBoardPreview() {
    PingPongScoreBoard(
        viewM = PlacarViewModel()
    )
}