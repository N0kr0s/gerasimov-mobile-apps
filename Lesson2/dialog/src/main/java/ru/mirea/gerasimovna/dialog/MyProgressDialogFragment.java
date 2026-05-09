package ru.mirea.gerasimovna.dialog;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class MyProgressDialogFragment extends DialogFragment {

    @SuppressWarnings("deprecation")
    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        ProgressDialog progressDialog = new ProgressDialog(requireActivity());
        progressDialog.setTitle("Загрузка");
        progressDialog.setMessage("Пожалуйста, подождите...");
        progressDialog.setCancelable(false);
        progressDialog.setButton("Отмена", (dialog, which) -> dialog.dismiss());

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (progressDialog.isShowing()) {
                progressDialog.dismiss();
                ((MainActivity) requireActivity()).onOkClicked();
            }
        }, 3000);

        return progressDialog;
    }
}