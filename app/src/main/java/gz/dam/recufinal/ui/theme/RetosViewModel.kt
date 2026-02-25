package gz.dam.recufinal.ui.theme

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recufinal.data.Entity.PuntosEntity
import gz.dam.recufinal.EstadoJuego
import gz.dam.recufinal.Retos
import gz.dam.recufinal.data.DAO.PuntosDAO
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class RetosViewModel (private val puntosDAO: PuntosDAO) : ViewModel(){
    val juego = Retos()
    var partida by mutableStateOf(0)
    var puntos by mutableStateOf(0)
    var retos by mutableStateOf(0)
    var estadoJuego by mutableStateOf(EstadoJuego.INICIO)
    var record by mutableStateOf(0)

    init {
        ViewModelScope.launch{
            retos = puntosDAO.getMaxPoints() ?: 0
//            juego = puntosDAO.getdescripcion()
        }
    }
    val texto by derivedStateOf {
        when(estadoJuego){
            EstadoJuego.INICIO -> "Presiona el botón para iniciar"
            EstadoJuego.MOSTRANDO_RETO -> "Tu reto es: "
            EstadoJuego.ESPERANDO_CLICK -> "Pulsa para iniciar"
            EstadoJuego.RETO_TERMINADO -> "Terminado"
        }
        var estadoJuego by mutableStateOf(EstadoJuego.INICIO)

        fun generarReto(){
            viewModelScope.launch {
                if (estadoJuego == EstadoJuego.RETO_TERMINADO){
                    juego.reiniciarJuego()
                    partida = 0
                    puntos = 0
                }
                estadoJuego = EstadoJuego.MOSTRANDO_RETO
                juego.agregarReto()
                retos++
                juego.secuenciaJugador.clear()
                delay(300)
            }
            estadoJuego = EstadoJuego.ESPERANDO_CLICK
        }
    }
    fun validarRetoVM(botonTocado: Int){
        if (estadoJuego != EstadoJuego.ESPERANDO_CLICK) return
        val  resultado = juego.validarReto(botonTocado)
        if (!resultado){
            estadoJuego = EstadoJuego.RETO_TERMINADO
            siguienteReto()
        } else if (juego.secuenciaJugador.size === juego.secuenciaComputador.size){
            viewModelScope.launch {
                delay(300)
                puntos++
                generarReto()
            }
        }
    }
    private fun actualizarRecord() {
        if (puntos > record) {
            record = puntos
            viewModelScope.launch {
                puntosDAO.insertPuntos(PuntosEntity(id = 1, maxPoints = puntos, descripcion = ""))
            }
        }
    }
}