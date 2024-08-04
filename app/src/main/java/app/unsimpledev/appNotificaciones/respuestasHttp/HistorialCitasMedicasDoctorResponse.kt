package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class HistorialCitasMedicasDoctorResponse(
    @SerializedName("arrListaCitaMedicaDoctor")
    val arrListaCitaMedica: List<ListaMedicaDoctor>,
    val longitud: Int)
data class ListaMedicaDoctor(
    @SerializedName("id_cita_medica")
    val id_cita_medica: Int?,
    @SerializedName("cita_id_paciente")
    val cita_id_paciente: Int?,
    @SerializedName("id_doctor")
    val persona_id: Int?,
    @SerializedName("doctor_id")
    val doctor_id: Int?,
    @SerializedName("id_especialidad")
    val id_especialidad: Int?,
    @SerializedName("nombre_especialidad")
    val nombre_especialidad: String?,
    @SerializedName("nro_ficha_medica")
    val nro_ficha_medica: Int?,
    @SerializedName("doctor_persona_id")
    val doctor_persona_id: Int?,
    @SerializedName("nombre")
    val nombre: String?,
    @SerializedName("paterno")
    val paterno: String?,
    @SerializedName("materno")
    val materno: String?,
    @SerializedName("id_persona_ori")
    val id_persona_ori: Int?,
    @SerializedName("fecha")
    val fecha: String?
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readString(),
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeValue(id_cita_medica)
        parcel.writeValue(cita_id_paciente)
        parcel.writeValue(persona_id)
        parcel.writeValue(doctor_id)
        parcel.writeValue(id_especialidad)
        parcel.writeString(nombre_especialidad)
        parcel.writeValue(nro_ficha_medica)
        parcel.writeValue(doctor_persona_id)
        parcel.writeString(nombre)
        parcel.writeString(paterno)
        parcel.writeString(materno)
        parcel.writeValue(id_persona_ori)
        parcel.writeString(fecha)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun toString(): String {
        return "ListaMedicaDoctor(id_cita_medica=$id_cita_medica, cita_id_paciente=$cita_id_paciente, persona_id=$persona_id, doctor_id=$doctor_id, id_especialidad=$id_especialidad, nombre_especialidad=$nombre_especialidad, nro_ficha_medica=$nro_ficha_medica, doctor_persona_id=$doctor_persona_id, nombre=$nombre, paterno=$paterno, materno=$materno, id_persona_ori=$id_persona_ori, fecha=$fecha)"
    }


    companion object CREATOR : Parcelable.Creator<ListaMedica> {
        override fun createFromParcel(parcel: Parcel): ListaMedica {
            return ListaMedica(parcel)
        }

        override fun newArray(size: Int): Array<ListaMedica?> {
            return arrayOfNulls(size)
        }
    }

}