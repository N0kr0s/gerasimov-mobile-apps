package ru.mirea.gerasimovna.lesson7;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import ru.mirea.gerasimovna.lesson7.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());

        setContentView(binding.getRoot());

        binding.button.setOnClickListener(v -> {

            ConnectivityManager connectivityManager =
                    (ConnectivityManager)
                            getSystemService(Context.CONNECTIVITY_SERVICE);

            NetworkInfo networkInfo = null;

            if(connectivityManager != null){

                networkInfo =
                        connectivityManager.getActiveNetworkInfo();
            }

            if(networkInfo != null &&
                    networkInfo.isConnected()){

                new DownloadPageTask()
                        .execute("https://ipinfo.io/json");

            } else {

                Toast.makeText(
                        MainActivity.this,
                        "Нет интернета",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    private class DownloadPageTask
            extends AsyncTask<String, Void, String>{

        @Override
        protected String doInBackground(String... strings) {

            String data = "";

            try {

                URL url = new URL(strings[0]);

                HttpURLConnection connection =
                        (HttpURLConnection)
                                url.openConnection();

                connection.setRequestMethod("GET");

                connection.connect();

                InputStream inputStream =
                        connection.getInputStream();

                ByteArrayOutputStream bos =
                        new ByteArrayOutputStream();

                int read;

                while((read = inputStream.read()) != -1){

                    bos.write(read);
                }

                data = bos.toString();

                bos.close();

                inputStream.close();

                connection.disconnect();

            } catch (Exception e){

                e.printStackTrace();
            }

            return data;
        }

        @Override
        protected void onPostExecute(String result) {

            super.onPostExecute(result);

            try {

                JSONObject jsonObject =
                        new JSONObject(result);

                String ip =
                        jsonObject.getString("ip");

                String city =
                        jsonObject.getString("city");

                String region =
                        jsonObject.getString("region");

                String loc =
                        jsonObject.getString("loc");

                binding.textIp.setText(
                        "IP: " + ip
                );

                binding.textCity.setText(
                        "Город: " + city
                );

                binding.textRegion.setText(
                        "Регион: " + region
                );

                String[] coordinates =
                        loc.split(",");

                String latitude =
                        coordinates[0];

                String longitude =
                        coordinates[1];

                new WeatherTask().execute(
                        "https://api.open-meteo.com/v1/forecast?latitude="
                                + latitude
                                + "&longitude="
                                + longitude
                                + "&current_weather=true"
                );

            } catch (Exception e){

                e.printStackTrace();
            }
        }
    }

    private class WeatherTask
            extends AsyncTask<String, Void, String>{

        @Override
        protected String doInBackground(String... strings) {

            String data = "";

            try {

                URL url = new URL(strings[0]);

                HttpURLConnection connection =
                        (HttpURLConnection)
                                url.openConnection();

                connection.connect();

                InputStream inputStream =
                        connection.getInputStream();

                ByteArrayOutputStream bos =
                        new ByteArrayOutputStream();

                int read;

                while((read = inputStream.read()) != -1){

                    bos.write(read);
                }

                data = bos.toString();

                bos.close();

                inputStream.close();

                connection.disconnect();

            } catch (Exception e){

                e.printStackTrace();
            }

            return data;
        }

        @Override
        protected void onPostExecute(String result) {

            super.onPostExecute(result);

            try {

                JSONObject jsonObject =
                        new JSONObject(result);

                JSONObject currentWeather =
                        jsonObject.getJSONObject(
                                "current_weather"
                        );

                double temperature =
                        currentWeather.getDouble(
                                "temperature"
                        );

                binding.textWeather.setText(
                        "Температура: "
                                + temperature
                                + " °C"
                );

            } catch (Exception e){

                e.printStackTrace();
            }
        }
    }
}