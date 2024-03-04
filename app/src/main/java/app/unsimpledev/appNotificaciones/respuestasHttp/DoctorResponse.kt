package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class DoctorResponse (
    @SerializedName("arrDoctor")
    val arrDoctor: List<Doctor>,
    val longitud: Int
)
data class Doctor(
    @SerializedName("nombre")
    val nombre: String?,
    @SerializedName("id_persona")
    val id_persona: String?,
    @SerializedName("materno")
    val materno: String?,
    @SerializedName("paterno")
    val paterno: String?,
    @SerializedName("genero")
    val genero: String?,
    @SerializedName("tipo")
    val tipo: String?,
    @SerializedName("ci")
    val ci: String?,
    @SerializedName("id_especialidad")
    val id_especialidad: String?,
    @SerializedName("password")
    val password: String?,
):Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(nombre)
        parcel.writeString(id_persona)
        parcel.writeString(materno)
        parcel.writeString(paterno)
        parcel.writeString(genero)
        parcel.writeString(tipo)
        parcel.writeString(ci)
        parcel.writeString(id_especialidad)
        parcel.writeString(password)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Doctor> {
        override fun createFromParcel(parcel: Parcel): Doctor {
            return Doctor(parcel)
        }

        override fun newArray(size: Int): Array<Doctor?> {
            return arrayOfNulls(size)
        }
    }
}