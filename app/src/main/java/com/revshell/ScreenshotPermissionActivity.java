package com.revshell;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;
import android.os.Handler;

public class ScreenshotPermissionActivity extends Activity {
    private static final int REQUEST_SCREENSHOT = 100;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        MediaProjectionManager projectionManager = (MediaProjectionManager) 
            getSystemService(MEDIA_PROJECTION_SERVICE);
        
        startActivityForResult(projectionManager.createScreenCaptureIntent(), REQUEST_SCREENSHOT);
    }
    
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == REQUEST_SCREENSHOT && resultCode == RESULT_OK) {
            // Pass the permission to the service
            Intent serviceIntent = new Intent(this, C2Service.class);
            serviceIntent.putExtra("resultCode", resultCode);
            serviceIntent.putExtra("data", data);
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                startForegroundService(serviceIntent);
            } else {
                startService(serviceIntent);
            }
        }
        finish();
    }
}
