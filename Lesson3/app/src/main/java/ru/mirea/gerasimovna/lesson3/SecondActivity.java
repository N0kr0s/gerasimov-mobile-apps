package ru.mirea.gerasimovna.lesson3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvResult = findViewById(R.id.tvResult);

        String time = getIntent().getStringExtra("current_time");

        String result = "Квадрат моего номера по списку = 49, текущее время " + time;

        tvResult.setText(result);
    }
}