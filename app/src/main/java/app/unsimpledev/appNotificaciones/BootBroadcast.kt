package bo.gob.sin.mobile.administraciontributaria

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import bo.gob.sin.mobile.administraciontributaria.common.serviceNotification.ServicioNotificacion

class BootBroadcast : BroadcastReceiver() {



    override fun onReceive(ctx: Context, intent: Intent?) {

        var status = getConnectivityStatusString(ctx)
        ctx.startService(Intent(ctx, ServicioNotificacion::class.java))

        if (status != null) {
            if(status.isEmpty()||status.equals("No hay internet disponible")||status.equals("Sin conexión a Internet")) {
                status="Sin conexión a Internet";
            }
        }

        //  Toast.makeText(ctx, status, Toast.LENGTH_LONG).show();
    }


    fun getConnectivityStatusString(context: Context): String? {

        var status: String? = null
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = cm.activeNetworkInfo
        if (activeNetwork != null) {
            if (activeNetwork.type == ConnectivityManager.TYPE_WIFI) {
                status = "Wi-Fi habilitado"
                return status
            } else if (activeNetwork.type == ConnectivityManager.TYPE_MOBILE) {
                status = "Datos móviles habilitados"
                return status
            }
        } else {
            status = "No hay internet disponible"
            return status
        }
        return status
    }
}