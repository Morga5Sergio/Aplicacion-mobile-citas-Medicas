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
    @SerializedName("persona_id")
    val persona_id: String?,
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
    @SerializedName("doctor_id")
    val doctor_Id: Int?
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
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(nombre)
        parcel.writeString(persona_id)
        parcel.writeString(materno)
        parcel.writeString(paterno)
        parcel.writeString(genero)
        parcel.writeString(tipo)
        parcel.writeString(ci)
        parcel.writeString(id_especialidad)
        parcel.writeString(password)
        parcel.writeValue(doctor_Id)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun toString(): String {
        return "Doctor(nombre=$nombre, id_persona=$persona_id, materno=$materno, paterno=$paterno, genero=$genero, tipo=$tipo, ci=$ci, id_especialidad=$id_especialidad, password=$password, doctorId=$doctor_Id)"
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