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

        // Запускаем поток с Looper
        looperThread = new LooperThread();
        looperThread.start();

        // Обработчик кнопки: отправляем данные в фоновый поток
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

    // === ВНУТРЕННИЙ КЛАСС: ПОТОК С LOOPER ===
    private class LooperThread extends Thread {
        @Override
        public void run() {
            // Подготавливаем очередь сообщений для этого потока
            Looper.prepare();

            // Создаём Handler, который будет обрабатывать сообщения в этом потоке
            backgroundHandler = new Handler(Looper.myLooper()) {
                @Override
                public void handleMessage(Message msg) {
                    try {
                        // Извлекаем данные из сообщения
                        int age = Integer.parseInt(msg.getData().getString("AGE"));
                        String job = msg.getData().getString("JOB");

                        // Имитируем работу: спим (возраст) секунд
                        Thread.sleep(age * 1000L);

                        // Формируем результат
                        String res = "Вы работаете: " + job + ". Задержка выполнена.";
                        Log.d("LooperResult", res);

                        // === ОБНОВЛЕНИЕ UI: ТОЛЬКО В ГЛАВНОМ ПОТОКЕ ===
                        runOnUiThread(() -> binding.tvLooperResult.setText(res));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            };
            // Запускаем бесконечный цикл обработки сообщений
            Looper.loop();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (looperThread != null) looperThread.interrupt();
    }
}