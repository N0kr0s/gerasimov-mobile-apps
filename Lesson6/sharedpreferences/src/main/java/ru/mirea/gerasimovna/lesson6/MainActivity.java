package ru.mirea.gerasimovna.lesson6;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editGroup;
    private EditText editNumber;
    private EditText editMovie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editGroup = findViewById(R.id.editGroup);
        editNumber = findViewById(R.id.editNumber);
        editMovie = findViewById(R.id.editMovie);

        Button buttonSave = findViewById(R.id.buttonSave);

        SharedPreferences preferences =
                getSharedPreferences("mirea_settings", MODE_PRIVATE);

        String group = preferences.getString("GROUP", "");
        int number = preferences.getInt("NUMBER", 0);
        String movie = preferences.getString("MOVIE", "");

        editGroup.setText(group);

        if (number != 0) {
            editNumber.setText(String.valueOf(number));
        }

        editMovie.setText(movie);

        buttonSave.setOnClickListener(v -> {

            SharedPreferences.Editor editor = preferences.edit();

            editor.putString("GROUP", editGroup.getText().toString());

            editor.putInt(
                    "NUMBER",
                    Integer.parseInt(editNumber.getText().toString())
            );

            editor.putString(
                    "MOVIE",
                    editMovie.getText().toString()
            );

            editor.apply();
        });
    }
}