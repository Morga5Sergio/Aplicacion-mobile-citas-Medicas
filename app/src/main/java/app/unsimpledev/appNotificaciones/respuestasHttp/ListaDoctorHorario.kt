package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import java.sql.Time

data class ListaDoctorHorario (
    @SerializedName("arrDoctorHorario")
    val arrDoctorHorario: List<DoctorHorario>,
    val longitud: Int,
    val fechaActual: String
)

data class DoctorHorario(
    @SerializedName("doctor_id")
    val doctorId: Int?,
    @SerializedName("id_especialidad")
    val idEspecialidad: Int?,
    @SerializedName("nombre")
    val nombre: String?,
    @SerializedName("paterno")
    val paterno: String?,
    @SerializedName("materno")
    val materno: String?,
    @SerializedName("horario_id")
    val horarioId: Int?,
    @SerializedName("hora_inicio_man")
    val horaInicioMan: String?,
    @SerializedName("hora_fin_man")
    val horaFinMan: String?,
    @SerializedName("hora_inicio_tar")
    val horaInicioTar: String?,
    @SerializedName("hora_fin_tar")
    val hoarioFinTar: String?,
    @SerializedName("dia_id")
    val diaId: Int?,
    @SerializedName("nro_ficha")
    val nroFicha: Int?,
):Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeValue(doctorId)
        parcel.writeValue(idEspecialidad)
        parcel.writeString(nombre)
        parcel.writeString(paterno)
        parcel.writeString(materno)
        parcel.writeValue(horarioId)
        parcel.writeString(horaInicioMan)
        parcel.writeString(horaFinMan)
        parcel.writeString(horaInicioTar)
        parcel.writeString(hoarioFinTar)
        parcel.writeValue(diaId)
        parcel.writeValue(nroFicha)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun toString(): String {
        return "DoctorHorario(doctorId=$doctorId, idEspecialidad=$idEspecialidad, nombre=$nombre, paterno=$paterno, materno=$materno, horarioId=$horarioId, horaInicioMan=$horaInicioMan, horaFinMan=$horaFinMan, horaInicioTar=$horaInicioTar, hoarioFinTar=$hoarioFinTar, diaId=$diaId, nroFicha=$nroFicha)"
    }


    companion object CREATOR : Parcelable.Creator<DoctorHorario> {
        override fun createFromParcel(parcel: Parcel): DoctorHorario {
            return DoctorHorario(parcel)
        }

        override fun newArray(size: Int): Array<DoctorHorario?> {
            return arrayOfNulls(size)
        }
    }


}