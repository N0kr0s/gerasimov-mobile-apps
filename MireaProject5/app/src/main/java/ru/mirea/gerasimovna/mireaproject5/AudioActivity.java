package ru.mirea.gerasimovna.mireaproject5;

import android.Manifest;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.File;
import java.io.IOException;

public class AudioActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_PERMISSION = 200;

    private MediaRecorder recorder;
    private MediaPlayer player;

    private String filePath;

    private boolean isRecording = false;
    private boolean isPlaying = false;
    private boolean hasRecord = false;
    private boolean isWork = false;

    private Button record;
    private Button play;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_audio);

        record = findViewById(R.id.recordButton);
        play = findViewById(R.id.playButton);

        play.setEnabled(false);

        filePath = new File(getExternalFilesDir(Environment.DIRECTORY_MUSIC),
                "record.3gp").getAbsolutePath();

        int audioPermission = ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO);
        int storagePermission = ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE);

        if (audioPermission == PackageManager.PERMISSION_GRANTED &&
                storagePermission == PackageManager.PERMISSION_GRANTED) {
            isWork = true;
        } else {
            ActivityCompat.requestPermissions(this,
                    new String[]{
                            Manifest.permission.RECORD_AUDIO,
                            Manifest.permission.WRITE_EXTERNAL_STORAGE
                    },
                    REQUEST_CODE_PERMISSION);
        }

        record.setOnClickListener(v -> {
            if (!isWork) return;

            if (!isRecording) {
                startRecording();
                record.setText("Стоп запись");
                play.setEnabled(false);
            } else {
                stopRecording();
                record.setText("Начать запись");
                play.setEnabled(true);
            }

            isRecording = !isRecording;
        });

        play.setOnClickListener(v -> {
            if (!hasRecord) return;

            if (!isPlaying) {
                startPlaying();
                play.setText("Стоп воспроизведение");
                record.setEnabled(false);
            } else {
                stopPlaying();
                play.setText("Воспроизвести");
                record.setEnabled(true);
            }

            isPlaying = !isPlaying;
        });
    }

    private void startRecording() {
        recorder = new MediaRecorder();

        recorder.setAudioSource(MediaRecorder.AudioSource.MIC);
        recorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
        recorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);
        recorder.setOutputFile(filePath);

        try {
            recorder.prepare();
            recorder.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void stopRecording() {
        try {
            recorder.stop();
        } catch (Exception e) {
            e.printStackTrace();
        }

        recorder.release();
        recorder = null;

        hasRecord = true;
    }

    private void startPlaying() {
        player = new MediaPlayer();

        try {
            player.setDataSource(filePath);
            player.prepare();
            player.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void stopPlaying() {
        if (player != null) {
            player.release();
            player = null;
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_CODE_PERMISSION) {
            isWork = grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED;
        }

        if (!isWork) finish();
    }
}