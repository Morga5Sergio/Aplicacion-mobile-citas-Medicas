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
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import net.simplifiedcoding.mlkitsample.databinding.ActivityMainBinding
import net.simplifiedcoding.mlkitsample.facedetector.FaceDetectionActivity
import net.simplifiedcoding.mlkitsample.qrscanner.ScannerActivity
import org.json.JSONObject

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


        binding.buttonOpenScanner.setOnClickListener {
            /*this.action = Action.QR_SCANNER           requestCameraAndStart()*/
            val snackbar2 = Snackbar.make(it, "Registrara Usuario", 1500)
            snackbar2.show()
        }

        binding.buttonFaceDetect.setOnClickListener {
            this.action = Action.FACE_DETECTION
            requestCameraAndStart()
        }

        binding.btnLogin.setOnClickListener {
            /*this.action = Action.FACE_DETECTION
            requestCameraAndStart()*/
            val snackbar = Snackbar.make(it, "Ingrese su código", 1500)
            if(binding.edtUsuario.getText().toString() != ""  ){

                // TODO Consulta de codigo
                val codigo = binding.edtUsuario.getText().toString()
                val jsonUsuario = JSONObject().apply { put("id", codigo) }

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
                                                        );
                            val intent = Intent(this, MenuSlideCon::class.java)
                            intent.putExtra("claveUsu", usuario_uno)
                            startActivity(intent)
                        }else {
                            val snackbar2 = Snackbar.make(it, "EL código no es correcto", 1500)
                            snackbar2.show()
                        }
                        /*for (usuario in usuarios) {
                            println("ID: ${usuario.id}, Nombre: ${usuario.nombre}, Correo: ${usuario.correo}")
                            // Puedes realizar otras operaciones con los datos del usuario según tus necesidades
                        }*/
                    },
                    { error ->
                        // Manejar errores de la solicitud
                        println("Error: ${error.message}")
                    }
                )
                requestQueue.add(jsonObjectRequest);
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