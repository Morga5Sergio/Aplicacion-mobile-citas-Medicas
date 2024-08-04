package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class SeguimientoPacienteResponse (
     @SerializedName("arrSeguimiento_citaMedica")
     val arrSeguimiento_citaMedica: List<SeguimientoPaciente>,
     val longitud: Int)
data class SeguimientoPaciente(
    @SerializedName("id_seguimiento")
    val id_seguimiento: Int?,
    @SerializedName("id_cita_medica")
    val id_cita_medica: Int?,
    @SerializedName("id_paciente")
    val id_paciente: Int?,
    @SerializedName("id_doctor")
    val id_doctor: Int?,
    @SerializedName("descripcion")
    val descripcion: String?,
    @SerializedName("fecha")
    val fecha: String?,
    @SerializedName("estado_cita")
    val estado_cita: String?,
): Parcelable{
    constructor(parcel: Parcel) : this(
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeValue(id_seguimiento)
        parcel.writeValue(id_cita_medica)
        parcel.writeValue(id_paciente)
        parcel.writeValue(id_doctor)
        parcel.writeString(descripcion)
        parcel.writeString(fecha)
        parcel.writeString(estado_cita)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun toString(): String {
        return "SeguimientoPaciente(id_seguimiento=$id_seguimiento, id_cita_medica=$id_cita_medica, id_paciente=$id_paciente, id_doctor=$id_doctor, descripcion=$descripcion, fecha=$fecha, estado_cita=$estado_cita)"
    }

    companion object CREATOR : Parcelable.Creator<SeguimientoPaciente> {
        override fun createFromParcel(parcel: Parcel): SeguimientoPaciente {
            return SeguimientoPaciente(parcel)
        }

        override fun newArray(size: Int): Array<SeguimientoPaciente?> {
            return arrayOfNulls(size)
        }
    }

}