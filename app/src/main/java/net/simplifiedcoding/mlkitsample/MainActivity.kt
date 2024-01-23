package net.simplifiedcoding.mlkitsample

import Usuario
import UsuarioResponse
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.result.contract.ActivityResultContracts.*
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.Response
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import net.simplifiedcoding.mlkitsample.databinding.ActivityMainBinding
import net.simplifiedcoding.mlkitsample.facedetector.FaceDetectionActivity
import net.simplifiedcoding.mlkitsample.qrscanner.ScannerActivity
import net.simplifiedcoding.mlkitsample.respuestasHttp.RespuestasUsuario
import org.json.JSONObject
import kotlinx.serialization.json.Json

class MainActivity : AppCompatActivity() {

    private val cameraPermission = android.Manifest.permission.CAMERA
    private lateinit var binding: ActivityMainBinding
    private var action = Action.QR_SCANNER

    // Boton de ingreso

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

        // TODO Internet

        // TODO Consulta de servicio con
        var requestQueue: RequestQueue  = Volley.newRequestQueue(this);
        val url = "http://192.168.1.202/BackProyectoDental/consultaUsuarioRegistrado.php"
        // TODO Parametros con POST
        /*val jsonObject = JSONObject()
        jsonObject.put("id", "pass123");*/
        val jsonUsuario = JSONObject().apply {
            put("id", "pass123")

        }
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
                for (usuario in usuarios) {
                    println("ID: ${usuario.id}, Nombre: ${usuario.nombre}, Correo: ${usuario.correo}")
                    // Puedes realizar otras operaciones con los datos del usuario según tus necesidades
                }
            },
            { error ->
                // Manejar errores de la solicitud
                println("Error: ${error.message}")
            }
        )
        requestQueue.add(jsonObjectRequest);

        binding.buttonOpenScanner.setOnClickListener {
            /*this.action = Action.QR_SCANNER
            requestCameraAndStart()*/
            val snackbar2 = Snackbar.make(
                it, // Vista padre en la que se mostrará el Snackbar
                "Registrara Usuario", // Mensaje a mostrar
                1500 // Duración del Snackbar (SHORT o LONG)
            )
            snackbar2.show()

        }

        binding.buttonFaceDetect.setOnClickListener {
            this.action = Action.FACE_DETECTION
            requestCameraAndStart()
        }

        binding.btnLogin.setOnClickListener {
            Log.i("GaryMorga " , "Ingresa a la aplicacion");
            /*this.action = Action.FACE_DETECTION
            requestCameraAndStart()*/

            val snackbar = Snackbar.make(
                it, // Vista padre en la que se mostrará el Snackbar
                "Ingrese su código", // Mensaje a mostrar
                1500 // Duración del Snackbar (SHORT o LONG)
            )

            if(binding.edtUsuario.getText().toString() != ""  ){
                if(binding.edtUsuario.getText().toString() == "PPQM-8328973"){
                    val intent = Intent(this, MenuSlideCon::class.java)
                    startActivity(intent)
                }else {
                    val snackbar2 = Snackbar.make(
                        it, // Vista padre en la que se mostrará el Snackbar
                        "EL código no es correcto", // Mensaje a mostrar
                        1500 // Duración del Snackbar (SHORT o LONG)
                    )
                    snackbar2.show()
                }
            }else {
                snackbar.show() // Muestra el Snackbar
            }

        }
    }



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