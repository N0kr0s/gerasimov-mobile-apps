package ru.mirea.gerasimovna.lesson4;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import ru.mirea.gerasimovna.lesson4.databinding.ActivityThreadBinding;

public class ThreadActivity extends AppCompatActivity {
    private ActivityThreadBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityThreadBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Обработчик кнопки: запускаем расчёт в отдельном потоке
        binding.btnCalc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // === СОЗДАЁМ НОВЫЙ ПОТОК ДЛЯ ВЫЧИСЛЕНИЙ ===
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            // Читаем ввод пользователя
                            String totalStr = binding.etTotalPairs.getText().toString();
                            String daysStr = binding.etStudyDays.getText().toString();

                            // Проверка на пустой ввод
                            if(totalStr.isEmpty() || daysStr.isEmpty()) {
                                // === ОБНОВЛЕНИЕ UI: ТОЛЬКО В ГЛАВНОМ ПОТОКЕ ===
                                runOnUiThread(() -> binding.tvResult.setText("Введите данные!"));
                                return;
                            }

                            // Вычисления в фоновом потоке
                            int total = Integer.parseInt(totalStr);
                            int days = Integer.parseInt(daysStr);
                            double avg = (double) total / days;
                            String res = String.format("Среднее кол-во пар в день: %.2f", avg);

                            Log.d("ThreadTask", res);

                            // === ОБНОВЛЕНИЕ UI: ТОЛЬКО В ГЛАВНОМ ПОТОКЕ ===
                            runOnUiThread(() -> binding.tvResult.setText(res));
                        } catch (Exception e) {
                            // Обработка ошибок ввода
                            runOnUiThread(() -> binding.tvResult.setText("Ошибка ввода"));
                        }
                    }
                }).start(); // Запускаем поток!
            }
        });
    }
}