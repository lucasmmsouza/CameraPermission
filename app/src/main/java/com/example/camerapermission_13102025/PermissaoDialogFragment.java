package com.example.camerapermission_13102025;

import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class PermissaoDialogFragment extends DialogFragment {
    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
       // return super.onCreateDialog(savedInstanceState);
        return new AlertDialog.Builder(requireContext())
                .setTitle("Permissão necessária")
                .setMessage("o uso da câmera é necessário")

                .setPositiveButton("Fechar",null)
                .create();
    }
}//class
