# Explicación

## 1. Singleton:
- En la clase RoomDB he usado `companion object` con una variable ` @Volatile` llamada INSTANCE. Esto garantiza que si la bd ya esta creada, se reutiliza.
---
## 2. Persistencia:
- Uso Room para gestionar SQLite. La entidad `PuntoEntity` define los campos (id, descripcion y puntos) y el DAO tiene las funciones suspend para insertar y leer datos sin bloquear la pantalla
---
## 3. Estado UI:
- Utilizo mutableStateOf, cuando cambio el valor de puntos o estadoJuego en el VM. Composable detecta el cambio y "cambia la pantalla automaticamente"
---

## 4. Enum:
- En `EstadoJuego` uso un `enum class` para definir los momentos del juego: ´INICIO´, ´MOSTRANDO_RETO´, ´ESPERANDO_CLICK´, ´RETO_TERMINADO´. En el ´ViewModel´, la variable ´estadoJuego´ permite click segun el estadoa actual.
---
## 5. MVVM:
- Model: Restos
- VM: RestoViewModel
- View: MainActivity
---
## 6. Corrutinas y funciones:
- Uso viewModelScope.launch para poder usar delay() por el timepo de espera y utilizo la funcion mensaje() para que se muestre el exto al momento de cliclar el boton
