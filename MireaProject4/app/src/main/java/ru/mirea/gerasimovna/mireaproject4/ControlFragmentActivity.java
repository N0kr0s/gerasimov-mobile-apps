package ru.mirea.gerasimovna.mireaproject4;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class ControlFragmentActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Устанавливаем разметку активности (с FrameLayout-контейнером)
        setContentView(R.layout.activity_control_fragment);

        // Добавляем фрагмент только при первом создании активности
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new ControlFragment())
                    .commit();
        }
    }
}