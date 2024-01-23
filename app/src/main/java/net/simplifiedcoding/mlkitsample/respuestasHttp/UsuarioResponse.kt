import com.google.gson.annotations.SerializedName

data class UsuarioResponse(
    @SerializedName("arrUsuario")
    val arrUsuario: List<Usuario>,
    val longitud: Int
)

data class Usuario(
    @SerializedName("materno")
    val materno: String,
    @SerializedName("genero")
    val genero: String,
    @SerializedName("paterno")
    val paterno: String,
    @SerializedName("password")
    val password: String,
    @SerializedName("login")
    val login: String,
    @SerializedName("nombre")
    val nombre: String,
    @SerializedName("id")
    val id: Int,
    @SerializedName("direccion")
    val direccion: String,
    @SerializedName("correo")
    val correo: String
)