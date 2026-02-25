package gz.dam.recufinal

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.iniciosimondice.Colores
import gz.dam.recufinal.data.RoomBD
import gz.dam.recufinal.ui.theme.RecuFinalTheme
import gz.dam.recufinal.ui.theme.RetosViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dataBase = RoomBD.RoomDB.getDatabase(this)
        enableEdgeToEdge()
        setContent {
            val viewModel: RetosViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return RetosViewModel(dataBase.puntosDAO()) as T
                    }
                }
            )
            Botones(viewModel)
        }
    }
    val colores = Colores.entries
    @Composable
    fun Botones(viewModel: RetosViewModel) {
        val estadoJuego = viewModel.estadoJuego
        val punto = viewModel.puntos
        val reto = viewModel.retos
        val descripcion = viewModel.desReto

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ){
            Text(text = "Reto: $reto", modifier = Modifier.padding(16.dp), fontSize = 35.sp)
            Text(text = "Descripción: $descripcion")

            Text(text = "Puntos: $punto")
            Row{
                Box(
                    modifier = Modifier
                        .padding(50.dp)
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(colores)
                        .clickable(enabled = estadoJuego == EstadoJuego.ESPERANDO_CLICK) {
                            viewModel.validarRetoVM(1)
                        }
                )
            }
        }
        Button(
            onClick = { viewModel.generarReto() },
            enabled = estadoJuego == EstadoJuego.INICIO || estadoJuego == EstadoJuego.RETO_TERMINADO
        ) {
            Text(text = "¡Iniciar Reto!")
        }
    }
}
