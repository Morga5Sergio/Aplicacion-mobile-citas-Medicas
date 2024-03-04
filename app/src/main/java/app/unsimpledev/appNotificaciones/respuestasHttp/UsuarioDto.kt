package app.unsimpledev.appNotificaciones.respuestasHttp

data class UsuarioDto(
    var materno: String? = null,
    var genero: String? = null,
    var password: String? = null,
    var login: String? = null,
    var nombre: String? = null,
    var id: Int? = null,
    var direccion: String? = null
){
    override fun toString(): String {
        return "UsuarioDto(materno=$materno, genero=$genero, password=$password, login=$login, nombre=$nombre, id=$id, direccion=$direccion)"
    }
}