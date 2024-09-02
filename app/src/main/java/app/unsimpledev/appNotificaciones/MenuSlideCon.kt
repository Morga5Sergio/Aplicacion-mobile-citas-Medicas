package app.unsimpledev.appNotificaciones

import Usuario
import android.content.Intent
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import com.google.android.material.navigation.NavigationView
import app.unsimpledev.appNotificaciones.fragmentos.*
import app.unsimpledev.appNotificaciones.respuestasHttp.Doctor
import app.unsimpledev.appNotificaciones.utilidades.MySharedPreferences
class MenuSlideCon : AppCompatActivity() , NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawer: DrawerLayout
    private lateinit var toogle: ActionBarDrawerToggle
    private var id_persona: String? = null
    private var id_paciente: Int? = null
    private var pTipoPersona: String? = null
    private var usuario: Usuario? = null
    private var pDoctor: Doctor? = null
    private var nombreCompleto: String? = null
    //private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_slide_con)

        val toolbar:Toolbar = findViewById(R.id.toolbar_main)
        setSupportActionBar(toolbar)
        // Obtener el Intent que inició esta actividad
        val intent = intent

        // Obtener el objeto Usuario del Intent


        pTipoPersona = intent.getStringExtra("tipoUsuario")
        Log.i("AAAAAA", " ==> TipoPersona==>  " + pTipoPersona);

        if(pTipoPersona.equals("paciente")){
            usuario = intent.getParcelableExtra("claveUsu")
            Log.i("MorgaGaryS", " REcibe" +  usuario)
            nombreCompleto = usuario!!.nombre + " " + usuario!!.paterno + " " + usuario!!.materno
            val cedulaIdentidad = usuario!!.ci +" "
            val mySharedPreferences = MySharedPreferences(this)

            mySharedPreferences.saveString("nombreUsuario", nombreCompleto!!)
            mySharedPreferences.saveString("cedulaIdentidad", cedulaIdentidad)
            id_paciente = usuario!!.id_paciente;
            mySharedPreferences.saveInt("idPaciente", id_paciente!!)
        }else {
            pDoctor = intent.getParcelableExtra("pDoctor")
            /*val nombreCompleto = pDoctor!!.nombre + " " + pDoctor.paterno + " " + pDoctor.materno
            val cedulaIdentidad = pDoctor!!.ci +" "*/

        }

        drawer = findViewById(R.id.drawer_layout)

        toogle = ActionBarDrawerToggle(this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close)
        drawer.addDrawerListener(toogle)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        //navController = Navigation.findNavController(this, R.id.)

        val navigationView:NavigationView = findViewById(R.id.nav_view)
        val headerView = navigationView.getHeaderView(0)
        //val headerView = navigationView.inflateHeaderView(R.layout.nav_header_main)
        // Establecer el fragmento por defecto
        supportFragmentManager.beginTransaction()
            .replace(R.id.frameLayout,InicioFragment())
            .commit()


        // Nuevo
        val menu = navigationView.menu

        // headerView.context.R.id.nombre_pacient_id).text = "¡Hola, mundo!"
        val textViewHeaderTitle = headerView.findViewById<TextView>(R.id.nombre_pacient_id)
        textViewHeaderTitle.setText(nombreCompleto)
        if(pTipoPersona.equals("paciente")){
            menu.findItem(R.id.home)?.isVisible = true
            menu.findItem(R.id.update_datos)?.isVisible = true
            menu.findItem(R.id.cita_medica)?.isVisible = true
            menu.findItem(R.id.seguimientoPagos)?.isVisible = true
            menu.findItem(R.id.historyDental)?.isVisible = true
            // TODO DOCTOR
            menu.findItem(R.id.listaPacientes)?.isVisible = false
            menu.findItem(R.id.historialPago)?.isVisible = false
            menu.findItem(R.id.registroCitas)?.isVisible = false
            menu.findItem(R.id.registerHistoryPaciente)?.isVisible = false
            menu.findItem(R.id.registroPago)?.isVisible = false
            menu.findItem(R.id.enviarNotificacion)?.isVisible = false
        }else {
            // TODO DOCTOR
            menu.findItem(R.id.listaPacientes)?.isVisible = true
            menu.findItem(R.id.historialPago)?.isVisible = false
            menu.findItem(R.id.registroCitas)?.isVisible = true
            menu.findItem(R.id.registerHistoryPaciente)?.isVisible = true
            menu.findItem(R.id.registroPago)?.isVisible = true
            menu.findItem(R.id.enviarNotificacion)?.isVisible = true

            menu.findItem(R.id.home)?.isVisible = false
            menu.findItem(R.id.update_datos)?.isVisible = false
            menu.findItem(R.id.cita_medica)?.isVisible = false
            menu.findItem(R.id.seguimientoPagos)?.isVisible = false
            menu.findItem(R.id.historyDental)?.isVisible = false
        }

        navigationView.setNavigationItemSelectedListener{
            when(it.itemId){
                R.id.home -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosActu", usuario)
                    replaceFragment(InicioFragment(), it.title.toString(), bundle)
                }
                R.id.update_datos ->  {
                    //val args = bundleOf("usuario" to usuario)
                    val bundle = Bundle()
                    bundle.putParcelable("DatosActu", usuario)
                  /*  val navController = Navigation.findNavController(this, R.id.nav_host_fragment)
                    val action = HomeFragmentDirections.actionUpdateFragment(usuario)*/
                    // findNavController().navigate(R.id.updateFragment, args)
                    replaceFragment(UpdateFragment(), it.title.toString(), bundle)
                }
                R.id.cita_medica -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosActu", usuario)
                    /*val bundle = Bundle()
                    bundle.putParcelable("DatosActu", usuario)*/
                    //replaceFragment(CitaMedicaFragment(), it.title.toString(), bundle)
                    replaceFragment(CitaMedicaFragment(), it.title.toString(), bundle)
                }
                R.id.seguimientoPagos -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosActu", usuario)
                    replaceFragment(SeguimientoPagosFragment(), it.title.toString(), bundle)
                }
                R.id.historyDental -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosActu", usuario)
                    Log.i("DatosFragment", " PruebaSSSS")
                    replaceFragment(HistorialMedicoFragment(), it.title.toString(), bundle)
                }
                /** ROL DOCTOR */
                R.id.listaPacientes -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosDoctor", pDoctor)
                    replaceFragment(ListaPacientesFragment(), it.title.toString(), bundle)
                }
                R.id.historialPago -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosDoctor", pDoctor)
                    replaceFragment(PagoDentalFragment(), it.title.toString(), bundle)
                }
                /**  Adicionar paciente Fragment */
                R.id.registroCitas -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosDoctor", pDoctor)
                    replaceFragment(AdicionarPacienteFragment(), it.title.toString(), bundle)
                }
                R.id.registerHistoryPaciente -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosDoctor", pDoctor)
                    replaceFragment(ListaCitasMedicasDoctorFragment(), it.title.toString(), bundle)
                }
                R.id.registroPago -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosDoctor", pDoctor)
                    replaceFragment(RegistroPagoFragment(), it.title.toString(), bundle)
                }
                R.id.enviarNotificacion -> {
                    val bundle = Bundle()
                    bundle.putParcelable("DatosDoctor", pDoctor)
                    replaceFragment(EnvioNotificacionFragment(), it.title.toString(), bundle)
                }
                R.id.closeApp -> cerraSesion()


            }
            it.isChecked = true
            drawer.closeDrawers()
            true
        }
    }

    private fun cerraSesion(){
        // Toast.makeText(this, "Se va a cerrar la sesión ", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
    override fun onBackPressed() {
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
    private fun replaceFragment(fragment: Fragment, title:String, arguments: Bundle){
        // Pasar los argumentos al fragmento
        fragment.arguments = arguments
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.frameLayout,fragment)
        fragmentTransaction.commit()
    }
    private fun replaceFragmentSin(fragment: Fragment, title:String){
        // Pasar los argumentos al fragmento
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.frameLayout,fragment)
        fragmentTransaction.commit()
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {

        when(item.itemId){
            R.id.closeApp -> Toast.makeText(this, "Item 1", Toast.LENGTH_SHORT).show()
            R.id.update_datos ->  {

            }
        }

        drawer.closeDrawer(GravityCompat.START);
        return true
    }

    override fun onPostCreate(savedInstanceState: Bundle?){
        super.onPostCreate(savedInstanceState)
        toogle.syncState()
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
         super.onConfigurationChanged(newConfig)
         toogle.onConfigurationChanged(newConfig)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if(toogle.onOptionsItemSelected(item)){
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}