package app.unsimpledev.appNotificaciones

import Usuario
import UsuarioResponse
import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.net.ConnectivityManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.AdapterView.OnItemClickListener
import android.widget.AutoCompleteTextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts.RequestPermission
import androidx.appcompat.app.AppCompatActivity
import app.unsimpledev.appNotificaciones.adaptadores.dtoSpinner.TipoUsuarioDto
import app.unsimpledev.appNotificaciones.adaptadores.spiner.TipoUsuarioAdapter
import app.unsimpledev.appNotificaciones.databinding.ActivityMainBinding
import app.unsimpledev.appNotificaciones.facedetector.FaceDetectionActivity
import app.unsimpledev.appNotificaciones.qrscanner.ScannerActivity
import app.unsimpledev.appNotificaciones.respuestasHttp.Doctor
import app.unsimpledev.appNotificaciones.respuestasHttp.DoctorResponse
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import app.unsimpledev.appNotificaciones.utilidades.MySharedPreferences
import bo.gob.sin.mobile.administraciontributaria.BootBroadcast
import bo.gob.sin.mobile.administraciontributaria.common.serviceNotification.ServicioNotificacion
import bo.gob.sin.mobile.administraciontributaria.ui.activity.menu.SocketHandler
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.RemoteMessage
import com.google.gson.Gson
import io.socket.client.Socket
import org.json.JSONObject

class MainActivity : AppCompatActivity() {

    private val cameraPermission = android.Manifest.permission.CAMERA
    private lateinit var binding: ActivityMainBinding
    private var action = Action.QR_SCANNER
    private var TipoPersona: String? = ""
    private var myBroadcas = BootBroadcast()
    private lateinit var mSocket: Socket
    private val caja_tipo: TextInputLayout? = null
    var act_tipo: AutoCompleteTextView? = null
    var tipoUsuarioAdapter: TipoUsuarioAdapter? = null
    private val requestPermissionLauncher =
        registerForActivityResult(RequestPermission()) { isGranted ->
            if (isGranted) {
                startCamera()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        FirebaseApp.initializeApp(this);
        var requestQueue: RequestQueue  = Volley.newRequestQueue(this);
        val mySharedPreferences = MySharedPreferences(this)

        // Inicia el servidor de notificaciones
        funcionSocket()
        startNotificationService()
        registerBroadcastReceiver()


        val tipoUsuarioLista: MutableList<TipoUsuarioDto> = ArrayList<TipoUsuarioDto>()
        tipoUsuarioLista.add(TipoUsuarioDto(1, "Doctor"))
        tipoUsuarioLista.add(TipoUsuarioDto(2, "Paciente"))

        tipoUsuarioAdapter = TipoUsuarioAdapter(this, tipoUsuarioLista)
        binding.actipo.setAdapter(tipoUsuarioAdapter)

        binding.actipo!!.onItemClickListener =
            OnItemClickListener { parent: AdapterView<*>, view: View?, position: Int, id: Long ->
                Log.i("MorgaLiuca", " ==> " + parent.getItemAtPosition(position) as TipoUsuarioDto )
                Log.i("MorgaLiuca", " ==> " + parent.getItemAtPosition(position) as TipoUsuarioDto )
                var datos = parent.getItemAtPosition(position) as TipoUsuarioDto
                Log.i("MorgaLiuca", " ==> " + datos.tipoUsuarioId )
                if(datos.tipoUsuarioId == 1 ){
                    TipoPersona = "doctor"
                }else {
                    TipoPersona = "paciente"
                }
                // parent.getItemAtPosition(position) as TipoUsuarioDto
            }
        binding.btnLogin.setOnClickListener {
            if(binding.edtUsuario.getText().toString() != "" && !TipoPersona.equals("")  ){
                // TODO Consulta de codigo
                val codigo = binding.edtUsuario.getText().toString()
                // Se va a guardar en SharedPreference
                mySharedPreferences.saveString("password", codigo)
                val jsonUsuario = JSONObject().apply {
                    put("id", codigo)
                    put("tipo", TipoPersona)
                }
                // binding.textoId.setText(" Json => " + jsonUsuario + "  ==> url " + url)
                binding.textoId.setText("")
                if(TipoPersona.equals("paciente")){
                    val jsonObjectRequest = JsonObjectRequest(
                        Request.Method.POST, GlobalVariables.UriConsultaRegistroLogin, jsonUsuario,
                        { response ->
                            // Manejar la respuesta JSON array
                            val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                            // Deserializar la respuesta JSON usando el DTO
                            val usuarioResponse = gson.fromJson(response.toString(), UsuarioResponse::class.java)
                            // Acceder a la lista de usuarios
                            val usuarios: List<Usuario> = usuarioResponse.arrUsuario
                            // Iterar sobre los usuarios y realizar operaciones necesarias
                            if(usuarios.size > 0){
                                Log.i("Morga","Ingresa Aqui")
                                val usuario_uno = Usuario(usuarios[0].materno,
                                    usuarios[0].genero,
                                    usuarios[0].paterno,
                                    usuarios[0].password,
                                    usuarios[0].login,
                                    usuarios[0].nombre,
                                    usuarios[0].id,
                                    usuarios[0].direccion,
                                    usuarios[0].correo,
                                    usuarios[0].ci,
                                    usuarios[0].celular,
                                    usuarios[0].telefono,
                                    usuarios[0].id_persona,
                                    usuarios[0].id_paciente
                                );
                                val intent = Intent(this, MenuSlideCon::class.java)
                                intent.putExtra("claveUsu", usuario_uno)
                                intent.putExtra("tipoUsuario", TipoPersona)
                                startActivity(intent)
                            }else {
                                val snackbar2 = Snackbar.make(it, "EL código no es correcto o el usuario no es correcto", 1500)
                                snackbar2.show()
                            }
                        },
                        { error ->
                            Toast.makeText(this,"Error mensaje==> " +error.message.toString(), Toast.LENGTH_LONG).show()
                            println("Error: ${error.message}")
                        }
                    )
                    requestQueue.add(jsonObjectRequest);
                }else {
                    Log.i("gARYmORGA", " ===>tIPO pERSONA ")
                    val jsonObjectRequest = JsonObjectRequest(
                        Request.Method.POST, GlobalVariables.UriConsultaRegistroDoctor, jsonUsuario,
                        { response ->
                            // Manejar la respuesta JSON array
                            val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                            // Deserializar la respuesta JSON usando el DTO
                            val usuarioResponse = gson.fromJson(response.toString(), DoctorResponse::class.java)
                            // Acceder a la lista de usuarios
                            val usuarios: List<Doctor> = usuarioResponse.arrDoctor
                            // Iterar sobre los usuarios y realizar operaciones necesarias
                            if(usuarios.size > 0){
                                Log.i("Morga","Ingresa Aqui")
                                val doctor = Doctor(
                                    usuarios[0].nombre,
                                    usuarios[0].persona_id,
                                    usuarios[0].materno,
                                    usuarios[0].paterno,
                                    usuarios[0].genero,
                                    usuarios[0].tipo,
                                    usuarios[0].ci,
                                    usuarios[0].id_especialidad,
                                    usuarios[0].password,
                                    usuarios[0].doctor_Id
                                );
                                val intent = Intent(this, MenuSlideCon::class.java)
                                intent.putExtra("pDoctor", doctor)
                                intent.putExtra("tipoUsuario", TipoPersona)
                                startActivity(intent)
                            }else {
                                val snackbar2 = Snackbar.make(it, "EL código no es correcto o el usuario no es correcto", 1500)
                                snackbar2.show()
                            }
                        },
                        { error ->
                            Toast.makeText(this,"Error sdfsd mensaje==> " +error.message.toString(), Toast.LENGTH_LONG).show()
                            println("Error: ${error.message}")
                        }
                    )
                    requestQueue.add(jsonObjectRequest);
                }
            }else {
                val snackbar = Snackbar.make(it, "Ingrese el tipo o la contraseña", 1500)
                snackbar.show() // Muestra el Snackbar
            }
        }

        binding.buttonFaceDetect.setOnClickListener {
            this.action = Action.FACE_DETECTION
            requestCameraAndStart()
        }

    }

    private fun funcionSocket() {

        // Asignando soce socket()
        SocketHandler.setSocket()
        // estableciendo conneccion de socket()
        SocketHandler.establishConnection()


        /*try {
            mSocket = IO.socket("http://192.168.1.211:39568/")
        } catch (e: URISyntaxException) {
            Log.e("SocketIO", "Error creating socket", e)
        }

        mSocket.on(Socket.EVENT_CONNECT, Emitter.Listener {
            Log.d("SocketIO", "Connected")
            mSocket.emit("event_name", "data")
        }).on("event_name", Emitter.Listener { args ->
            val data = args[0] as JSONObject
            try {
                val message = data.getString("message")
                Log.d("SocketIO", "Received message: $message")
            } catch (e: JSONException) {
                Log.e("SocketIO", "Error parsing JSON", e)
            }
        }).on(Socket.EVENT_DISCONNECT, Emitter.Listener {
            Log.d("SocketIO", "Disconnected")
        })

        mSocket.connect()*/
    }

    /**
     * Método para Iniciar servicio de notificaciones si no está en ejecución
     * @author
     */
    private fun startNotificationService() {
        val serviceIntentData = Intent(this, ServicioNotificacion::class.java)
        if (!isServiceRunning(this, ServicioNotificacion::class.java)) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(serviceIntentData)
            } else {
                startService(serviceIntentData)
            }
        }
    }

    /**
     * Método para Registrar broadcast receiver
     * @author
     */
    private fun registerBroadcastReceiver() {
        val intentFilter = IntentFilter("android.intent.action.BATTERY_LOW")
        val objReceiver = MyBroadcastReceiver()
        registerReceiver(objReceiver, intentFilter)
        myBroadcas = BootBroadcast()
        broadcastIntent()
    }
    fun broadcastIntent() {
        registerReceiver(myBroadcas, IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION))
    }

    private fun isServiceRunning(context: Context, serviceClass: Class<*>): Boolean {
        val manager = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        for (service in manager.getRunningServices(Int.MAX_VALUE)) {
            if (serviceClass.name == service.service.className) {
                return true
            }
        }
        return false
    }
    private fun sendNotification() {
        /*val fcm = FirebaseMessaging.getInstance()
        fcm.send(RemoteMessage.Builder("295491659462" + "@fcm.googleapis.com")
            .setMessageId(System.currentTimeMillis().toString())
            .addData("title", "Título de la Notificación")
            .addData("body", "Cuerpo de la Notificación")
            .build())*/

        val message = RemoteMessage.Builder("/topics/all")
            .setMessageId(System.currentTimeMillis().toString())
            .addData("title", "Título de la Notificación")
            .addData("body", "Cuerpo de la Notificación")
            .build()

        FirebaseMessaging.getInstance().send(message)
    }


    private fun sendNotificationToTopic() {
        val message = RemoteMessage.Builder("allDevices")
            .setData(mapOf("message" to "This is a notification message"))
            .build()

        try {
            FirebaseMessaging.getInstance().send(message)
            println("Notificación enviada con éxito al tema 'allDevices'")
        } catch (e: Exception) {
            println("Fallo al enviar la notificación al tema: ${e.message}")
        }
    }
    /*private fun sendNotificationToTopic2() {
        val serverKey = "YOUR_SERVER_KEY"
        val topic = "allDevices"
        val url = "https://fcm.googleapis.com/v1/projects/PROJECT_ID/messages:send"

        val message = NotificationMessage(
            MessageData("This is a notification message"),
            "/topics/$topic"
        )

        val json = Gson().toJson(message)

        val requestBody = RequestBody.create(MediaType.parse("application/json"), json)

        val request = Request.Builder()
            .url(url)
            .addHeader("Authorization", "Bearer $serverKey")
            .post(requestBody)
            .build()

        val client = OkHttpClient()
        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                println("Fallo al enviar la notificación: ${e.message}")
            }

            override fun onResponse(call: Call, response: Response) {
                println("Notificación enviada con éxito al tema 'allDevices'")
            }
        })
    }*/
    private fun requestCameraAndStart() {
        if (isPermissionGranted(cameraPermission)) {
            startCamera()
        } else {
            requestCameraPermission()
        }
    }

    private fun startCamera() {
        when (action) {
            Action.QR_SCANNER -> startScanner()
            Action.FACE_DETECTION -> FaceDetectionActivity.startActivity(this)
        }
    }

    private fun requestCameraPermission() {
        when {
            shouldShowRequestPermissionRationale(cameraPermission) -> {
                cameraPermissionRequest(
                    positive = { openPermissionSetting() }
                )
            }
            else -> {
                requestPermissionLauncher.launch(cameraPermission)
            }
        }
    }

    private fun startScanner() {
        ScannerActivity.startScanner(this)
    }
}

data class NotificationMessage(val message: MessageData, val topic: String)
data class MessageData(val notification: String)