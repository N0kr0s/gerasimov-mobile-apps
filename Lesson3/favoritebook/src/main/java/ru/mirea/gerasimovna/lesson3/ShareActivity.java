package ru.mirea.gerasimovna.lesson3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ShareActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_share);

        TextView tvDevBook = findViewById(R.id.tvDevBook);
        TextView tvDevQuote = findViewById(R.id.tvDevQuote);
        EditText etUserBook = findViewById(R.id.etUserBook);
        EditText etUserQuote = findViewById(R.id.etUserQuote);
        Button btnSend = findViewById(R.id.btnSend);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String book = extras.getString(MainActivity.BOOK_NAME_KEY);
            String quote = extras.getString(MainActivity.QUOTES_KEY);
            tvDevBook.setText("Моя любимая книга: " + book);
            tvDevQuote.setText("и цитата: " + quote);
        }

        btnSend.setOnClickListener(v -> {
            String userBook = etUserBook.getText().toString().trim();
            String userQuote = etUserQuote.getText().toString().trim();
            String text = "Название Вашей любимой книги: " + userBook + ". Цитата: " + userQuote;

            Intent data = new Intent();
            data.putExtra(MainActivity.USER_MESSAGE, text);
            setResult(RESULT_OK, data);
            finish();
        });
    }
}