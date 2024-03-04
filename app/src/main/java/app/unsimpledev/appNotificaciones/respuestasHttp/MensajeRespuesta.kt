package app.unsimpledev.appNotificaciones.respuestasHttp

import android.os.Parcel
import android.os.Parcelable

data class MensajeRespuesta(
    val transaccion: Boolean,
    val mensaje: String?,
    val longitud: Int
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readByte() != 0.toByte(),
        parcel.readString(),
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeByte(if (transaccion) 1 else 0)
        parcel.writeString(mensaje)
        parcel.writeInt(longitud)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<MensajeRespuesta> {
        override fun createFromParcel(parcel: Parcel): MensajeRespuesta {
            return MensajeRespuesta(parcel)
        }

        override fun newArray(size: Int): Array<MensajeRespuesta?> {
            return arrayOfNulls(size)
        }
    }
}