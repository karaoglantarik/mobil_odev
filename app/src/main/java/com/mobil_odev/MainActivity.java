package com.mobil_odev;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.mobil_odev.api.ApiClient;
import com.mobil_odev.api.WeatherApi;
import com.mobil_odev.database.DatabaseHelper;
import com.mobil_odev.model.WeatherResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText etCity;
    private TextView tvResult;
    private DatabaseHelper dbHelper;

    private final String API_KEY = "46294278316357eea2d330552e0947ec";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCity = findViewById(R.id.etCity);
        tvResult = findViewById(R.id.tvResult);

        Button btnSearch = findViewById(R.id.btnSearch);

        dbHelper = new DatabaseHelper(this);

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvResult.setText("Butona basıldı");
                String city = etCity.getText().toString();

                if (!city.isEmpty()) {
                    getWeather(city);
                }
            }
        });

        Button btnHistory =
                findViewById(R.id.btnHistory);

        btnHistory.setOnClickListener(
                new View.OnClickListener() {

                    @Override
                    public void onClick(View v) {

                        Intent intent =
                                new Intent(
                                        MainActivity.this,
                                        HistoryActivity.class);

                        startActivity(intent);
                    }
                });
    }

    private void getWeather(String city) {

        WeatherApi api =
                ApiClient.getRetrofit().create(WeatherApi.class);

        Call<WeatherResponse> call =
                api.getWeather(city, API_KEY, "metric");

        call.enqueue(new Callback<WeatherResponse>() {

            @Override
            public void onResponse(Call<WeatherResponse> call,
                                   Response<WeatherResponse> response) {

                if (response.isSuccessful() && response.body() != null) {

                    double temp =
                            response.body()
                                    .getMain()
                                    .getTemp();

                    tvResult.setText(
                            city + "\nSıcaklık: " + temp + " °C"
                    );

                    dbHelper.insertWeather(
                            city,
                            String.valueOf(temp)
                    );
                }
            }

            @Override
            public void onFailure(Call<WeatherResponse> call,
                                  Throwable t) {

                tvResult.setText(
                        "Hata: " + t.getMessage()
                );
            }
        });
    }
}