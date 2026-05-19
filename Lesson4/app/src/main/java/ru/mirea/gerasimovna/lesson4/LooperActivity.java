package ru.mirea.gerasimovna.lesson4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import ru.mirea.gerasimovna.lesson4.databinding.ActivityLooperBinding;

public class LooperActivity extends AppCompatActivity {
    private ActivityLooperBinding binding;
    private Handler backgroundHandler;
    private LooperThread looperThread;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLooperBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        looperThread = new LooperThread();
        looperThread.start();

        binding.btnSend.setOnClickListener(v -> {
            if (backgroundHandler == null) return;
            Message msg = backgroundHandler.obtainMessage();
            Bundle bundle = new Bundle();
            bundle.putString("AGE", binding.etAge.getText().toString());
            bundle.putString("JOB", binding.etJob.getText().toString());
            msg.setData(bundle);
            backgroundHandler.sendMessage(msg);
        });
    }

    private class LooperThread extends Thread {
        @Override
        public void run() {
            Looper.prepare();
            backgroundHandler = new Handler(Looper.myLooper()) {
                @Override
                public void handleMessage(Message msg) {
                    try {
                        int age = Integer.parseInt(msg.getData().getString("AGE"));
                        String job = msg.getData().getString("JOB");
                        Thread.sleep(age * 1000L); // Задержка = возраст
                        String res = "Вы работаете: " + job + ". Задержка выполнена.";
                        Log.d("LooperResult", res);
                        runOnUiThread(() -> binding.tvLooperResult.setText(res));
                    } catch (Exception e) { e.printStackTrace(); }
                }
            };
            Looper.loop();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (looperThread != null) looperThread.interrupt();
    }
}