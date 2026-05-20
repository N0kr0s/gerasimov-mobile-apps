package ru.mirea.gerasimovna.lesson4;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import ru.mirea.gerasimovna.lesson4.databinding.ActivityCryptoLoaderBinding;

public class CryptoLoaderActivity extends AppCompatActivity implements LoaderManager.LoaderCallbacks<String> {
    private ActivityCryptoLoaderBinding binding;
    private static final int LOADER_ID = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCryptoLoaderBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Обработчик кнопки: шифруем текст и запускаем Loader для дешифровки
        binding.btnCrypto.setOnClickListener(v -> {
            String text = binding.etText.getText().toString().trim();
            if (text.isEmpty()) {
                binding.tvDecrypted.setText("Введите текст!");
                return;
            }

            try {
                // === ГЕНЕРАЦИЯ КЛЮЧА ШИФРОВАНИЯ ===
                KeyGenerator kg = KeyGenerator.getInstance("AES");
                SecureRandom sr = SecureRandom.getInstance("SHA1PRNG");
                sr.setSeed("MireaLesson4".getBytes()); // Фиксированный seed для воспроизводимости
                kg.init(256, sr);
                SecretKey key = kg.generateKey();

                // === ШИФРОВАНИЕ ТЕКСТА ===
                @SuppressLint("GetInstance")
                Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                cipher.init(Cipher.ENCRYPT_MODE, key);
                byte[] encrypted = cipher.doFinal(text.getBytes());

                // Показываем зашифрованный текст в Base64 (для наглядности)
                String encryptedBase64 = Base64.encodeToString(encrypted, Base64.DEFAULT);
                binding.tvEncrypted.setText("Зашифровано:\n" + encryptedBase64);

                // === ПОДГОТОВКА ДАННЫХ ДЛЯ LOADER ===
                Bundle bundle = new Bundle();
                bundle.putByteArray("encrypted", encrypted);
                bundle.putByteArray("key", key.getEncoded());

                // === ЗАПУСК LOADER ===
                LoaderManager.getInstance(this).initLoader(LOADER_ID, bundle, this);
                binding.tvDecrypted.setText("Расшифровка в процессе...");

            } catch (Exception e) {
                e.printStackTrace();
                binding.tvDecrypted.setText("Ошибка шифрования: " + e.getMessage());
            }
        });
    }

    // Создаём экземпляр CryptoWorker при первом запуске загрузчика
    @NonNull
    @Override
    public Loader<String> onCreateLoader(int id, Bundle args) {
        return new CryptoWorker(this, args);
    }

    // Вызывается, когда Loader завершил работу: показываем расшифрованный текст
    @Override
    public void onLoadFinished(@NonNull Loader<String> loader, String data) {
        binding.tvDecrypted.setText("Расшифровано: " + data);
        Toast.makeText(this, "Loader завершил работу", Toast.LENGTH_SHORT).show();
    }

    // Вызывается при сбросе загрузчика: очищаем ссылки (не требуется в этом примере)
    @Override
    public void onLoaderReset(@NonNull Loader<String> loader) {}
}