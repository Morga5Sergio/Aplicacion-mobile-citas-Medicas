package app.unsimpledev.appNotificaciones.dialogo;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.Calendar;
import app.unsimpledev.appNotificaciones.R;
import app.unsimpledev.appNotificaciones.respuestasHttp.GuardadoPagoSeguimientoResponse;
import app.unsimpledev.appNotificaciones.utilidades.GlobalVariables;
import com.google.gson.Gson;

public class DialogoGrabarSeguimiento extends DialogFragment implements TextWatcher {

    private OnClickAceptar onClickListenerDialogo;
    private Button btn_aceptar;
    private Button btn_cancelar;
    private EditText dFecha, dDescripcion;
    private Integer vIdCitaMedica;
    private Integer vIdPaciente;
    private Integer vIdDoctor;
    private RequestQueue requestQueue;

    //private EditText VEditText
    @SuppressLint("ValidFragment")
    public DialogoGrabarSeguimiento(Integer vIdCitaMedica,Integer vIdPaciente, Integer vIdDoctor,
                                    OnClickAceptar onClickAceptar) {

        this.vIdCitaMedica = vIdCitaMedica;
        this.vIdPaciente = vIdPaciente;
        this.vIdDoctor = vIdDoctor;
        this.onClickListenerDialogo = onClickAceptar;
    }
    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return createDialogoGeneral();
    }

    public AlertDialog createDialogoGeneral() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        LayoutInflater inflater = getActivity().getLayoutInflater();
        View mView = inflater.inflate(R.layout.custom_dialogo_seguimiento, null);
        setCancelable(false);
        builder.setView(mView);
        dFecha = (EditText)  mView.findViewById(R.id.edt_Fecha);
        dDescripcion = (EditText) mView.findViewById(R.id.txt_descripcion);
        btn_aceptar = (Button) mView.findViewById(R.id.btn_aceptar);
        btn_cancelar = (Button) mView.findViewById(R.id.btn_cancelar);

        requestQueue = Volley.newRequestQueue(getActivity());
        dFecha.setOnClickListener(v ->{
            showDatePickerDialog();
        });

        btn_aceptar.setOnClickListener(v -> {

            String url = GlobalVariables.UriSeguimientoCitaMedic;
            JSONObject jsonHistorialCita = new JSONObject();
            try {
                jsonHistorialCita.put("id_cita_medico", vIdCitaMedica);
                jsonHistorialCita.put("id_paciente", vIdPaciente);
                jsonHistorialCita.put("id_doctor", vIdDoctor);
                jsonHistorialCita.put("descripcion", dDescripcion.getText().toString());
                jsonHistorialCita.put("fecha", dFecha.getText().toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }

            // Supongamos que jsonHistorialCita se ha llenado con los datos necesarios

            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                    Request.Method.POST, GlobalVariables.UriAnadirSeguimiento, jsonHistorialCita,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            Gson gson = new Gson();
                            GuardadoPagoSeguimientoResponse guardadoResponse = new GuardadoPagoSeguimientoResponse();
                            guardadoResponse  = gson.fromJson(response.toString(), GuardadoPagoSeguimientoResponse.class);

                            if(guardadoResponse.transaccion){
                                onClickListenerDialogo.onClick(guardadoResponse.transaccion);
                                dismiss();
                            }
                            Log.i("GaryMorgaLiuca", " respuesta del pago " + response);
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            System.out.println("Error: " + error.getMessage());
                        }
                    }
            );

            requestQueue.add(jsonObjectRequest);

        });
        btn_cancelar.setOnClickListener(v -> {
            //this.onClickListenerDialogo.onClick(false,0,false,vNit, "Usted cancelo la solicitud", 0);
            this.onClickListenerDialogo.onClick(false);
            dismiss();
        });
        return builder.create();
    }


    private void showDatePickerDialog() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(),
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String selectedDate = dayOfMonth + "/" + (monthOfYear + 1) + "/" + year; // +1 porque los meses comienzan en 0
                        dFecha.setText(selectedDate); // Asegúrate de tener un campo dFecha en tu clase
                    }
                },
                year, month, day
        );

        datePickerDialog.show();
    }

    public interface OnClickAceptar{
        void onClick(boolean transaccion);
        //void onClick(boolean transaccion,int modalidadId,boolean modalidad, String nit, String mensajeRespuesta, int SeqSistemaContribuyente);
    }

    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void afterTextChanged(Editable editable) {

    }
}
