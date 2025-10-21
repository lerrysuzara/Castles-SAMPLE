package com.castles.posdemo;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.annotation.NonNull;

public class LoadingDialog extends Dialog {

    private ImageView process_image;
    private AnimationDrawable animProcess;

    public LoadingDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        setCancelable(false);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_loading);

        process_image = findViewById(R.id.process_image);
        animProcess = (AnimationDrawable) process_image.getDrawable();
        animProcess.start();
    }


}
