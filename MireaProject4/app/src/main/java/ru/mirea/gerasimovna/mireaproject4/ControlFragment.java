package ru.mirea.gerasimovna.mireaproject4;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import ru.mirea.gerasimovna.mireaproject4.databinding.FragmentControlBinding;

public class ControlFragment extends Fragment {
    private FragmentControlBinding binding;
    private static final int PERMISSION_REQUEST_CODE = 200;
    private boolean isServiceRunning = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Создаём интерфейс фрагмента через ViewBinding
        binding = FragmentControlBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // Проверяем разрешения при создании фрагмента
        checkPermissions();

        // Кнопка "Воспроизвести": запускаем сервис с музыкой
        binding.btnPlay.setOnClickListener(v -> {
            if (checkPermissions()) {
                startPlayerService();
            }
        });

        // Кнопка "Остановить": останавливаем сервис
        binding.btnStop.setOnClickListener(v -> stopPlayerService());

        return root;
    }

    // Проверяем, есть ли разрешения на уведомления и фоновый сервис
    private boolean checkPermissions() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            // Запрашиваем разрешения у пользователя
            ActivityCompat.requestPermissions(requireActivity(),
                    new String[]{Manifest.permission.POST_NOTIFICATIONS, Manifest.permission.FOREGROUND_SERVICE},
                    PERMISSION_REQUEST_CODE);
            return false;
        }
        return true;
    }

    // Запускаем музыкальный сервис в фоновом режиме
    private void startPlayerService() {
        Intent serviceIntent = new Intent(requireContext(), PlayerServiceC.class);
        // startForegroundService — для Android 8.0+, требует уведомления
        ContextCompat.startForegroundService(requireContext(), serviceIntent);
        isServiceRunning = true;
        binding.tvStatus.setText("Статус: Воспроизведение...");
        Log.d("ControlFragment", "Сервис запущен");
        Toast.makeText(requireContext(), "Воспроизведение начато", Toast.LENGTH_SHORT).show();
    }

    // Останавливаем музыкальный сервис
    private void stopPlayerService() {
        requireContext().stopService(new Intent(requireContext(), PlayerServiceC.class));
        isServiceRunning = false;
        binding.tvStatus.setText("Статус: Остановлено");
        Log.d("ControlFragment", "Сервис остановлен");
        Toast.makeText(requireContext(), "Воспроизведение остановлено", Toast.LENGTH_SHORT).show();
    }

    // Обработка результата запроса разрешений
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(requireContext(), "Разрешения получены", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(requireContext(), "Требуемые разрешения не получены", Toast.LENGTH_LONG).show();
            }
        }
    }

    // Освобождаем binding при уничтожении представления (защита от утечек памяти)
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}