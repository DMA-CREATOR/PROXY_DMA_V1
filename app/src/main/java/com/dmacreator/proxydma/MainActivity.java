package com.dmacreator.proxydma;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(12,12,12));

        TextView title = new TextView(this);
        title.setText("PROXY DMA V1");
        title.setTextColor(Color.RED);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("PANEL DE CONFIGURACION");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(16);

        Button config = new Button(this);
        config.setText("CONFIGURACION PROXY");

        Button diagnostic = new Button(this);
        diagnostic.setText("DIAGNOSTICO DE CONEXION");

        TextView status = new TextView(this);
        status.setTextColor(Color.GREEN);
        status.setText("Aplicacion iniciada correctamente");

        config.setOnClickListener(v ->
            status.setText("Configura tu conexion proxy"));

        diagnostic.setOnClickListener(v ->
            status.setText("Diagnostico preparado"));

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(config);
        layout.addView(diagnostic);
        layout.addView(status);

        setContentView(layout);
    }
}
