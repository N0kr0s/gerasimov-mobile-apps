package ru.mirea.gerasimovna.lesson4;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.loader.content.AsyncTaskLoader;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class CryptoWorker extends AsyncTaskLoader<String> {
    private final Bundle args;

    public CryptoWorker(@NonNull Context context, Bundle args) {
        super(context);
        this.args = args;
    }

    // Начинаем загрузку немедленно после создания
    @Override
    protected void onStartLoading() {
        forceLoad();
    }

    // === ЭТОТ МЕТОД ВЫПОЛНЯЕТСЯ В ФОНОВОМ ПОТОКЕ ===
    @Override
    public String loadInBackground() {
        try {
            // Извлекаем данные из Bundle
            byte[] encrypted = args.getByteArray("encrypted");
            byte[] keyBytes = args.getByteArray("key");

            // Восстанавливаем ключ шифрования
            SecretKeySpec key = new SecretKeySpec(keyBytes, "AES");

            // Дешифровка текста
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] decrypted = cipher.doFinal(encrypted);

            return new String(decrypted);
        } catch (Exception e) {
            e.printStackTrace();
            return "Ошибка: " + e.getMessage();
        }
    }
}