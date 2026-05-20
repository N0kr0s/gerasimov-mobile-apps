package ru.mirea.gerasimovna.mireaproject4;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.util.Log;
import androidx.core.app.NotificationCompat;

public class PlayerServiceC extends Service {
    private MediaPlayer mediaPlayer;
    public static final String CHANNEL_ID = "ForegroundServiceChannel";
    private static final String TAG = "PlayerService";

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "Сервис создан");
        createNotificationChannel();

        // Инициализация MediaPlayer с файлом res/raw/music2.mp3
        mediaPlayer = MediaPlayer.create(this, R.raw.music2);
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(false);
            // Когда трек закончится → убираем уведомление
            mediaPlayer.setOnCompletionListener(mp -> {
                stopForeground(STOP_FOREGROUND_REMOVE);
                Log.d(TAG, "Воспроизведение завершено");
            });
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(TAG, "onStartCommand: запуск воспроизведения");

        // Создаём уведомление с ВАШИМ названием композиции
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("Музыкальный плеер")
                .setContentText("Воспроизводится: This Game") // ← Ваше название!
                .setSmallIcon(android.R.drawable.ic_media_play)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setOngoing(true);

        // Запускаем сервис в переднем плане
        startForeground(1, builder.build());

        // Запускаем воспроизведение, если ещё не играет
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }

        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        Log.d(TAG, "Сервис уничтожен");
        stopForeground(STOP_FOREGROUND_REMOVE);
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }

    // Создаём канал уведомлений (обязательно для Android 8.0+)
    private void createNotificationChannel() {
        NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Канал музыкального плеера",
                NotificationManager.IMPORTANCE_HIGH
        );
        channel.setDescription("Канал для уведомлений фоновой службы воспроизведения");

        NotificationManager manager = getSystemService(NotificationManager.class);
        if (manager != null) {
            manager.createNotificationChannel(channel);
        }
    }
}