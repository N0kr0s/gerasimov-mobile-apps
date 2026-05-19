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

        binding.btnCrypto.setOnClickListener(v -> {
            String text = binding.etText.getText().toString().trim();
            if (text.isEmpty()) {
                binding.tvDecrypted.setText("Введите текст!");
                return;
            }

            try {
                // Генерация ключа
                KeyGenerator kg = KeyGenerator.getInstance("AES");
                SecureRandom sr = SecureRandom.getInstance("SHA1PRNG");
                sr.setSeed("MireaLesson4".getBytes());
                kg.init(256, sr);
                SecretKey key = kg.generateKey();

                // Шифрование
                @SuppressLint("GetInstance")
                Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                cipher.init(Cipher.ENCRYPT_MODE, key);
                byte[] encrypted = cipher.doFinal(text.getBytes());
                String encryptedBase64 = Base64.encodeToString(encrypted, Base64.DEFAULT);
                binding.tvEncrypted.setText("Зашифровано:\n" + encryptedBase64);

                // Подготовка Bundle для Loader
                Bundle bundle = new Bundle();
                bundle.putByteArray("encrypted", encrypted);
                bundle.putByteArray("key", key.getEncoded());

                // Запуск Loader
                LoaderManager.getInstance(this).initLoader(LOADER_ID, bundle, this);
                binding.tvDecrypted.setText("Расшифровка в процессе...");

                // Запуск Loader
                LoaderManager.getInstance(this).initLoader(LOADER_ID, bundle, this);
                binding.tvDecrypted.setText("Шифрование отправлено в Loader...");
            } catch (Exception e) {
                e.printStackTrace();
                binding.tvDecrypted.setText("Ошибка шифрования: " + e.getMessage());
            }
        });
    }

    @NonNull
    @Override
    public Loader<String> onCreateLoader(int id, Bundle args) {
        return new CryptoWorker(this, args);
    }

    @Override
    public void onLoadFinished(@NonNull Loader<String> loader, String data) {
        binding.tvDecrypted.setText("Расшифровано: " + data);
        Toast.makeText(this, "Loader завершил работу", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onLoaderReset(@NonNull Loader<String> loader) {}
}