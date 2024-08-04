package app.unsimpledev.appNotificaciones.respuestasHttp;

import java.io.Serializable;

public class GuardadoPagoSeguimientoResponse implements Serializable {
    public boolean transaccion;
    public String mensaje;


    public GuardadoPagoSeguimientoResponse() {

    }

    public GuardadoPagoSeguimientoResponse(boolean transaccion, String mensaje) {
        this.transaccion = transaccion;
        this.mensaje = mensaje;
    }

    public boolean isTransaccion() {
        return transaccion;
    }

    public void setTransaccion(boolean transaccion) {
        this.transaccion = transaccion;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public String toString() {
        return "GuardadoPagoSeguimientoResponse{" +
                "transaccion=" + transaccion +
                ", mensaje='" + mensaje + '\'' +
                '}';
    }
}
