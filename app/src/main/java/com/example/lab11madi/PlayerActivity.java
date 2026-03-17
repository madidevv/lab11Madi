package com.example.lab11madi;

import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity implements SurfaceHolder.Callback {
    private MediaPlayer mp;
    private SurfaceView sv;
    private EditText et;
    private CheckBox cb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
        sv = findViewById(R.id.surfaceView);
        et = findViewById(R.id.etPath);
        cb = findViewById(R.id.cbLoop);
        
        sv.getHolder().addCallback(this);

        et.setText("https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4");
    }

    public void onClickStart(View v) {
        if (mp != null) { mp.release(); mp = null; }
        try {
            mp = new MediaPlayer();
            mp.setDataSource(et.getText().toString());
            mp.setDisplay(sv.getHolder());
            mp.setAudioStreamType(AudioManager.STREAM_MUSIC);
            mp.setLooping(cb.isChecked());
            
            mp.setOnPreparedListener(mediaPlayer -> {
                mediaPlayer.start();
                mediaPlayer.setVolume(1.0f, 1.0f);
                Toast.makeText(this, "Воспроизведение...", Toast.LENGTH_SHORT).show();
            });

            mp.setOnErrorListener((mp1, what, extra) -> {
                Toast.makeText(this, "Ошибка: " + what, Toast.LENGTH_SHORT).show();
                return true;
            });

            mp.prepareAsync();
            Toast.makeText(this, "Загрузка...", Toast.LENGTH_SHORT).show();
        } catch (Exception e) { 
            Toast.makeText(this, "Ошибка: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    public void onClick(View v) {
        if (mp == null) return;
        int id = v.getId();
        if (id == R.id.b_Pause) {
            if (mp.isPlaying()) mp.pause();
        } else if (id == R.id.b_Resume) {
            mp.start();
        } else if (id == R.id.b_Stop) {
            mp.stop();
            Toast.makeText(this, "Остановлено", Toast.LENGTH_SHORT).show();
        }
    }
    @Override public void surfaceCreated(@NonNull SurfaceHolder holder) { if (mp != null) mp.setDisplay(holder); }
    @Override public void surfaceChanged(@NonNull SurfaceHolder holder, int format, int width, int height) {}
    @Override public void surfaceDestroyed(@NonNull SurfaceHolder holder) { if (mp != null) mp.setDisplay(null); }

    @Override
    protected void onDestroy() { 
        super.onDestroy(); 
        if (mp != null) { mp.release(); mp = null; }
    }
}
