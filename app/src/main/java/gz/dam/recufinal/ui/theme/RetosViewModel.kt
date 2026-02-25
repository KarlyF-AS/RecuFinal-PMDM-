package gz.dam.recufinal.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import gz.dam.recufinal.EstadoJuego
import gz.dam.recufinal.Retos
import gz.dam.recufinal.data.DAO.PuntosDAO

class RetosViewModel (private val puntosDao: PuntosDAO) : ViewModel(){
    val juego = Retos()
    var partida by mutableStateOf(0)
    var puntos by mutableStateOf(0)
    var retos by mutableStateOf(0)
    var estadoJuego by mutableStateOf(EstadoJuego.INICIO)

}