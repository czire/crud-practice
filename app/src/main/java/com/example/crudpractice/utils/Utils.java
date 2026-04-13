package com.example.crudpractice.utils;

import android.content.Context;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class Utils {
    public static String getText(TextInputEditText text) {
        return text.getText().toString().trim();
    }

    public static boolean validateField(TextInputLayout til) {
        if (til.getEditText().getText().toString().trim().isEmpty()) {
            til.setError(til.getHint() + " cannot be empty");
            return false;
        }
        return true;
    }

    public static void toast(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    public static void showDebugDialog(Context context, Exception e) {
        // TODO: Implement show debug dialog
    }
}
