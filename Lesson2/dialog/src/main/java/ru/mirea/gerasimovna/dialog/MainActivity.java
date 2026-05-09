package ru.mirea.gerasimovna.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickShowDialog(View view) {
        MyDialogFragment dialogFragment = new MyDialogFragment();
        dialogFragment.show(getSupportFragmentManager(), "mirea_dialog");
    }

    public void onClickShowTimePicker(View view) {
        MyTimeDialogFragment timeDialog = new MyTimeDialogFragment();
        timeDialog.show(getSupportFragmentManager(), "time_picker");
    }

    public void onClickShowDatePicker(View view) {
        MyDateDialogFragment dateDialog = new MyDateDialogFragment();
        dateDialog.show(getSupportFragmentManager(), "date_picker");
    }

    public void onClickShowProgressDialog(View view) {
        MyProgressDialogFragment progressDialog = new MyProgressDialogFragment();
        progressDialog.show(getSupportFragmentManager(), "progress_dialog");
    }

    public void onOkClicked() {
        Toast.makeText(getApplicationContext(), "Вы выбрали: Иду дальше!", Toast.LENGTH_LONG).show();
    }

    public void onNeutralClicked() {
        Toast.makeText(getApplicationContext(), "Вы выбрали: На паузе!", Toast.LENGTH_LONG).show();
    }

    public void onCancelClicked() {
        Toast.makeText(getApplicationContext(), "Вы выбрали: Нет!", Toast.LENGTH_LONG).show();
    }

    public void onTimeSelected(int hour, int minute) {
        Toast.makeText(this, "⏰ Выбрано время: " + hour + ":" + minute, Toast.LENGTH_LONG).show();
    }

    public void onDateSelected(int year, int month, int day) {
        Toast.makeText(this, "Выбрана дата: " + day + "." + (month + 1) + "." + year, Toast.LENGTH_LONG).show();
    }
}