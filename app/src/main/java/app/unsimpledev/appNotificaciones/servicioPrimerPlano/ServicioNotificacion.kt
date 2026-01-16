package bo.gob.sin.mobile.administraciontributaria.common.serviceNotification

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.media.RingtoneManager
import android.os.AsyncTask
import android.os.Build
import android.os.IBinder
import android.provider.Settings
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import app.unsimpledev.appNotificaciones.MainActivity
import app.unsimpledev.appNotificaciones.R
import bo.gob.sin.mobile.administraciontributaria.ui.activity.menu.SocketHandler
//import bo.gob.sin.mobile.administraciontributaria.ui.activity.menu.SocketHandler

import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import kotlin.random.Random


class ServicioNotificacion : Service() {

    private val channelID = "myChannelNotificacion"
    private val channelName = "chanelName"
    private val TAG: String = "MiServicio"
    private var numberDoc: Long = 0L

    private val CHANNEL_ID = "SocketIOServiceChannel"
    override fun onCreate() {
        super.onCreate()

        // Llama a startForeground inmediatamente
        // startForeground(1, createNotification())
    }

    override fun onDestroy() {
        super.onDestroy()
    }

    private fun createNotification(): Notification {
        val notificationIntent = Intent(this, MainActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(this, 0, notificationIntent, PendingIntent.FLAG_IMMUTABLE)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val serviceChannel = NotificationChannel(
                CHANNEL_ID,
                "SocketIO Service Channel",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(serviceChannel)
        }

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setContentTitle("Socket.IO Service")
            .setContentText("El servicio está en ejecución")
            .setSmallIcon(R.drawable.diente_fragturado) // Icono de la notificación
            .setContentIntent(pendingIntent)
            .build()
    }
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.i("Emtras", "Entra Aqui");
        canalNotificacion()
        socket()
        //socketReenvio()
        return START_STICKY
    }

    fun socket() {
        SocketHandler.inicializarSocket()
        Log.i("NOtificacionA", " Entra Aqui Android");
        // SocketHandler.getSocket().off()
        SocketHandler.getSocket().on("noti") { args ->
            Log.d("socketHud"," GaryMorga ::::::::::: "+args);
            Log.d("socketHud"," GaryMorga ::::::::::: "+args[0].toString());
            if(args.isNotEmpty()){
                val data = args[0] as JSONObject
                // Extraer los datos del JSONObject
                val titulo = data.getString("titulo")
                val descripcion = data.getString("descripcion")

                // Utilizar los datos recibidos (por ejemplo, mostrar una notificación)
                println("Título: $titulo")
                println("Descripción: $descripcion")
                notificacionPrueba( titulo,  descripcion)
            }
            //notificacionPrueba()
        }
    }
    /*fun socketReenvio(){
        //SocketHandler.getSocket().off()
        if (vUsuarioDtos.getTipoUsuario() == 1823 || vUsuarioDtos.getTipoUsuario() == 4689) {
            numberDoc = vUsuarioDtos.getNumeroDocumento().toLong()
            // TODO Se envia numero de Documento
            SocketHandler.getSocket().emit("reenviar", numberDoc)
        } else {
            // TODO Se envia NIt
            numberDoc = vUsuarioDtos.getNit().toLong()
            SocketHandler.getSocket().emit("reenviar", numberDoc)
        }
    }*/

    override fun onBind(p0: Intent?): IBinder? = null

    fun canalNotificacion() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name: CharSequence = channelName
            val description = "DescripcionCanal"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(channelID, name, importance)
            channel.description = description
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
        }
    }

   /* fun notificacion(datosNotificacion: String) {
        notificacionDto = NotificacionFactura()
        val jsonString = datosNotificacion
        val jsonObject = JSONObject(jsonString)
        val tipo = jsonObject.getString("tipo")
        var idNotificacion = ""
        idNotificacion = jsonObject.getString("idNotificacion")
        val cabezera = jsonObject.getString("cabezera")
        val cuerpo = jsonObject.getString("cuerpo")

        val intentnuevo1 = Intent(applicationContext, BaseLoginActivity::class.java)
        intentnuevo1.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

        val cadenaConNumerosYLetras = idNotificacion

        val idNotificacionSoloNumeros = obtenerSoloNumeros(cadenaConNumerosYLetras)
        val numerosTruncados = truncarCadenaTwo(idNotificacionSoloNumeros, 7)

        notificacionDto.setTipo(tipo)
        notificacionDto.setIdPush(idNotificacion)
        notificacionDto.setIdNotificacionNumber(numerosTruncados.toInt())            // Manejar la respuesta según tus necesidades



        if (tipo.equals("notificacion", ignoreCase = true)) {
            val archivoAdjuntoActuadoId = jsonObject.getString("archivoAdjuntoActuadoId")
            notificacionDto.setArchivoAdjuntoActuadoId(archivoAdjuntoActuadoId)
            val estadoNotificacionElectronicoId = jsonObject.getString("estadoNotificacionElectronicoId")
            notificacionDto.setEstadoNotificacionElectronicoId(estadoNotificacionElectronicoId)
            val actoAdministrativo= jsonObject.getString("actoAdministrativo")
            notificacionDto.setActoAdministrativo(actoAdministrativo);
        } else {
            if (tipo.equals("avisos", ignoreCase = true)) {
                val archivoPdfId = jsonObject.getString("archivoPdf")
                notificacionDto.setArchivoPdfId(archivoPdfId)
            }
        }

        intentnuevo1.putExtra("notificacionDto", notificacionDto)
        val requestCode = generarNumeroAlAzar()
        val intentEnvio1: PendingIntent

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            intentEnvio1 = PendingIntent.getActivity(
                applicationContext,
                requestCode,
                intentnuevo1,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )
        } else {
            intentEnvio1 = PendingIntent.getActivity(
                applicationContext,
                requestCode,
                intentnuevo1,
                PendingIntent.FLAG_UPDATE_CURRENT
            )
        }

        if (tipo.equals("avisos", ignoreCase = true)) {
            val idAviso = obtenerDesdeJSON(datosNotificacion, "idNotificacion")
            notificacionEnvio(idAviso, "notificaPush", intentEnvio1, cabezera, cuerpo)
        }
        if (tipo.equals("notificacion", ignoreCase = true)) {
            val idNotificacion = obtenerDesdeJSON(datosNotificacion, "idNotificacion")
            notificacionEnvio(idNotificacion, "notificaPush", intentEnvio1, cabezera, cuerpo)
        }
        if (tipo.equals("mensajeria", ignoreCase = true)) {
            notificacionEnvio(idNotificacion, "mensajeria", intentEnvio1, cabezera, cuerpo)
        }

    }*/

    fun notificacionObtener(datosNotificacion: String): String {
        val jsonString = datosNotificacion
        val jsonObject = JSONObject(jsonString)
        var idNotificacion = ""
        idNotificacion = jsonObject.getString("idNotificacion")


        return idNotificacion
    }

    fun notificacionObtenerTipo(datosNotificacion: String): String {
        val jsonString = datosNotificacion
        val jsonObject = JSONObject(jsonString)
        var tipo = ""
        tipo = jsonObject.getString("tipo")

        return tipo
    }


    fun notificacionEnvio(idNotificacion: String, strSharedPreference: String, intentEnvio1: PendingIntent, cabezera: String, cuerpo: String) {

        val idNotificacionConvertido = obtenerSoloNumeros(idNotificacion)
        val numerosTruncados = truncarCadenaTwo(idNotificacionConvertido, 7)

        val builder = NotificationCompat.Builder(this, channelID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(cabezera)
            .setContentText(cuerpo)
            .setStyle(NotificationCompat.BigTextStyle().bigText(cuerpo))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setWhen(System.currentTimeMillis())
            .setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))
            .setContentIntent(intentEnvio1)
            .setAutoCancel(true)
        val notificationManager = NotificationManagerCompat.from(this)

        notificationManager.notify(numerosTruncados.toInt(), builder.build())
    }

    fun notificacionPrueba(titulo: String,   descripcion: String){
        /*val idNotificacionConvertido = obtenerSoloNumeros(idNotificacion)
        val numerosTruncados = truncarCadenaTwo(idNotificacionConvertido, 7)*/

        val builder = NotificationCompat.Builder(this, channelID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle(titulo)
            .setContentText(descripcion)
            .setStyle(NotificationCompat.BigTextStyle().bigText(descripcion))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setWhen(System.currentTimeMillis())
            .setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))
            //.setContentIntent(intentEnvio1)
            .setAutoCancel(true)
        val notificationManager = NotificationManagerCompat.from(this)

        notificationManager.notify(4, builder.build())
    }

    fun obtenerSoloNumeros(cadena: String): String {
        // Utilizamos una expresión regular para filtrar los dígitos
        return cadena.replace(Regex("[^0-9]"), "")
    }


    fun truncarCadenaTwo(cadena: String, longitudMaxima: Int): String {
        return if (cadena.length > longitudMaxima) {
            cadena.substring(cadena.length - longitudMaxima)
        } else {
            cadena
        }
    }

    fun generarNumeroAlAzar(): Int {
        return Random.nextInt(10000000)
    }

    fun obtenerDesdeJSON(jsonStr: String, idNotificacionAvisos: String): String {
        try {
            val jsonObject = JSONObject(jsonStr)
            return jsonObject.getString(idNotificacionAvisos)
        } catch (e: Exception) {
            e.printStackTrace()
            return ""
        }
    }


}