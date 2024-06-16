package app.unsimpledev.appNotificaciones.utilidades

import java.text.SimpleDateFormat
import java.util.Date

class GlobalVariables {
    companion object {
        // http://192.168.1.211/     ===> Wifi
        // http://192.168.1.211/       ===> Ethernet
        // http://192.168.1.211
        // http://192.168.43.101/  pao

        // 192.168.1.211
        // WIFI ====> 192.168.43.121/
        // WIFI ====> 192.168.1.211/
        // 192.168.1.211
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
        var UriListaPacientesDoctor: String = "http://192.168.1.211/BackProyectoDental/listaPacientesDoctor.php"
        var UriListaEspecialidadesIdDoctor: String = "http://192.168.1.211/BackProyectoDental/listaEspecialidadesIdDoctor.php"
        var UriSeleccionarSiHayPago: String = "http://192.168.1.211/BackProyectoDental/seleccionarSiHayPago.php"
        var UriListaPagoPaciente: String = "http://192.168.1.211/BackProyectoDental/ListaPagoPaciente.php"
        var UriAdicionarFechaPago: String = "http://192.168.1.211/BackProyectoDental/adicionarFechaPago.php"
        var UriAdicionarFechaPagoCuota: String = "http://192.168.1.211/BackProyectoDental/adicionarFechaPagoCuota.php"
        var UriListaDoctor: String = "http://192.168.1.211/BackProyectoDental/listarDoctor.php"
    }

    fun obtenerFechaActual(): String {
        val formato = SimpleDateFormat("dd/MM/yyyy")
        val fecha = Date()
        return formato.format(fecha)
    }
}