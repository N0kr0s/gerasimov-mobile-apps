package ru.mirea.gerasimovna.lesson3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Инициализируем фрагменты
        Fragment fragment1 = new FirstFragment();
        Fragment fragment2 = new SecondFragment();

        // Пытаемся найти кнопки — они есть ТОЛЬКО в вертикальной ориентации!
        Button btnFirst = findViewById(R.id.btnFirst);
        Button btnSecond = findViewById(R.id.btnSecond);

        // Если кнопки найдены (вертикальная) — настраиваем динамическую замену
        if (btnFirst != null && btnSecond != null) {
            FragmentManager fm = getSupportFragmentManager();
            fm.beginTransaction().replace(R.id.fragmentContainer, fragment1).commit();

            btnFirst.setOnClickListener(v ->
                    fm.beginTransaction().replace(R.id.fragmentContainer, fragment1).commit());

            btnSecond.setOnClickListener(v ->
                    fm.beginTransaction().replace(R.id.fragmentContainer, fragment2).commit());
        }
        // Если кнопки = null (горизонтальная) — фрагменты уже загружены из XML
        // НИЧЕГО ДЕЛАТЬ НЕ НУЖНО
    }
}