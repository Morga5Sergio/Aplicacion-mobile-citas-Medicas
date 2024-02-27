package net.simplifiedcoding.mlkitsample.actividades

import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import android.text.TextPaint
import android.util.Log
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import net.simplifiedcoding.mlkitsample.PdfVista
import net.simplifiedcoding.mlkitsample.databinding.ActivityFichaBinding
import net.simplifiedcoding.mlkitsample.utilidades.MySharedPreferences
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



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFichaBinding.inflate(layoutInflater)
        setContentView(binding.root)


        if(checkPermission()){
            Toast.makeText(this, "Permiso Denegado sdafsd", Toast.LENGTH_SHORT).show()
        } else {
            requestPermissions();
        }

        pNombreMedico = intent.getStringExtra("nombreMedico");
        val pDia = intent.getIntExtra("dia", 0);
        pHorario = intent.getStringExtra("horario");

        val mySharedPreferences = MySharedPreferences(context = this)

        pNombreUsuario = mySharedPreferences.getString("nombreUsuario", "Paola Quispe")
        cedulaIdentidad = mySharedPreferences.getString("cedulaIdentidad", "11111111")
        pNombreEspecialidad = mySharedPreferences.getString("nombre_especialidad", "Especialida CLinica")
        Log.i("ValorDeSharedPreference" , " username ==> " + pNombreUsuario + " ==> NombreEspecialidad " + pNombreEspecialidad);
        Log.i("Datos ", " ==>pNombreMedico  " + pNombreMedico + " pDia " + pDia + " phorario " + pHorario );

        pFechaActual = obtenerFechaActual()

        binding.botonDescargaPdf.setOnClickListener{
            mostrarToast("La descarga del PDF se hizo correctamente")
            generarPDF()
        }
        SeteoDeDatos()

    }
    fun SeteoDeDatos(){
        binding.txtFechaActual.setText(pFechaActual)
        binding.txtNombreDoctor.setText("Doctor: " + pNombreMedico)
        binding.txtEspecialidad.setText("Especialidad: "+ pNombreEspecialidad)
        binding.txtHorario.setText(pHorario)
        binding.txtCedula.setText("Cedula: " + cedulaIdentidad)
        binding.txtAfiliado.setText("Paciente: " +pNombreUsuario)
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


       /* val titulo = TextPaint()
        val descripcion = TextPaint()

        val paginaInfo = PdfDocument.PageInfo.Builder(816, 1854, 1).create()
        val pagina1 = pdfDocument.startPage(paginaInfo)

        val canvas = pagina1.canvas

        titulo.typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD )
        titulo.textSize = 20f
        canvas.drawText("sdfsdfdsfsdfsdfdf", 10f, 150f, titulo)

        descripcion.typeface = Typeface.defaultFromStyle(Typeface.NORMAL)
        descripcion.textSize = 14f
        canvas.drawText("Loremfsdfdsfdsf sdfsdfsdf sdfsdfsdfsd sdfsdfsdfds", 10f, 150f, titulo)
*/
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