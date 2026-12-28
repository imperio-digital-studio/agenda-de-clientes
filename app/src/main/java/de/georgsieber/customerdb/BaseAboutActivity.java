package de.georgsieber.customerdb;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.widget.Toolbar;

import de.georgsieber.customerdb.tools.Material3AppCompatActivity;

// Tela Sobre da Agenda de Clientes (Imperio Digital): logo do estudio,
// doacao com QR Code, creditos GPL-3.0 e privacidade LGPD. Sem compras.
public class BaseAboutActivity extends Material3AppCompatActivity {

    SharedPreferences mSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);
        mSettings = getSharedPreferences(MainActivity.PREFS_NAME, 0);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        try {
            PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            ((TextView) findViewById(R.id.textViewVersion)).setText(
                    String.format(getResources().getString(R.string.version), pInfo.versionName));
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        ImageView qr = findViewById(R.id.imageViewDonateQr);
        qr.setImageBitmap(DonateDialog.qrBitmap(DonateDialog.DONATE_URL, 640));
        findViewById(R.id.buttonDonate).setOnClickListener(v -> openBrowser(DonateDialog.DONATE_URL));
        findViewById(R.id.buttonRepo).setOnClickListener(v -> openBrowser(getString(R.string.repo_link)));
        findViewById(R.id.buttonStore).setOnClickListener(v -> openBrowser(getString(R.string.help_website)));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_about, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) { finish(); return true; }
        if (item.getItemId() == R.id.action_settings_help) { openBrowser(getString(R.string.help_website)); return true; }
        return super.onOptionsItemSelected(item);
    }

    void openBrowser(String url) {
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); } catch (Exception ignored) {}
    }
}
