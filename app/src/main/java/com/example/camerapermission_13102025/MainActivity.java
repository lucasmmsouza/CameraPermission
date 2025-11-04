package com.example.camerapermission_13102025;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private static final int CODIGO_SOLICITACAO = 1;
    private Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        button = findViewById(R.id.buttonCamera);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                solicitarPermissao();
            }
        });
    }

    private void solicitarPermissao() {
        List<String> permissoesNecessarias = new ArrayList<>();
        permissoesNecessarias.add(Manifest.permission.CAMERA);

        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
            permissoesNecessarias.add(Manifest.permission.WRITE_EXTERNAL_STORAGE);
        }

        List<String> permissoesParaSolicitar = new ArrayList<>();

        for (String permissao : permissoesNecessarias) {
            int temPermissao = ContextCompat.checkSelfPermission(this, permissao);
            if (temPermissao != PackageManager.PERMISSION_GRANTED) {
                permissoesParaSolicitar.add(permissao);
            }
        }

        if (!permissoesParaSolicitar.isEmpty()) {
            String[] arrayDePermissoes = permissoesParaSolicitar.toArray(new String[0]);
            ActivityCompat.requestPermissions(this, arrayDePermissoes, CODIGO_SOLICITACAO);
        } else {
            chamarActivity();
        }
    }

    private void chamarActivity() {
        Intent i = new Intent(this, SegundaActivity.class);
        startActivity(i);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CODIGO_SOLICITACAO) {
            boolean todasPermissoesConcedidas = true;

            if (grantResults.length > 0) {
                for (int resultado : grantResults) {
                    if (resultado != PackageManager.PERMISSION_GRANTED) {
                        todasPermissoesConcedidas = false;
                        break;
                    }
                }
            } else {
                todasPermissoesConcedidas = false;
            }


            if (todasPermissoesConcedidas) {
                chamarActivity();
            } else {
                PermissaoDialogFragment dialog = new PermissaoDialogFragment();
                dialog.show(getSupportFragmentManager(), "dialog");
            }
        }
    }
}