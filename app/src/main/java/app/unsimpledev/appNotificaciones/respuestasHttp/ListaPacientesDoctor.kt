package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class ListaPacientesDoctor (
    @SerializedName("arrListaPacientesDoctor")
    val arrListaPacientesDoctor: List<pacienteDoctor>,
    val longitud: Int
)

data class pacienteDoctor(
    @SerializedName("nombre")
    val nombre: String?,
    @SerializedName("paterno")
    val paterno: String?,
    @SerializedName("materno")
    val materno: String?,
    @SerializedName("id_persona")
    val idPersona : Int?,
    @SerializedName("id")
    val id : Int?,
    @SerializedName("genero")
    val genero: String?,
    @SerializedName("ci")
    val ci: Int?
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(nombre)
        parcel.writeString(paterno)
        parcel.writeString(materno)
        parcel.writeValue(idPersona)
        parcel.writeValue(id)
        parcel.writeString(genero)
        parcel.writeValue(ci)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun toString(): String {
        return "pacienteDoctor(nombre=$nombre, paterno=$paterno, materno=$materno, idPersona=$idPersona, id=$id, genero=$genero, ci=$ci)"
    }

    companion object CREATOR : Parcelable.Creator<pacienteDoctor> {
        override fun createFromParcel(parcel: Parcel): pacienteDoctor {
            return pacienteDoctor(parcel)
        }

        override fun newArray(size: Int): Array<pacienteDoctor?> {
            return arrayOfNulls(size)
        }
    }

}