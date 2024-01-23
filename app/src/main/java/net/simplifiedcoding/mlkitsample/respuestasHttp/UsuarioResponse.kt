import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class UsuarioResponse(
    @SerializedName("arrUsuario")
    val arrUsuario: List<Usuario>,
    val longitud: Int
)

data class Usuario(
    @SerializedName("materno")
    val materno: String?,
    @SerializedName("genero")
    val genero: String?,
    @SerializedName("paterno")
    val paterno: String?,
    @SerializedName("password")
    val password: String?,
    @SerializedName("login")
    val login: String?,
    @SerializedName("nombre")
    val nombre: String?,
    @SerializedName("id")
    val id: Int,
    @SerializedName("direccion")
    val direccion: String?,
    @SerializedName("correo")
    val correo: String?
) :Parcelable{
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun toString(): String {
        return "Usuario(materno='$materno', genero='$genero', paterno='$paterno', password='$password', login='$login', nombre='$nombre', id=$id, direccion='$direccion', correo='$correo')"
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(materno)
        parcel.writeString(genero)
        parcel.writeString(paterno)
        parcel.writeString(password)
        parcel.writeString(login)
        parcel.writeString(nombre)
        parcel.writeInt(id)
        parcel.writeString(direccion)
        parcel.writeString(correo)
    }

    companion object CREATOR : Parcelable.Creator<Usuario> {
        override fun createFromParcel(parcel: Parcel): Usuario {
            return Usuario(parcel)
        }

        override fun newArray(size: Int): Array<Usuario?> {
            return arrayOfNulls(size)
        }
    }
}