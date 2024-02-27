package net.simplifiedcoding.mlkitsample

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import net.simplifiedcoding.mlkitsample.databinding.ActivityPdfVistaBinding
import java.io.File

class PdfVista : AppCompatActivity() {

    private lateinit var binding: ActivityPdfVistaBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding =  ActivityPdfVistaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val file = File(Environment.getExternalStorageDirectory(), "Archivo.pdf")
        binding.vistaPdf.fromFile(file)
        binding.vistaPdf.isZoomEnabled = true
        binding.vistaPdf.show()
    }
}