// Socket handler

package bo.gob.sin.mobile.administraciontributaria.ui.activity.menu
import android.util.Log
import io.socket.client.IO
import io.socket.client.Manager
import io.socket.client.Socket
import io.socket.emitter.Emitter
import java.net.URISyntaxException


object SocketHandler {

    lateinit var mSocket: Socket

    @Synchronized
    fun setSocket() {
        Log.i("GaryMoRGA", " Establece la conexion")
        inicializarSocket()
    }

    fun inicializarSocket() {
        if (!::mSocket.isInitialized) {
            Log.i("AAAA==>", "Entra verada" )
            // val serverUrl = "http://192.168.1.211:39568"
            //val serverUrl = "http://192.168.125.121:39568/"
            val serverUrl = "http://192.168.1.210:39568/"
            //val serverUrl = "http://192.168.24.122:39568/"
            val opts = IO.Options()
            opts.forceNew = true
            try {
                mSocket = IO.socket(serverUrl,opts)
                mSocket.on(Socket.EVENT_CONNECT, onConnect)
                Log.i("GaryMoRGA", " Conexion Establecida")
                mSocket.on(Socket.EVENT_DISCONNECT, onDisconnect)
                mSocket.on(Socket.EVENT_CONNECT_ERROR, onConnectError)
            }catch (e: URISyntaxException){
                e.printStackTrace()
            }
        }else{
            Log.i("AAAA==>", "Entra gfalso" )
            Log.i("AAAA==>", "mSocket.connect() "  + mSocket.connect() )
            Log.i("AAAA==>", "mSocket.isActive "  + mSocket.isActive )
        }
    }
    // Define event listeners
    private val onConnect = Emitter.Listener {
        // Handle successful connection
    }

    private val onDisconnect = Emitter.Listener {
        // Handle disconnection
    }

    private val onConnectError = Emitter.Listener {
        // Handle connection error (including CORS errors)
        val exception = it[0] as Exception
        if (exception is Manager) {
            val errorMessage = exception.toString()
            // Handle the CORS-related error here
        }
    }

    private val onConnectTimeout = Emitter.Listener {
        // Handle connection timeout
    }
    @Synchronized
    fun getSocket(): Socket {
        return mSocket
    }

    @Synchronized
    fun establishConnection() {
        mSocket.connect()
    }

    @Synchronized
    fun closeConnection() {
        mSocket.disconnect()
    }
}