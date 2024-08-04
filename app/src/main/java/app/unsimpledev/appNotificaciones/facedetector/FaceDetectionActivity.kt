package app.unsimpledev.appNotificaciones.facedetector

import Usuario
import UsuarioResponse
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.face.FaceDetection
import com.google.mlkit.vision.face.FaceDetector
import com.google.mlkit.vision.face.FaceDetectorOptions
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import app.unsimpledev.appNotificaciones.CameraXViewModel
import app.unsimpledev.appNotificaciones.MenuSlideCon
import app.unsimpledev.appNotificaciones.actividades.FichaActivity
import app.unsimpledev.appNotificaciones.databinding.ActivityFaceDetectionBinding
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import app.unsimpledev.appNotificaciones.utilidades.MySharedPreferences
import org.json.JSONObject
import java.util.concurrent.Executors

class FaceDetectionActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFaceDetectionBinding
    private lateinit var cameraSelector: CameraSelector
    private lateinit var processCameraProvider: ProcessCameraProvider
    private lateinit var cameraPreview: Preview
    private lateinit var imageAnalysis: ImageAnalysis
    // Declara una variable booleana para controlar si se ha iniciado el Intent
    private var intentStarted = false

    //private var intentStarted: Boolean? = false
    private val cameraXViewModel = viewModels<CameraXViewModel>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFaceDetectionBinding.inflate(layoutInflater)
        setContentView(binding.root)
       // intentStarted = false;
        cameraSelector = CameraSelector.Builder().requireLensFacing(CameraSelector.LENS_FACING_FRONT).build()
        cameraXViewModel.value.processCameraProvider.observe(this) { provider ->
            processCameraProvider = provider
            bindCameraPreview()
            bindInputAnalyser()
        }

    }

    private fun bindCameraPreview() {
        cameraPreview = Preview.Builder()
            .setTargetRotation(binding.previewView.display.rotation)
            .build()
        cameraPreview.setSurfaceProvider(binding.previewView.surfaceProvider)
        try {
            processCameraProvider.bindToLifecycle(this, cameraSelector, cameraPreview)
        } catch (illegalStateException: IllegalStateException) {
            Log.e(TAG, illegalStateException.message ?: "IllegalStateException")
        } catch (illegalArgumentException: IllegalArgumentException) {
            Log.e(TAG, illegalArgumentException.message ?: "IllegalArgumentException")
        }
    }

    private fun bindInputAnalyser() {
        val detector = FaceDetection.getClient(
            FaceDetectorOptions.Builder()
                .setPerformanceMode(FaceDetectorOptions.PERFORMANCE_MODE_FAST)
                .setContourMode(FaceDetectorOptions.CONTOUR_MODE_NONE)
                .build()
        )
        imageAnalysis = ImageAnalysis.Builder()
            .setTargetRotation(binding.previewView.display.rotation)
            .build()

        val cameraExecutor = Executors.newSingleThreadExecutor()

        imageAnalysis.setAnalyzer(cameraExecutor) { imageProxy ->
            processImageProxy(detector, imageProxy)
        }

        try {
            processCameraProvider.bindToLifecycle(this, cameraSelector, imageAnalysis)
        } catch (illegalStateException: IllegalStateException) {
            Log.e(TAG, illegalStateException.message ?: "IllegalStateException")
        } catch (illegalArgumentException: IllegalArgumentException) {
            Log.e(TAG, illegalArgumentException.message ?: "IllegalArgumentException")
        }
    }
    suspend fun delayTwoSeconds() {
        delay(4000) // Suspender la ejecución por 2 segundos sin bloquear el hilo principal
    }

    @SuppressLint("UnsafeOptInUsageError")
    private fun processImageProxy(detector: FaceDetector, imageProxy: ImageProxy) {
        if (intentStarted) {
            // Si el Intent ya se ha iniciado, no procesar más imágenes
            imageProxy.close()
            return
        }
        val mySharedPreferences = MySharedPreferences(this)
        val inputImage = InputImage.fromMediaImage(imageProxy.image!!, imageProxy.imageInfo.rotationDegrees)
        detector.process(inputImage).addOnSuccessListener { faces ->
            binding.graphicOverlay.clear()

            var requestQueue: RequestQueue = Volley.newRequestQueue(this);
            val url = GlobalVariables.UriConsultaRegistroLogin

            faces.forEach { face ->
                val faceBox = FaceBox(binding.graphicOverlay, face, imageProxy.image!!.cropRect)
                binding.graphicOverlay.add(faceBox)
                // TODO Consulta de codigo
                //val codigo = binding.edtUsuario.getText().toString()

                if(!intentStarted){
                    val jsonUsuario = JSONObject().apply {
                        put("id", mySharedPreferences.getString("password", ""))
                        put("tipo", "paciente")
                    }

                    val jsonObjectRequest = JsonObjectRequest(
                        Request.Method.POST, url, jsonUsuario,
                        { response ->
                            intentStarted = true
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
                                    usuarios[0].id_paciente);
                                val intent = Intent(this, MenuSlideCon::class.java)
                                intent.putExtra("claveUsu", usuario_uno)
                                intent.putExtra("tipoUsuario", "paciente")
                                startActivity(intent)
                                finish()
                                imageProxy.close()
                            }else {
                                imageProxy.close()
                                /*val snackbar2 = Snackbar.make(applicationContext, "EL código no es correcto", 1500)
                                snackbar2.show()*/
                            }
                        },
                        { error ->
                            println("Error: ${error.message}")
                        }
                    )
                    requestQueue.add(jsonObjectRequest);
                    imageProxy.close()
                }


                /*  val faceBox = FaceBox(binding.graphicOverlay, face, imageProxy.image!!.cropRect)
                  binding.graphicOverlay.add(faceBox)
                  Log.i("Deteccion", " Entra en la Deteccion");
                  //val intent = Intent(this, MenuSlideCon::class.java)
                  val usuario_uno = Usuario("sdfdsf",
                      "sdfdsf",
                      "sdfdsf",
                      "sdfdsf",
                      "sdfdsf",
                      "sdfdsf",
                      1,
                      "sdfdsf",
                      "sdfdsf",
                      "sdfdsf",
                      "sdfdsf",
                      "sdfdsf",
                      "sdfdsf");
                  val intent = Intent(this, MenuSlideCon::class.java)
                  intent.putExtra("claveUsu", usuario_uno)
                  startActivity(intent)*/
            }
            imageProxy.close()
        }.addOnFailureListener {
            it.printStackTrace()
        }.addOnCompleteListener {
            imageProxy.close()
        }
    }

    companion object {
        private val TAG = FaceDetectionActivity::class.simpleName
        fun startActivity(context: Context) {
            Intent(context, FaceDetectionActivity::class.java).also {
                context.startActivity(it)
            }
        }
    }
}