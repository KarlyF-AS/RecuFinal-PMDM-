package gz.dam.recufinal

class Retos {
    val secuenciaComputador = mutableListOf<Int>()
    var secuenciaJugador = mutableListOf<Int>()

    fun validarReto() : Boolean{
        return secuenciaJugador == secuenciaComputador.subList(0, secuenciaJugador.size)
    }
    fun reiniciarJuego(){
        secuenciaComputador.clear()
        secuenciaJugador.clear()
    }
}
