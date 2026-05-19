package ru.mirea.gerasimovna.lesson6;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;

import java.io.IOException;
import java.security.GeneralSecurityException;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView textView = findViewById(R.id.textView);

        try {
            android.util.Log.d("SecureDebug", "1. Начало инициализации");

            String mainKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC);
            android.util.Log.d("SecureDebug", "2. MasterKey создан: " + mainKeyAlias);

            SharedPreferences secureSharedPreferences =
                    EncryptedSharedPreferences.create(
                            "secret_shared_prefs",
                            mainKeyAlias,
                            getBaseContext(),
                            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
                    );
            android.util.Log.d("SecureDebug", "3. EncryptedSharedPreferences создан");

            secureSharedPreferences.edit()
                    .putString("secure", "Сергей Есенин")
                    .apply();
            android.util.Log.d("SecureDebug", "4. Значение сохранено");

            String result = secureSharedPreferences.getString("secure", "error");
            textView.setText(result);
            android.util.Log.d("SecureDebug", "5. Результат: " + result);

        } catch (GeneralSecurityException | IOException e) {
            android.util.Log.e("SecureDebug", "ОШИБКА: " + e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }
}