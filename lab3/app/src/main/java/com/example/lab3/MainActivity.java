package com.example.lab3;

import android.app.WallpaperManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {

    Button changewallpaper;
    WallpaperManager wpm;

    int id = 1;
    boolean isRunning = false;

    Handler handler = new Handler(Looper.getMainLooper());

    ExecutorService executor = Executors.newSingleThreadExecutor();

    int[] wallpapers = {
            R.drawable.one,
            R.drawable.two,
            R.drawable.three,
            R.drawable.four,
            R.drawable.five
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        wpm = WallpaperManager.getInstance(this);

        changewallpaper = findViewById(R.id.btn_click);

        changewallpaper.setOnClickListener(v -> {

            if (!isRunning) {

                isRunning = true;

                Toast.makeText(this,
                        "Wallpaper changing started",
                        Toast.LENGTH_SHORT).show();

                setWallpaper();
            }
        });
    }

    private void setWallpaper() {

        if (!isRunning) return;

        int drawableId = wallpapers[id - 1];

        id++;

        if (id > 5) {
            id = 1;
        }

        executor.execute(() -> {

            try {

                Bitmap wallpaper = BitmapFactory.decodeResource(
                        getResources(), drawableId);

                if (wallpaper == null) {
                    throw new Exception("Unable to load wallpaper image");
                }

                wpm.setBitmap(wallpaper);

                handler.post(() ->
                        Toast.makeText(MainActivity.this,
                                "Wallpaper changed successfully",
                                Toast.LENGTH_SHORT).show());

            } catch (Exception e) {

                e.printStackTrace();

                handler.post(() ->
                        Toast.makeText(MainActivity.this,
                                "Error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
            }
        });

        // Change wallpaper automatically every 30 seconds
        handler.postDelayed(this::setWallpaper, 30000);
    }

    @Override
    protected void onDestroy() {

        isRunning = false;

        handler.removeCallbacksAndMessages(null);

        executor.shutdownNow();

        super.onDestroy();
    }
}
