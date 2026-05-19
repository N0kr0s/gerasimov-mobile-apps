package ru.mirea.gerasimovna.lesson6;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "EmployeeDB";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AppDatabase db = App.getInstance().getDatabase();

        EmployeeDao employeeDao = db.employeeDao();

        Employee employee = new Employee();

        employee.name = "Batman";

        employee.salary = 70000;

        employeeDao.insert(employee);

        List<Employee> employees = employeeDao.getAll();

        for (Employee emp : employees) {

            Log.d(TAG,
                    emp.name + " " + emp.salary);
        }
    }
}