package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class SeleccionaSiHayPago (
    @SerializedName("arrListPagopaciente")
    val arrListPagopaciente: List<listaPagoPaciente>,
    val longitud: Int,
    val sumaACuenta: Int,
    val verificarTerminoPago: String,
)
data class listaPagoPaciente(
    @SerializedName("id_paciente_pago")
    val idPacientePago: Int?,
    @SerializedName("id_persona_paciente")
    val idPersonaPaciente: Int?,
    @SerializedName("id_paciente")
    val idPaciente: Int?,
    @SerializedName("id_doctor_pago")
    val idDoctorPago: Int?,
    @SerializedName("id_persona_doctor")
    val id_persona_doctor: Int?,
    @SerializedName("doctor_id")
    val doctorId: Int?,
    @SerializedName("id_especialidad")
    val idEspecialidad: Int?,
    @SerializedName("monto")
    val monto: String?,
    @SerializedName("fecha_pago")
    val fecha_pago: String?,
    @SerializedName("id_pago")
    val idPago: Int?,
    @SerializedName("a_cuenta")
    val aCuenta: String?,
    @SerializedName("debe")
    val debe: String?,
    @SerializedName("fecha_pago_debe")
    val fechaPagoDebe: String?,
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readString(),
        parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readString(),
        parcel.readString(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeValue(idPacientePago)
        parcel.writeValue(idPersonaPaciente)
        parcel.writeValue(idPaciente)
        parcel.writeValue(idDoctorPago)
        parcel.writeValue(id_persona_doctor)
        parcel.writeValue(doctorId)
        parcel.writeValue(idEspecialidad)
        parcel.writeString(monto)
        parcel.writeValue(idPago)
        parcel.writeString(aCuenta)
        parcel.writeString(debe)
        parcel.writeString(fechaPagoDebe)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun toString(): String {
        return "listaPagoPaciente(idPacientePago=$idPacientePago, idPersonaPaciente=$idPersonaPaciente, idPaciente=$idPaciente, idDoctorPago=$idDoctorPago, id_persona_doctor=$id_persona_doctor, doctorId=$doctorId, idEspecialidad=$idEspecialidad, monto=$monto, fecha_pago=$fecha_pago, idPago=$idPago, aCuenta=$aCuenta, debe=$debe, fechaPagoDebe=$fechaPagoDebe)"
    }


    companion object CREATOR : Parcelable.Creator<listaPagoPaciente> {
        override fun createFromParcel(parcel: Parcel): listaPagoPaciente {
            return listaPagoPaciente(parcel)
        }

        override fun newArray(size: Int): Array<listaPagoPaciente?> {
            return arrayOfNulls(size)
        }
    }

}