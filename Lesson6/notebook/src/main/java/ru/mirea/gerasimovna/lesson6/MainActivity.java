package ru.mirea.gerasimovna.lesson6;

import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editFile = findViewById(R.id.editFile);
        EditText editQuote = findViewById(R.id.editQuote);

        Button buttonSave = findViewById(R.id.buttonSave);
        Button buttonLoad = findViewById(R.id.buttonLoad);

        buttonSave.setOnClickListener(v -> {

            try {

                File path =
                        Environment.getExternalStoragePublicDirectory(
                                Environment.DIRECTORY_DOCUMENTS
                        );

                File file =
                        new File(path,
                                editFile.getText().toString() + ".txt");

                FileOutputStream fileOutputStream =
                        new FileOutputStream(file);

                OutputStreamWriter outputStreamWriter =
                        new OutputStreamWriter(fileOutputStream);

                outputStreamWriter.write(
                        editQuote.getText().toString()
                );

                outputStreamWriter.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        buttonLoad.setOnClickListener(v -> {

            try {

                File path =
                        Environment.getExternalStoragePublicDirectory(
                                Environment.DIRECTORY_DOCUMENTS
                        );

                File file =
                        new File(path,
                                editFile.getText().toString() + ".txt");

                FileInputStream fileInputStream =
                        new FileInputStream(file);

                BufferedReader reader =
                        new BufferedReader(
                                new InputStreamReader(fileInputStream)
                        );

                String line = reader.readLine();

                editQuote.setText(line);

                reader.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}