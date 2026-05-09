package ru.mirea.gerasimovna.dialog;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;
import java.util.Calendar;

public class MyDateDialogFragment extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        return new DatePickerDialog(
                requireActivity(),
                (view, yearSelected, monthSelected, daySelected) -> {
                    ((MainActivity) requireActivity()).onDateSelected(yearSelected, monthSelected, daySelected);
                },
                year, month, day
        );
    }
}