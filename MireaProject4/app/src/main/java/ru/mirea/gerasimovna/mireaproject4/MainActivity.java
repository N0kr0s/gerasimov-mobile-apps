package ru.mirea.gerasimovna.mireaproject4;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import ru.mirea.gerasimovna.mireaproject4.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Инициализация ViewBinding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // === ОТЛАДКА: переименовываем главный поток ===
        Thread mainThread = Thread.currentThread();
        mainThread.setName("Группа: БСБО-53-24, №: 7, ФИО: Герасимов Никита Андреевич");
        Log.d("MainThread", "Имя потока: " + mainThread.getName());

        binding.btnControl.setOnClickListener(v -> startActivity(new Intent(this, ControlFragmentActivity.class)));
    }
}