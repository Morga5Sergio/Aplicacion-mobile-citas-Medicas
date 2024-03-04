package app.unsimpledev.appNotificaciones.utilidades

import java.text.SimpleDateFormat
import java.util.Date

class GlobalVariables {
    companion object {
        var UriConsultaRegistroLogin: String = "http://192.168.1.211/BackProyectoDental/consultaUsuarioRegistrado.php"
        var UriConsultaRegistroDoctor: String = "http://192.168.1.211/BackProyectoDental/consultaUsuarioDoctor.php"
        var UriListaPacientes: String = "http://192.168.1.211/BackProyectoDental/listaPacientes.php"
        var UriActualizarDatosPersonales: String = "http://192.168.1.211/BackProyectoDental/actualizarDatosPersonales.php"
        var UriActualizarNroFicha: String = "http://192.168.1.211/BackProyectoDental/actualizarFicha.php"
        var UriGuardarFichaMedica: String = "http://192.168.1.211/BackProyectoDental/guardarCitaMedica.php"
        var UriAdicionarDatosPersonales: String = "http://192.168.1.211/BackProyectoDental/anadirPaciente.php"
        var UriConsultarDatosPersonales: String = "http://192.168.1.211/BackProyectoDental/consultarDatosPersonales.php"
        var UriListarEspecialidades: String = "http://192.168.1.211/BackProyectoDental/listaEspecialidades.php"
        var UriDoctorHorarioEspecialidad: String = "http://192.168.1.211/BackProyectoDental/especialidadDoctorHorarioOri.php"
    }
    fun obtenerFechaActual(): String {
        val formato = SimpleDateFormat("dd/MM/yyyy")
        val fecha = Date()
        return formato.format(fecha)
    }

}