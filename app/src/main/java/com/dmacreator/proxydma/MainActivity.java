package com.dmacreator.proxydma;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.pm.PackageManager;
import rikka.shizuku.Shizuku;

public class MainActivity extends Activity {

    private TextView status;
    private static final int REQUEST_CODE = 1001;

    private final Shizuku.OnRequestPermissionResultListener permissionListener =
        (requestCode, grantResult) -> {
            if (requestCode == REQUEST_CODE) {
                status.setText(grantResult == PackageManager.PERMISSION_GRANTED
                    ? "SHIZUKU AUTORIZADO"
                    : "PERMISO DENEGADO");
            }
        };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(12, 12, 22));

        TextView title = new TextView(this);
        title.setText("PROXY DMA V1");
        title.setTextColor(Color.CYAN);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setTextColor(Color.WHITE);
        status.setTextSize(17);
        status.setText("COMPROBANDO SHIZUKU...");

        Button connect = new Button(this);
        connect.setText("CONECTAR SHIZUKU");

        Button diagnostic = new Button(this);
        diagnostic.setText("DIAGNOSTICO");

        connect.setOnClickListener(v -> {
            if (!Shizuku.pingBinder()) {
                status.setText("ABRE SHIZUKU Y ACTIVA EL SERVICIO");
            } else if (Shizuku.checkSelfPermission()
                    == PackageManager.PERMISSION_GRANTED) {
                status.setText("SHIZUKU AUTORIZADO");
            } else {
                Shizuku.requestPermission(REQUEST_CODE);
            }
        });

        diagnostic.setOnClickListener(v -> {
            status.setText(Shizuku.pingBinder()
                ? "BINDER SHIZUKU CONECTADO"
                : "SHIZUKU NO ESTA CONECTADO");
        });

        layout.addView(title);
        layout.addView(status);
        layout.addView(connect);
        layout.addView(diagnostic);

        setContentView(layout);

        Shizuku.addRequestPermissionResultListener(permissionListener);

        Shizuku.addBinderReceivedListenerSticky(() ->
            status.setText("SHIZUKU CONECTADO"));
    }

    @Override
    protected void onDestroy() {
        Shizuku.removeRequestPermissionResultListener(permissionListener);
        super.onDestroy();
    }
}
