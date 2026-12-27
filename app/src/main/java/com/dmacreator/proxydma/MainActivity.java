package com.dmacreator.proxydma;


import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.pm.PackageManager;
import android.content.Intent;
import rikka.shizuku.Shizuku;

public class MainActivity extends Activity {

    private TextView status;
    private static final int REQUEST_CODE = 1001;

    private final Shizuku.OnRequestPermissionResultListener permissionListener =
        (requestCode, grantResult) -> {
            if (requestCode == REQUEST_CODE) {
                status.setText(grantResult == PackageManager.PERMISSION_GRANTED
                    ? "CONECTADO CORRECTAMENTE"
                    : "PERMISO DENEGADO");
            }
        };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(30, 30, 30, 30);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(12, 20, 40));

        TextView title = new TextView(this);
        title.setText("PROXY DMA V1");
        title.setTextColor(Color.CYAN);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setTextColor(Color.WHITE);
        status.setTextSize(17);
        status.setGravity(Gravity.CENTER);
        status.setText("SHIZUKU DESCONECTADO");

        layout.addView(title);
        layout.addView(status);

        addSwitch(layout, "ESP LINE - DEMO");
        addSwitch(layout, "AIMBOT HEAD - PRÁCTICA");
        addSwitch(layout, "ESTIRAR PANTALLA - DEMO");

        Button inject = new Button(this);
        inject.setText("INJECTAR");
        layout.addView(inject);

        inject.setOnClickListener(v -> {
            if (!Shizuku.pingBinder()) {
                status.setText("ABRE SHIZUKU Y ACTIVA EL SERVICIO");
            } else if (Shizuku.checkSelfPermission()
                    == PackageManager.PERMISSION_GRANTED) {
                status.setText("CONECTADO CORRECTAMENTE");
            } else {
                Shizuku.requestPermission(REQUEST_CODE);
            }
        });

        addGameButton(layout, "INICIAR FREE FIRE",
            "com.dts.freefireth");

        addGameButton(layout, "INICIAR FREE FIRE MAX",
            "com.dts.freefiremax");

        setContentView(layout);

        Shizuku.addRequestPermissionResultListener(permissionListener);
    }

    private void addSwitch(LinearLayout layout, String name) {
        Switch sw = new Switch(this);
        sw.setText(name);
        sw.setTextColor(Color.WHITE);
        sw.setTextSize(17);
        sw.setPadding(10, 20, 10, 20);
        layout.addView(sw);
    }

    private void addGameButton(LinearLayout layout,
            String name, String packageName) {
        Button button = new Button(this);
        button.setText(name);
        layout.addView(button);

        button.setOnClickListener(v -> {
            Intent intent = getPackageManager()
                .getLaunchIntentForPackage(packageName);

            if (intent != null) {
                startActivity(intent);
            } else {
                Toast.makeText(this,
                    "Juego no instalado",
                    Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        Shizuku.removeRequestPermissionResultListener(permissionListener);
        super.onDestroy();
    }
}

