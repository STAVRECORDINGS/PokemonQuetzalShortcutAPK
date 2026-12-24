package com.local.quetzalshortcut;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.StrictMode;
import java.io.File;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Allows passing file:// URI directly to My Boy! on Android 7+
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().build());

        String romPath = "/sdcard/Download/PokemonQuetzalEnglishAlpha9v1.gba";

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setClassName("com.fastemulator.gba", "com.fastemulator.gba.EmulatorActivity");
        intent.setData(Uri.fromFile(new File(romPath)));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

        startActivity(intent);
        finish();
    }
}
