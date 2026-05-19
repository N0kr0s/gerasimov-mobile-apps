package ru.mirea.gerasimovna.lesson6;

import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class MainActivity extends AppCompatActivity {

    private final String fileName = "history.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editText = findViewById(R.id.editText);
        Button buttonSave = findViewById(R.id.buttonSave);
        TextView textView = findViewById(R.id.textView);

        buttonSave.setOnClickListener(v -> {

            String text = editText.getText().toString();

            try {

                FileOutputStream outputStream =
                        openFileOutput(fileName, Context.MODE_PRIVATE);

                outputStream.write(text.getBytes());

                outputStream.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        try {

            FileInputStream inputStream =
                    openFileInput(fileName);

            byte[] bytes = new byte[inputStream.available()];

            inputStream.read(bytes);

            String text = new String(bytes);

            textView.setText(text);

            inputStream.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}