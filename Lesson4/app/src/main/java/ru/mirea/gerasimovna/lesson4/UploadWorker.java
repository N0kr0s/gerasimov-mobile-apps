package ru.mirea.gerasimovna.lesson4;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.util.concurrent.TimeUnit;

public class UploadWorker extends Worker {

    public static final String TAG = "UploadWorker";

    public UploadWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    // === ЭТОТ МЕТОД ВЫПОЛНЯЕТСЯ В ФОНОВОМ ПОТОКЕ ===
    @NonNull
    @Override
    public Result doWork() {
        Log.d(TAG, "Задача запущена. Герасимов Н.А. БСБО-53-24");

        try {
            // Имитация длительной операции: цикл с прогрессом
            for (int i = 0; i <= 100; i += 20) {
                // Проверка на отмену задачи системой
                if (isStopped()) {
                    Log.d(TAG, "Задача отменена");
                    return Result.failure();
                }
                TimeUnit.SECONDS.sleep(1); // "Работаем" 1 секунду
                Log.d(TAG, "Прогресс: " + i + "%");
            }
        } catch (InterruptedException e) {
            Log.e(TAG, "Ошибка выполнения: " + e.getMessage());
            return Result.failure();
        }

        Log.d(TAG, "Задача выполнена успешно");
        return Result.success(); // Сообщаем системе об успешном завершении
    }
}