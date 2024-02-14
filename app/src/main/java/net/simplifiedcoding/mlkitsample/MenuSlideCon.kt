package net.simplifiedcoding.mlkitsample

import Usuario
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.Gravity
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.widget.Toolbar
import androidx.core.os.bundleOf
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
//import androidx.navigation.NavController
import com.google.android.material.navigation.NavigationView
import net.simplifiedcoding.mlkitsample.fragmentos.*

class MenuSlideCon : AppCompatActivity() , NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawer: DrawerLayout
    private lateinit var toogle: ActionBarDrawerToggle
    private var id_persona: String? = null
    //private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_slide_con)

        val toolbar:Toolbar = findViewById(R.id.toolbar_main)
        setSupportActionBar(toolbar)
        // Obtener el Intent que inició esta actividad
        val intent = intent

        // Obtener el objeto Usuario del Intent
        val usuario: Usuario? = intent.getParcelableExtra("claveUsu")
        Log.i("MorgaGaryS", " REcibe" +  usuario)
        id_persona = usuario!!.id_persona;
        drawer = findViewById(R.id.drawer_layout)

        toogle = ActionBarDrawerToggle(this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close)
        drawer.addDrawerListener(toogle)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        //navController = Navigation.findNavController(this, R.id.)

        val navigationView:NavigationView = findViewById(R.id.nav_view)
        // Establecer el fragmento por defecto
        supportFragmentManager.beginTransaction()
            .replace(R.id.frameLayout,InicioFragment())
            .commit()

        // navigationView.setNavigationItemSelectedListener(this)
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
                    replaceFragment(HistorialMedicoFragment(), it.title.toString(), bundle)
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