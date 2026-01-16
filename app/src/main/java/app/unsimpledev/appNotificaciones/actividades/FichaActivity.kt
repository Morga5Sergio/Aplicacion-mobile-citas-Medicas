package app.unsimpledev.appNotificaciones.actividades

import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import app.unsimpledev.appNotificaciones.MainActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import app.unsimpledev.appNotificaciones.PdfVista
import app.unsimpledev.appNotificaciones.databinding.ActivityFichaBinding
import app.unsimpledev.appNotificaciones.respuestasHttp.MensajeRespuesta
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables
import app.unsimpledev.appNotificaciones.utilidades.MySharedPreferences
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

class FichaActivity : AppCompatActivity() {

    private lateinit var  binding: ActivityFichaBinding
    private var pFechaActual: String? = null
    private var pNombreEspecialidad: String? = null
    private var pNombreUsuario: String? = null
    private var cedulaIdentidad: String? = null
    private var pNombreMedico: String? = null
    private var pHorario: String? = null
    private var pIdPersona: String? = null
    private var pIdPaciente: Int? = null
    private var vNumeroFicha: Int? = null
    private var vFechaActualServidor: String? = null
    private var valorFicha: String? = null
    private var pIdDoctor: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFichaBinding.inflate(layoutInflater)
        setContentView(binding.root)


     /*   if(checkPermission()){
            Toast.makeText(this, "Permiso Denegado", Toast.LENGTH_SHORT).show()
        } else {
            requestPermissions();
        }*/

        pNombreMedico = intent.getStringExtra("nombreMedico");

        val pDia = intent.getIntExtra("dia", 0);
        pHorario = intent.getStringExtra("horario");
        pIdDoctor = intent.getIntExtra("idDoctor", 0);

        Log.i("GaryMorga", " ==HOlrario => >" + pHorario )
        val mySharedPreferences = MySharedPreferences(context = this)
        vFechaActualServidor = intent.getStringExtra("fechaActualServidor");
        vNumeroFicha = intent.getIntExtra("vNroFicha", 0)
        Log.i("GAryMORGAS", " ===>NumeroDeFicha==> " + vNumeroFicha)
        val vNumeroFichaRestada =  vNumeroFicha!! -1;
        //val Ficha= vNumeroFicha!!.toInt() -1
        // TODO Verificar nulo en valorFicha
        valorFicha = evaluarValor(vNumeroFicha!!.toInt())
        pNombreUsuario = mySharedPreferences.getString("nombreUsuario", "Paola Quispe")
        cedulaIdentidad = mySharedPreferences.getString("cedulaIdentidad", "11111111")
        pNombreEspecialidad = mySharedPreferences.getString("nombre_especialidad", "Especialida CLinica")
        pIdPaciente = mySharedPreferences.getInt("idPaciente", 0)
        Log.i("ValorDeSharedDoctor" , " idDoctor==> " + pIdDoctor);
        Log.i("ValorDeSharedPreference" , " username ==> " + pNombreUsuario + " ==> NombreEspecialidad " + pNombreEspecialidad);
        Log.i("Datos ", " ==>pNombreMedico  " + pNombreMedico + " pDia " + pDia + " phorario " + pHorario );
        Log.i("Datos ", " idPersona==> " + pIdPersona );

        pFechaActual = obtenerFechaActual()
        Log.i("GGGG", " pFechaActual==> $pFechaActual  valor de la ficha  $valorFicha  idDoctor ==>  $pIdDoctor  idPciente $pIdPaciente"   )
        binding.botonDescargaPdf.setOnClickListener{
            mostrarToast("La descarga del PDF se hizo correctamente")
            generarPDF()
        }
        SeteoDeDatos()
        guardarCitaMedica(pIdPaciente!!, pIdDoctor!!.toInt(), pFechaActual!!,pHorario!!, valorFicha!!.toInt())
        ActualizacionFicha(pIdDoctor!!.toInt(),vNumeroFichaRestada,  )

    }

    fun guardarCitaMedica(idPaciente: Int, idDoctor: Int, fecha: String, hora: String, nroFicha: Int ){
        var requestQueue: RequestQueue = Volley.newRequestQueue(this);

        Log.i("GAryMorga_Ficha", " ===> idPaciente " +idPaciente+ " idDoctor " + idDoctor +" fecha "  + fecha + " hora " +hora  + " nroFicha " +nroFicha    )
        val jsonUsuario = JSONObject().apply {
            put("idPaciente", idPaciente)
            put("idDoctor", idDoctor)
            put("fecha", fecha)
            put("horaInicio", hora)
            put("nroFichaMedica", nroFicha)
        }

        Log.i("GaryMorga", " =====> " + jsonUsuario)
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, GlobalVariables.UriGuardarFichaMedica, jsonUsuario,
            { response ->
                // Manejar la respuesta JSON array
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                // Deserializar la respuesta JSON usando el DTO
                val usuarioResponse = gson.fromJson(response.toString(), MensajeRespuesta::class.java)
                if(usuarioResponse.transaccion){
                    Toast.makeText(applicationContext, usuarioResponse.mensaje, Toast.LENGTH_SHORT).show()
                }else {
                    Toast.makeText(applicationContext, usuarioResponse.mensaje, Toast.LENGTH_SHORT).show()
                }
            },
            { error ->
                println("Error: ${error.message}")
            }
        )
        requestQueue.add(jsonObjectRequest);
    }
    fun SeteoDeDatos(){
        binding.txtFechaActual.setText(pFechaActual)
        binding.txtNombreDoctor.setText("Doctor: " + pNombreMedico)
        binding.txtEspecialidad.setText("Especialidad: "+ pNombreEspecialidad)
        binding.txtHorario.setText(pHorario)
        binding.txtCedula.setText("Cedula: " + cedulaIdentidad)
        binding.txtAfiliado.setText("Paciente: " +pNombreUsuario)
        binding.txtNroFicha.setText("Nro Ficha: " + valorFicha)
        binding.txtHorario.setText(pHorario)
    }

    fun ActualizacionFicha(idDoctor: Int, numeroFicha: Int){

        var requestQueue: RequestQueue = Volley.newRequestQueue(this);
        val url = GlobalVariables.UriActualizarNroFicha
        val jsonUsuario = JSONObject().apply {
            put("idFicha", numeroFicha)
            put("idDoctor", idDoctor)
        }
        val jsonObjectRequest = JsonObjectRequest(
            Request.Method.POST, url, jsonUsuario,
            { response ->
                // Manejar la respuesta JSON array
                val gson = Gson() // Asegúrate de tener la dependencia de Gson en tu archivo build.gradle
                // Deserializar la respuesta JSON usando el DTO
                val usuarioResponse = gson.fromJson(response.toString(), MensajeRespuesta::class.java)
                if(usuarioResponse.transaccion){
                    Toast.makeText(applicationContext, usuarioResponse.mensaje, Toast.LENGTH_SHORT).show()
                }else {
                    Toast.makeText(applicationContext, usuarioResponse.mensaje, Toast.LENGTH_SHORT).show()
                }
                // Acceder a la lista de usuarios
                // val usuarios: List<Usuario> = usuarioResponse.arrUsuario
                // Iterar sobre los usuarios y realizar operaciones necesarias
                /*if(usuarios.size > 0){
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
                    startActivity(intent)*/
              /*  }else {
                    val snackbar2 = Snackbar.make(it, "EL código no es correcto o el usuario no es correcto", 1500)
                    snackbar2.show()
                }*/

            },
            { error ->
                println("Error: ${error.message}")
            }
        )
        requestQueue.add(jsonObjectRequest);
    }

    fun evaluarValor(valor: Int) :String {
        var valorString =""
        when (valor) {
            1 -> valorString = "10"
            2 -> valorString = "9"
            3 -> valorString = "8"
            4 -> valorString = "7"
            5 -> valorString = "6"
            6 -> valorString = "5"
            7 -> valorString = "4"
            8 -> valorString = "3"
            9 -> valorString = "2"
            10 -> valorString = "1"
            else -> println("El valor no está en ninguna de las condiciones anteriores")
        }
        return valorString;
    }

    private fun checkPermission(): Boolean {
        val permission1 = ContextCompat.checkSelfPermission(applicationContext, android.Manifest.permission.WRITE_EXTERNAL_STORAGE)
        val permission2 = ContextCompat.checkSelfPermission(applicationContext, android.Manifest.permission.READ_EXTERNAL_STORAGE)

        return permission1 == PackageManager.PERMISSION_GRANTED && permission2 == PackageManager.PERMISSION_GRANTED
    }

    private fun requestPermissions(){
        ActivityCompat.requestPermissions(
            this, arrayOf(
                android.Manifest.permission.WRITE_EXTERNAL_STORAGE,
                android.Manifest.permission.READ_EXTERNAL_STORAGE
            ),200
        )
    }

    private fun generarPDF(){
        val pdfDocument = PdfDocument()

        // Crear una página
        val pageInfo = PdfDocument.PageInfo.Builder(300, 600, 1).create()
        val page = pdfDocument.startPage(pageInfo)

        // Obtener el canvas para dibujar en la página
        val canvas = page.canvas

        // Agregar texto a la página
        val titlePaint = Paint()
        titlePaint.textSize = 20f
        canvas.drawText("Cita Médica", 100f, 50f, titlePaint)

        val contentPaint = Paint()
        contentPaint.textSize = 12f
        val content = "Fecha: " + pFechaActual +" ";
        canvas.drawText(content, 40f, 100f, contentPaint)

        val contentPaint1 = Paint()
        contentPaint1.textSize = 12f
        val content1 = "Horario: " + pHorario + "";
        canvas.drawText(content1, 40f, 120f, contentPaint1)
        val contentPaint2 = Paint()
        contentPaint2.textSize = 12f
        val content2 = "Médico: " + pNombreMedico + " "
        canvas.drawText(content2, 40f, 140f, contentPaint2)

        val contentPaint3 = Paint()
        contentPaint3.textSize = 12f
        val content3 = "Especialidad: " + pNombreEspecialidad
        canvas.drawText(content3, 40f, 160f, contentPaint3)

        val contentPaint4 = Paint()
        contentPaint4.textSize = 12f
        val content4 = "Paciente " + pNombreUsuario + " "
        canvas.drawText(content4, 40f, 180f, contentPaint4)

        pdfDocument.finishPage(page)

        val file = File(Environment.getExternalStorageDirectory(), "Archivo.pdf")
        try {
            pdfDocument.writeTo(FileOutputStream(file))
            Toast.makeText(this, "Se creo el PDF Correctamente", Toast.LENGTH_LONG).show()
            val intent = Intent(applicationContext, PdfVista::class.java)
            startActivity(intent)
        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if(requestCode == 200) {
            if(grantResults.isNotEmpty()){
                val writeStorage = grantResults[0] == PackageManager.PERMISSION_GRANTED
                val readStorage = grantResults[1] == PackageManager.PERMISSION_GRANTED
                if(writeStorage && readStorage ){
                    Toast.makeText(this, "Permiso Concedido", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "Permiso Denegado", Toast.LENGTH_LONG).show()
                    finish()
                }
            }
        }
    }

    fun obtenerFechaActual(): String {
        val formato = SimpleDateFormat("dd/MM/yyyy")
        val fecha = Date()
        return formato.format(fecha)
    }

    override fun onBackPressed() {
        // Aquí puedes manejar el evento del botón "Atrás".
        // Por ejemplo, mostrar un diálogo de confirmación.
        // TODO Ir al MenuPrincial
        val dialog = AlertDialog.Builder(this)
            .setTitle("Salir")
            .setMessage("¿Usted ya saco una Ficha Medica, Desea salir de la App?")
            .setPositiveButton("Sí") { _, _ ->
                // Si el usuario confirma, puedes llamar a super.onBackPressed()
                // para que se comporte como normalmente lo haría.
                super.onBackPressed()
                // Crear un Intent para ir a SecondActivity
                val intent = Intent(this, MainActivity::class.java)
                // Agregar banderas para limpiar la pila de actividades
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                // Iniciar la actividad con el Intent
                startActivity(intent)

            }
            .setNegativeButton("No", null)
            .create()

        dialog.show()
    }
    /*private fun PDFVisualizador(){
        // Nombre del archivo PDF
        val fileName = "sample_pdf.pdf"

        // Crear un nuevo documento PDF
        val pdfDocument = PdfDocument(PdfWriter(FileOutputStream(File(filesDir, fileName))))

        // Inicializar el documento iText
        val document = Document(pdfDocument)

        // Agregar contenido al documento
        document.add(Paragraph("¡Hola, este es un documento PDF generado desde Android!"))

        // Cerrar el documento
        document.close()

        // Mostrar un mensaje de éxito
        println("PDF creado correctamente en: ${filesDir.absolutePath}/$fileName")
    }*/
    private fun mostrarToast(mensaje: String) {
        // Obtener el contexto del fragmento (puede ser 'requireContext()' o 'context')
        // val context: Context = ContentProviderCompat.requireContext()

        // Crear y mostrar el Toast
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}