package net.simplifiedcoding.mlkitsample.respuestasHttp

import java.io.Serializable

class RespuestasUsuario(
    var longitud: Int,
    var arrUsuario: Array<UsuarioDto>) {
    override fun toString(): String {
        return "RespuestasUsuario(longitud=$longitud, arrUsuario=${arrUsuario.contentToString()})"
    }
}

/*class RespuestasUsuario(var longitud: Int, arrUsuario: Array<UsuarioDto>) :
    Serializable {
    var arrUsuario: Array<UsuarioDto>

    init {
        this.arrUsuario = arrUsuario
    }

    fun getArrAfiliados(): Array<UsuarioDto> {
        return arrUsuario
    }

    fun setArrAfiliados(arrAfiliados: Array<UsuarioDto>) {
        this.arrUsuario = arrAfiliados
    }
}*/
