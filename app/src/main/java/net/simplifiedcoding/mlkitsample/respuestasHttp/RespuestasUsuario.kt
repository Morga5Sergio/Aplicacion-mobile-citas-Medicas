package net.simplifiedcoding.mlkitsample.respuestasHttp

import java.io.Serializable

class RespuestasUsuario(
    var longitud: Int,
    var arrUsuario: Array<UsuarioDto>) {
    override fun toString(): String {
        return "RespuestasUsuario(longitud=$longitud, arrUsuario=${arrUsuario.contentToString()})"
    }
}
