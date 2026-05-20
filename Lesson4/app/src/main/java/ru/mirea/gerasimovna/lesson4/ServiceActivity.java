package ru.mirea.gerasimovna.lesson4;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import ru.mirea.gerasimovna.lesson4.databinding.ActivityServiceBinding;

public class ServiceActivity extends AppCompatActivity {
    private ActivityServiceBinding binding;
    private static final int REQ_PERM = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityServiceBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Проверяем разрешения на уведомления
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.POST_NOTIFICATIONS, Manifest.permission.FOREGROUND_SERVICE},
                    REQ_PERM);
        }

        // Кнопка "Воспроизвести": запускаем музыкальный сервис
        binding.btnPlay.setOnClickListener(v -> {
            Intent svc = new Intent(this, PlayerService.class);
            ContextCompat.startForegroundService(this, svc);
        });

        // Кнопка "Остановить": останавливаем сервис
        binding.btnStop.setOnClickListener(v -> stopService(new Intent(this, PlayerService.class)));
    }

    // Обработка результата запроса разрешений
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }
}