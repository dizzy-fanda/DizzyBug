// Language: Java | File: TargetConfigActivity.java | Target: Android API 24+ (Java 8)
package com.faryzzs.multifungsi;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class TargetConfigActivity extends Activity {

    private EditText etNomorTarget;
    private Spinner spModeProfil;
    private Button btnJalankanProfil;
    private TextView tvStatusLog;

    private static final String[] DAFTAR_MODE = new String[]{
            "Profil Uji Payload Kosong",
            "Profil Uji Metadata Header",
            "Profil Uji Antrean Lokal"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_target_config);

        etNomorTarget = findViewById(R.id.et_nomor_target);
        spModeProfil = findViewById(R.id.sp_mode_profil);
        btnJalankanProfil = findViewById(R.id.btn_jalankan_profil);
        tvStatusLog = findViewById(R.id.tv_status_log);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                DAFTAR_MODE
        );
        spModeProfil.setAdapter(adapter);

        btnJalankanProfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prosesValidasiTarget();
            }
        });
    }

    private void prosesValidasiTarget() {
        String rawInput = etNomorTarget.getText().toString().trim();
        String nomorBersih = normalisasiNomor(rawInput);

        if (nomorBersih.length() < 8 || nomorBersih.length() > 15) {
            Toast.makeText(this, "Format nomor tidak valid (8-15 digit).", Toast.LENGTH_SHORT).show();
            return;
        }

        String modeTerpilih = (String) spModeProfil.getSelectedItem();
        tvStatusLog.setText("Target: +" + nomorBersih + " | Mode: " + modeTerpilih);
        Toast.makeText(this, "Konfigurasi siap untuk +" + nomorBersih, Toast.LENGTH_SHORT).show();
    }

    private String normalisasiNomor(String input) {
        if (input == null) return "";
        return input.replaceAll("[^0-9]", "");
    }
}
