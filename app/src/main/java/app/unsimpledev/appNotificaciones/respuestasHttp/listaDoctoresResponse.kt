package app.unsimpledev.appNotificaciones.respuestasHttp

import com.google.gson.annotations.SerializedName

data class listaDoctoresResponse (
    @SerializedName("arrListaNombreDoctor")
    val arrListaNombreDoctor: List<String>,
    @SerializedName("arrListaIdDoctor")
    val arrListaIdDoctor: List<Int>,
    val longitud: Int
)