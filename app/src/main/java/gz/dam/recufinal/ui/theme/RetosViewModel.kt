package gz.dam.recufinal.ui.theme;

import static androidx.compose.runtime.SnapshotStateKt.mutableStateOf;

import gz.dam.recufinal.data.DAO.PuntosDAO;

public class RetosViewModel(private val puntosDAO:PuntosDAO) : ViewModel() {
//    val juego = Retos()
//    var ronda by mutableStateOf(0)

    var estadoReto by mutableStateOf(EstadoJuego.INICIO)
    var puntos by mutableStateOf(0)
}
