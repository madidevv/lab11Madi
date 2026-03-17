package com.example.lab11madi;

import android.Manifest;
import android.content.pm.PackageManager;
import android.hardware.Camera;
import android.media.MediaScannerConnection;
import android.os.Bundle;
import android.os.Environment;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.io.File;
import java.io.FileOutputStream;

@SuppressWarnings("deprecation")
public class CameraActivity extends AppCompatActivity implements SurfaceHolder.Callback {
    private Camera camera;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera);
        ((SurfaceView) findViewById(R.id.surfaceView)).getHolder().addCallback(this);
        
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
        }
    }

    public void takePhoto(View v) {
        if (camera != null) {
            camera.takePicture(null, null, (data, cam) -> {
                try {
                    File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Lab11");
                    if (!dir.exists()) dir.mkdirs();
                    File photo = new File(dir, System.currentTimeMillis() + ".jpg");
                    FileOutputStream fos = new FileOutputStream(photo);
                    fos.write(data);
                    fos.close();
                    
                    // Стук
                    MediaScannerConnection.scanFile(this, new String[]{photo.getAbsolutePath()}, null, null);
                    
                    Toast.makeText(this, "Photo saved!", Toast.LENGTH_SHORT).show();
                } catch (Exception e) { 
                    Toast.makeText(this, "Error saving photo", Toast.LENGTH_SHORT).show();
                }
                cam.startPreview();
            });
        }
    }

    @Override
    public void surfaceCreated(@NonNull SurfaceHolder holder) {
        try {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                camera = Camera.open();
                camera.setDisplayOrientation(90);
                camera.setPreviewDisplay(holder);
                camera.startPreview();
            }
        } catch (Exception e) { 
            Toast.makeText(this, "Camera error", Toast.LENGTH_SHORT).show();
        }
    }

    @Override public void surfaceChanged(@NonNull SurfaceHolder h, int f, int w, int h1) {}
    @Override public void surfaceDestroyed(@NonNull SurfaceHolder h) { 
        if (camera != null) { camera.release(); camera = null; } 
    }
}
