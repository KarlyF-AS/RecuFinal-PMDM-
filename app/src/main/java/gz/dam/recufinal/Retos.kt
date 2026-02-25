package gz.dam.recufinal

class Retos {
    val secuenciaComputador = mutableListOf<Int>()
    var secuenciaJugador = mutableListOf<Int>()

    fun agregarReto() : Int{
        val titulo = ("Saltos!").length
        secuenciaComputador.add(titulo)
        return titulo
    }

    fun validarReto(botonTocado: Int): Boolean{
        secuenciaJugador.add(botonTocado)
        return secuenciaJugador == secuenciaComputador.subList(0, secuenciaJugador.size)
    }
    fun reiniciarJuego(){
        secuenciaComputador.clear()
        secuenciaJugador.clear()
    }
}
