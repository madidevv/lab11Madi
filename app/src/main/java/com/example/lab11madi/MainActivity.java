package com.example.lab11madi;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void openCamera(View v) {
        startActivity(new Intent(this, CameraActivity.class));
    }

    public void openGallery(View v) {
        startActivity(new Intent(this, GalleryActivity.class));
    }

    public void openPlayer(View v) {
        startActivity(new Intent(this, PlayerActivity.class));
    }
}
