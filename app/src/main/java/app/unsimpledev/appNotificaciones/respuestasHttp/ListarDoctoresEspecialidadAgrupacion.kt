package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class ListarDoctoresEspecialidadAgrupacion (
    @SerializedName("arrDoctorEspecialidadesAgrupacion")
    val arrDoctorEspecialidadesAgrupacion: List<DoctorEspecialidadesAgrupacion>,
    val longitud: Int
)
data class DoctorEspecialidadesAgrupacion(
    @SerializedName("doctor_id")
    val doctorId: Int?,
    @SerializedName("id_especialidad")
    val idEspecialidad: Int?,
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeValue(doctorId)
        parcel.writeValue(idEspecialidad)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<DoctorEspecialidadesAgrupacion> {
        override fun createFromParcel(parcel: Parcel): DoctorEspecialidadesAgrupacion {
            return DoctorEspecialidadesAgrupacion(parcel)
        }

        override fun newArray(size: Int): Array<DoctorEspecialidadesAgrupacion?> {
            return arrayOfNulls(size)
        }
    }

}