package ru.mirea.gerasimovna.lesson7;

import androidx.appcompat.app.AppCompatActivity;

import android.os.AsyncTask;
import android.os.Bundle;

import java.io.BufferedReader;
import java.io.IOException;
import java.net.Socket;

import ru.mirea.gerasimovna.lesson7.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private final String host = "time.nist.gov";
    private final int port = 13;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.button.setOnClickListener(v -> {
            GetTimeTask timeTask = new GetTimeTask();
            timeTask.execute();
        });
    }

    private class GetTimeTask extends AsyncTask<Void, Void, String> {

        @Override
        protected String doInBackground(Void... voids) {

            String timeResult = "";

            try {
                Socket socket = new Socket(host, port);

                BufferedReader reader = SocketUtils.getReader(socket);

                reader.readLine();

                timeResult = reader.readLine();

                socket.close();

            } catch (IOException e) {
                e.printStackTrace();
            }

            return timeResult;
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);

            String[] parts = result.split(" ");

            if(parts.length > 2){
                binding.textDate.setText("Дата: " + parts[1]);
                binding.textTime.setText("Время: " + parts[2]);
            }
        }
    }
}