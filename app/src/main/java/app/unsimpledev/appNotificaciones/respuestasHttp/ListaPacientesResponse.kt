package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class ListaPacientesResponse (
    @SerializedName("arrListaPacientes")
    val arrListaPacientes: List<listaPacientes>,
    val longitud: Int
)

data class listaPacientes(
    @SerializedName("id_persona")
    val idPersona: Int?,
    @SerializedName("login")
    val login: String?,
    @SerializedName("nombre")
    val nombre: String?,
    @SerializedName("paterno")
    val paterno: String?,
    @SerializedName("materno")
    val materno: String?,
    @SerializedName("genero")
    val genero: String?,
):Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }


    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeValue(idPersona)
        parcel.writeString(login)
        parcel.writeString(nombre)
        parcel.writeString(paterno)
        parcel.writeString(materno)
        parcel.writeString(genero)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun toString(): String {
        return "listaPacientes(idPersona=$idPersona, login=$login, nombre=$nombre, paterno=$paterno, materno=$materno, genero=$genero)"
    }

    companion object CREATOR : Parcelable.Creator<listaPacientes> {
        override fun createFromParcel(parcel: Parcel): listaPacientes {
            return listaPacientes(parcel)
        }

        override fun newArray(size: Int): Array<listaPacientes?> {
            return arrayOfNulls(size)
        }
    }

}