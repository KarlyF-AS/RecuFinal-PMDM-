package gz.dam.recufinal

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue


enum class EstadoJuego {
    INICIO { override fun mensaje(): String = "¡Pulsa para conocer tu reto!" },
    MOSTRANDO_RETO{ override fun mensaje(): String = "Tu reto es: " },
    ESPERANDO_CLICK {override fun mensaje(): String = "Pulsa para iniciar "},
    RETO_TERMINADO {override fun mensaje(): String = "Reto terminado"};

    abstract fun mensaje(): String
    val texto by derivedStateOf {
        estadoJuego.mensaje()
    }
}