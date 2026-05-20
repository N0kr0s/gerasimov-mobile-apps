package ru.mirea.gerasimovna.lesson4;

import android.os.Bundle;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.work.Constraints;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import java.util.UUID;
import ru.mirea.gerasimovna.lesson4.databinding.ActivityWorkManagerBinding;

public class WorkManagerActivity extends AppCompatActivity {

    private ActivityWorkManagerBinding binding;
    private UUID workId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityWorkManagerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Кнопка: запускаем задачу с ограничениями
        binding.btnRunWorker.setOnClickListener(v -> startWork());
    }

    private void startWork() {
        // === НАСТРАИВАЕМ УСЛОВИЯ ЗАПУСКА ===
        Constraints constraints = new Constraints.Builder()
                //.setRequiredNetworkType(NetworkType.UNMETERED) // Только при Wi-Fi (закомментировано для тестов)
                .setRequiresCharging(true) // Только при зарядке
                .build();

        // Создаём разовую задачу с нашим Worker и ограничениями
        OneTimeWorkRequest workRequest = new OneTimeWorkRequest.Builder(UploadWorker.class)
                .setConstraints(constraints)
                .build();

        workId = workRequest.getId();
        // Ставим задачу в очередь системы
        WorkManager.getInstance(this).enqueue(workRequest);

        binding.tvWorkStatus.setText("Задача поставлена в очередь");
        Log.d("WM", "Enqueued work ID: " + workId);

        // Наблюдаем за статусом выполнения в реальном времени
        observeWorkStatus();
    }

    // Наблюдатель за статусом задачи через LiveData
    private void observeWorkStatus() {
        WorkManager.getInstance(this)
                .getWorkInfoByIdLiveData(workId)
                .observe(this, new Observer<WorkInfo>() {
                    @Override
                    public void onChanged(WorkInfo workInfo) {
                        if (workInfo != null) {
                            String status;
                            switch (workInfo.getState()) {
                                case ENQUEUED: status = "В очереди..."; break;
                                case RUNNING: status = "Выполняется..."; break;
                                case SUCCEEDED: status = "✓ Выполнено успешно"; break;
                                case FAILED: status = "✗ Ошибка выполнения"; break;
                                case BLOCKED: status = "Ожидание условий..."; break;
                                case CANCELLED: status = "Отменено"; break;
                                default: status = "Неизвестный статус";
                            }
                            binding.tvWorkStatus.setText(status);
                            Log.d("WM", "Status: " + workInfo.getState());
                        }
                    }
                });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null; // Защита от утечек памяти
    }
}