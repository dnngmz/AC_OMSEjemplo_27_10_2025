package com.example.osmejemplo;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

public class FormFragment extends Fragment {

    private EditText etNombre, etLat, etLon;
    private Button btnAgregar;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_form, container, false);

        etNombre = view.findViewById(R.id.etNombre);
        etLat = view.findViewById(R.id.etLatitud);
        etLon = view.findViewById(R.id.etLongitud);
        btnAgregar = view.findViewById(R.id.btnAgregar);

        btnAgregar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String sLat = etLat.getText().toString().trim();
            String sLon = etLon.getText().toString().trim();

            if (nombre.isEmpty() || sLat.isEmpty() || sLon.isEmpty()) return;

            double lat = Double.parseDouble(sLat);
            double lon = Double.parseDouble(sLon);

            MainActivity mainActivity = (MainActivity) getActivity();
            if (mainActivity != null) {
                mainActivity.agregarMarcadorDesdeFormulario(nombre, lat, lon);
            }
        });

        return view;
    }
}