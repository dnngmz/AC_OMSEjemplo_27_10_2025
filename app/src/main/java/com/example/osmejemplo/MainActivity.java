package com.example.osmejemplo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;

import org.osmdroid.config.Configuration;

public class MainActivity extends AppCompatActivity {

    private MapFragment mapFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Context ctx = getApplicationContext();

        // Configuración correcta de osmdroid
        Configuration.getInstance().load(ctx,
                androidx.preference.PreferenceManager.getDefaultSharedPreferences(ctx));
        Configuration.getInstance().setUserAgentValue(ctx.getPackageName());

        setContentView(R.layout.activity_main);

        mapFragment = (MapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.fragment_map);
    }

    public void agregarMarcadorDesdeFormulario(String nombre, double lat, double lon) {
        if (mapFragment != null && mapFragment.isReady()) {
            mapFragment.agregarMarcador(nombre, lat, lon);
        } else {
            Log.e("MainActivity", "El mapa no está listo aún.");
        }
    }
}