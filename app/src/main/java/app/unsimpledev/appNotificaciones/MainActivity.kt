package app.unsimpledev.appNotificaciones

import Usuario
import UsuarioResponse
import android.app.Notification
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.textclassifier.ConversationActions.Message
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts.*
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import app.unsimpledev.appNotificaciones.databinding.ActivityMainBinding
import app.unsimpledev.appNotificaciones.facedetector.FaceDetectionActivity
import app.unsimpledev.appNotificaciones.qrscanner.ScannerActivity
import app.unsimpledev.appNotificaciones.respuestasHttp.Doctor
import app.unsimpledev.appNotificaciones.respuestasHttp.DoctorResponse
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import app.unsimpledev.appNotificaciones.utilidades.MySharedPreferences
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.Task
import com.google.android.gms.tasks.Tasks
import com.google.firebase.FirebaseApp
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.RemoteMessage
import org.json.JSONObject


import java.io.IOException

import com.google.firebase.ktx.Firebase
import com.google.firebase.messaging.ktx.messaging
import com.google.firebase.messaging.ktx.remoteMessage
import kotlin.collections.HashMap
//import com.google.firebase.messaging.Notification
//import com.google.firebase.messaging.ktx.Message
class MainActivity : AppCompatActivity() {

    private val cameraPermission = android.Manifest.permission.CAMERA
    private lateinit var binding: ActivityMainBinding
    private var action = Action.QR_SCANNER
    private var TipoPersona: String? = null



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
        val url = GlobalVariables.UriConsultaRegistroLogin
        val urlDoctor = GlobalVariables.UriConsultaRegistroDoctor
        val mySharedPreferences = MySharedPreferences(this)
        binding.buttonOpenScanner.setOnClickListener {
            /*this.action = Action.QR_SCANNER           requestCameraAndStart()*/
            sendNotification()
            //sendNotificationToTopic()
            val snackbar2 = Snackbar.make(it, "Se envio la notificacion", 1500)
            snackbar2.show()
        }

        //binding.switch1.isChecked = true
        TipoPersona = "doctor"
        // TODO CAMBIAR a un combo
        binding.switch1.setOnCheckedChangeListener { buttonView, isChecked ->
            if (isChecked) {
                binding.switch1.setText("Doctor")
                TipoPersona = "doctor"
                // El Switch está activado
                // Realiza alguna acción cuando el Switch está activado
            } else {
                binding.switch1.setText("Paciente")
                TipoPersona = "paciente"
                // El Switch está desactivado
                // Realiza alguna acción cuando el Switch está desactivado
            }
        }
        binding.btnLogin.setOnClickListener {
            /*this.action = Action.FACE_DETECTION
            requestCameraAndStart()*/
            val snackbar = Snackbar.make(it, "Ingrese su código", 1500)
            if(binding.edtUsuario.getText().toString() != ""  ){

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
                        Request.Method.POST, url, jsonUsuario,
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
                                    usuarios[0].id_persona);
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
                    val jsonObjectRequest = JsonObjectRequest(
                        Request.Method.POST, urlDoctor, jsonUsuario,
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
                            Toast.makeText(this,"Error mensaje==> " +error.message.toString(), Toast.LENGTH_LONG).show()
                            println("Error: ${error.message}")
                        }
                    )
                    requestQueue.add(jsonObjectRequest);
                }
            }else {
                snackbar.show() // Muestra el Snackbar
            }
        }
        binding.buttonFaceDetect.setOnClickListener {
            this.action = Action.FACE_DETECTION
            requestCameraAndStart()
        }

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