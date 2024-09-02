package app.unsimpledev.appNotificaciones.adaptadores.spiner;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

import app.unsimpledev.appNotificaciones.R;
import app.unsimpledev.appNotificaciones.adaptadores.dtoSpinner.TipoUsuarioDto;

public class TipoUsuarioAdapter extends ArrayAdapter<TipoUsuarioDto> {
    private List<TipoUsuarioDto> tipoBeneficiarioDtos;
    public TipoUsuarioAdapter(@NonNull Context context, List<TipoUsuarioDto> objetoDepartamentoDto) {
        super(context, 0,objetoDepartamentoDto);
        tipoBeneficiarioDtos = new ArrayList<>(objetoDepartamentoDto);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if(convertView == null){
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_tipo_registro,parent, false);
        }
        TextView txtDescripcionAutoCompletado = convertView.findViewById(R.id.txt_tipo_registro);

        TipoUsuarioDto clasificadorDtoItem = getItem(position);
        if (clasificadorDtoItem != null){
            txtDescripcionAutoCompletado.setText(clasificadorDtoItem.getDescripcionUsuario());
        }

        return convertView;
    }



    @NonNull
    @Override
    public Filter getFilter() {
        return clasificadorFilter;
    }

    private Filter clasificadorFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            FilterResults results = new FilterResults();
            List<TipoUsuarioDto> vSugerencia = new ArrayList<>();

            if(constraint == null || constraint.length() == 0){
                vSugerencia.addAll(tipoBeneficiarioDtos);
            }else {
                String filtro = constraint.toString().toLowerCase().trim();
                for(TipoUsuarioDto item : tipoBeneficiarioDtos){
                    if(item.getDescripcionUsuario().toLowerCase().contains(filtro)){
                        vSugerencia.add(item);
                    }
                }
            }
            results.values = vSugerencia;
            results.count = vSugerencia.size();
            return null;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            if (results!=null)
                notifyDataSetInvalidated();
            else {
                //planetList = (List&lt;Planet&gt;) results.values;
                notifyDataSetChanged();
            }
        /*    clear();
            addAll((List) results.values);
            notifyDataSetChanged();*/
        }

        @Override
        public CharSequence convertResultToString(Object resultValue) {
            return ((TipoUsuarioDto) resultValue).getDescripcionUsuario();
        }
    };
}