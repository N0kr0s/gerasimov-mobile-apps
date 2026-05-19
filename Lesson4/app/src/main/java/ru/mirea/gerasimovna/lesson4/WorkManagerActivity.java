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

        binding.btnRunWorker.setOnClickListener(v -> startWork());
    }

    private void startWork() {
        Constraints constraints = new Constraints.Builder()
                //.setRequiredNetworkType(NetworkType.UNMETERED)
                .setRequiresCharging(true)
                .build();

        OneTimeWorkRequest workRequest = new OneTimeWorkRequest.Builder(UploadWorker.class)
                .setConstraints(constraints)
                .build();

        workId = workRequest.getId();
        WorkManager.getInstance(this).enqueue(workRequest);

        binding.tvWorkStatus.setText("Задача поставлена в очередь");
        Log.d("WM", "Enqueued work ID: " + workId);

        // Наблюдение за статусом выполнения
        observeWorkStatus();
    }

    private void observeWorkStatus() {
        WorkManager.getInstance(this)
                .getWorkInfoByIdLiveData(workId)
                .observe(this, new Observer<WorkInfo>() {
                    @Override
                    public void onChanged(WorkInfo workInfo) {
                        if (workInfo != null) {
                            String status;
                            switch (workInfo.getState()) {
                                case ENQUEUED:
                                    status = "В очереди...";
                                    break;
                                case RUNNING:
                                    status = "Выполняется...";
                                    break;
                                case SUCCEEDED:
                                    status = "✓ Выполнено успешно";
                                    break;
                                case FAILED:
                                    status = "✗ Ошибка выполнения";
                                    break;
                                case BLOCKED:
                                    status = "Ожидание условий...";
                                    break;
                                case CANCELLED:
                                    status = "Отменено";
                                    break;
                                default:
                                    status = "Неизвестный статус";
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
        binding = null;
    }
}