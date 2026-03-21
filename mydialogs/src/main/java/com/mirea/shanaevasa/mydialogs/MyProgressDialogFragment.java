package com.mirea.shanaevasa.mydialogs;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class MyProgressDialogFragment extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        // Создаем простой ProgressDialog
        ProgressDialog dialog = new ProgressDialog(getActivity());
        dialog.setMessage("Загрузка...");
        dialog.setCancelable(false); // Нельзя закрыть нажатием "назад"
        return dialog;
    }
}