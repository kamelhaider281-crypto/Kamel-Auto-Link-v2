package com.kamel.autolink;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnMapsGo = findViewById(R.id.btnMapsGo);
        Button btnYouTube = findViewById(R.id.btnYouTube);
        Button btnMusic = findViewById(R.id.btnMusic);
        Button btnAndroidAuto = findViewById(R.id.btnAndroidAuto);
        Button btnSettings = findViewById(R.id.btnSettings);

        btnMapsGo.setOnClickListener(v ->
                openApp("com.google.android.apps.mapslite", "Google Maps Go"));

        btnYouTube.setOnClickListener(v ->
                openApp("com.google.android.youtube", "YouTube"));

        btnMusic.setOnClickListener(v ->
                openApp("com.google.android.apps.youtube.music", "YouTube Music"));

        btnAndroidAuto.setOnClickListener(v ->
                openApp("com.google.android.projection.gearhead", "Android Auto"));

        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(Settings.ACTION_SETTINGS)));
    }

    private void openApp(String packageName, String appName) {
        Intent launchIntent = getPackageManager().getLaunchIntentForPackage(packageName);
        if (launchIntent != null) {
            startActivity(launchIntent);
        } else {
            Toast.makeText(this,
                    "تطبيق " + appName + " غير مثبت على هذه الشاشة",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
