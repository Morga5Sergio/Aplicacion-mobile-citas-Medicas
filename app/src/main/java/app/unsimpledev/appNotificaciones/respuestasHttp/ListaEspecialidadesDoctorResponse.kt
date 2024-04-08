package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class ListaEspecialidadesDoctorResponse(
    @SerializedName("arrListEspecialidades")
    val arrListEspecialidades: List<listaEspecialidad>,
    val longitud: Int
)

data class listaEspecialidad(
    @SerializedName("persona_id")
    val personaId : Int?,
    @SerializedName("nombre_especialidad")
    val nombreEspecialidad : String?,
    @SerializedName("id_especialidad")
    val idEspecialidad : Int?,
    @SerializedName("doctor_id")
    val doctorId : Int?,
):Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeValue(personaId)
        parcel.writeString(nombreEspecialidad)
        parcel.writeValue(idEspecialidad)
        parcel.writeValue(doctorId)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun toString(): String {
        return "listaEspecialidad(personaId=$personaId, nombreEspecialidad=$nombreEspecialidad, idEspecialidad=$idEspecialidad, doctorId=$doctorId)"
    }

    companion object CREATOR : Parcelable.Creator<listaEspecialidad> {
        override fun createFromParcel(parcel: Parcel): listaEspecialidad {
            return listaEspecialidad(parcel)
        }

        override fun newArray(size: Int): Array<listaEspecialidad?> {
            return arrayOfNulls(size)
        }
    }

}