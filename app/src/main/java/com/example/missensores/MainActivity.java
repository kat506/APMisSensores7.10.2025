package com.example.missensores;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView lvMilist;
    private SensorManager gestorSensores;
    private Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        lvMilist = findViewById(R.id.lvMilist);
        button = findViewById(R.id.button);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        cargarSensores();
    }
    private void cargarSensores(){
        List<Sensor> lista = gestorSensores.getSensorList(Sensor.TYPE_ALL);
        List<String> nombresSensores = new ArrayList<>();

        for(Sensor sensor : lista){
            nombresSensores.add(sensor.getName());
        }

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                nombresSensores
        );

        lvMilist.setAdapter(adaptador);
    }
}