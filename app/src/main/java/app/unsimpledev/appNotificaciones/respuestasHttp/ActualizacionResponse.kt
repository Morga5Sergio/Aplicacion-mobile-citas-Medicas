package app.unsimpledev.appNotificaciones.respuestasHttp

import Usuario
import com.google.gson.annotations.SerializedName

data class ActualizacionResponse (
    @SerializedName("arrUsuario")
    val arrUsuario: List<Usuario>,
    val longitud: Int,
    val transaccion : Boolean,
    val mensaje: String
)

