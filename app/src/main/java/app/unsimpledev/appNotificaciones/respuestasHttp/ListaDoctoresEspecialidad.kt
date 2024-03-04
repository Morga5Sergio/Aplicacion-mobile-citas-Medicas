package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class ListaDoctoresEspecialidad (
    @SerializedName("arrDoctorEspecialidades")
    val arrEspecialidades: List<DoctorEspecialidades>,
    val longitud: Int
)

data class DoctorEspecialidades(
    @SerializedName("id_especialidad")
    val idEspecialidad: Int?,
    @SerializedName("materno")
    val materno: String?,
    @SerializedName("paterno")
    val paterno: String?,
    @SerializedName("nombre")
    val nombre: String?,
    @SerializedName("genero")
    val genero: String?,
    @SerializedName("doctor_id")
    val doctorId: Int?,
    @SerializedName("persona_id")
    val personaId: Int?,
    @SerializedName("persona_especialidad")
    val nombreEspecialidad: Int?,
    @SerializedName("horario_id")
    val horarioId: Int?,
    @SerializedName("dia_id")
    val diaId: Int?,
    @SerializedName("horario_inicio_man")
    val horarioInicioMan: String?,
    @SerializedName("horario_fin_man")
    val horarioFinMan: String?,
    @SerializedName("horario_inicio_tar")
    val horarioInicioTar: String?,
    @SerializedName("horario_fin_tar")
    val hoarioFinTar: String?
):Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun describeContents(): Int {
        TODO("Not yet implemented")
    }

    override fun writeToParcel(dest: Parcel, flags: Int) {
        TODO("Not yet implemented")
    }

    override fun toString(): String {
        return "DoctorEspecialidades(idEspecialidad=$idEspecialidad, materno=$materno, paterno=$paterno, nombre=$nombre, genero=$genero, doctorId=$doctorId, personaId=$personaId, nombreEspecialidad=$nombreEspecialidad, horarioId=$horarioId, diaId=$diaId, horarioInicioMan=$horarioInicioMan, horarioFinMan=$horarioFinMan, horarioInicioTar=$horarioInicioTar, hoarioFinTar=$hoarioFinTar)"
    }

    companion object CREATOR : Parcelable.Creator<DoctorEspecialidades> {
        override fun createFromParcel(parcel: Parcel): DoctorEspecialidades {
            return DoctorEspecialidades(parcel)
        }

        override fun newArray(size: Int): Array<DoctorEspecialidades?> {
            return arrayOfNulls(size)
        }
    }
}