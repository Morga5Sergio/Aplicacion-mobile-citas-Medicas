package app.unsimpledev.appNotificaciones

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import java.util.concurrent.atomic.AtomicInteger

class MyFirebaseMessagingService: FirebaseMessagingService() {
    private val notificationId = AtomicInteger(0)
    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        Log.i("RESDS==> ", "REcibe la notificacion " + remoteMessage);

        remoteMessage.data.isNotEmpty().let {
            // Obtén los datos del mensaje

            val data = remoteMessage.data
            Log.i("DatosMensaje", " ==> " + data );
            // Crea un ID único para la notificación
             // val notificationId = 1
            // Crea un ID único para la notificación
            val currentNotificationId = notificationId.incrementAndGet()

            // Crea un canal de notificación si estás en Android Oreo o superior
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channelId = "channel_id"
                val channelName = "Channel Name"
                val channelDescription = "Channel Description"
                val importance = NotificationManager.IMPORTANCE_DEFAULT
                val channel = NotificationChannel(channelId, channelName, importance).apply {
                    description = channelDescription
                }
                // Registra el canal en el NotificationManager
                val notificationManager =
                    getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                notificationManager.createNotificationChannel(channel)
            }
                /*.setContentTitle(data["title"])
                .setContentText(data["message"])*/
            // Construye la notificación
            val builder = NotificationCompat.Builder(this, "channel_id")
                .setSmallIcon(R.drawable.icon_afiliado)
                .setContentTitle("Notificacion Dental")
                .setContentText(data["message"])
                .setStyle(NotificationCompat.BigTextStyle().bigText(data["message"]))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true) // Cierra la notificación cuando se hace clic en ella

            // Muestra la notificación
            with(NotificationManagerCompat.from(this)) {
                notify(currentNotificationId, builder.build())
            }
        }
    }

    override fun onNewToken(token: String){
        super.onNewToken(token)
        // Suscribir al dispositivo a un tema
        FirebaseMessaging.getInstance().subscribeToTopic("allDevices")
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    println("Suscrito al tema 'allDevices'")
                } else {
                    println("Fallo al suscribir al tema: ${task.exception?.message}")
                }
            }
    }
}