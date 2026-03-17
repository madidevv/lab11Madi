package com.example.lab11madi;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class GalleryActivity extends AppCompatActivity {

    private ImageView imageView;
    private TextView tvInfo;
    private List<File> imageFiles;
    private int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gallery);

        imageView = findViewById(R.id.imageView);
        tvInfo = findViewById(R.id.tvInfo);
        

        loadImageFiles();
        displayImage();
    }

    public void prev(View v) {
        if (imageFiles != null && !imageFiles.isEmpty()) {
            currentIndex = (currentIndex - 1 + imageFiles.size()) % imageFiles.size();
            displayImage();
        }
    }

    public void next(View v) {
        if (imageFiles != null && !imageFiles.isEmpty()) {
            currentIndex = (currentIndex + 1) % imageFiles.size();
            displayImage();
        }
    }

    private void loadImageFiles() {
        imageFiles = new ArrayList<>();

        File storageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Lab11");
        if (storageDir.exists() && storageDir.isDirectory()) {
            File[] files = storageDir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.getName().toLowerCase().endsWith(".jpg") || file.getName().toLowerCase().endsWith(".png")) {
                        imageFiles.add(file);
                    }
                }
            }
        }
    }

    private void displayImage() {
        if (imageFiles != null && !imageFiles.isEmpty()) {
            imageView.setImageBitmap(BitmapFactory.decodeFile(imageFiles.get(currentIndex).getAbsolutePath()));
            tvInfo.setText("Фото " + (currentIndex + 1) + " из " + imageFiles.size());
        } else {
            tvInfo.setText("Нет фото в папке Pictures/Lab11");
        }
    }
}
