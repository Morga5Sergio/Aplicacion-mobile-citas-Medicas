package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

data class ListaEspecialidades (
    @SerializedName("arrEspecialidades")
    val arrEspecialidades: List<Especialidades>,
    val longitud: Int
)

data class Especialidades(
    @SerializedName("id_especialidad")
    val idEspecialidad: Int?,
    @SerializedName("nombre_especialidad")
    val nombreEspecialidad: String?
):Parcelable{
    constructor(parcel: Parcel) : this(
        //parcel.readValue(Int::class.java.classLoader) as? Int,
        parcel.readInt(),
        parcel.readString()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeValue(idEspecialidad)
        parcel.writeString(nombreEspecialidad)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun toString(): String {
        return "Especialidades(idEspecialidad=$idEspecialidad, nombreEspecialidad=$nombreEspecialidad)"
    }

    companion object CREATOR : Parcelable.Creator<Especialidades> {
        override fun createFromParcel(parcel: Parcel): Especialidades {
            return Especialidades(parcel)
        }

        override fun newArray(size: Int): Array<Especialidades?> {
            return arrayOfNulls(size)
        }
    }


}