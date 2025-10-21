package com.castles.posdemo;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.annotation.NonNull;

public class ResultDialog extends Dialog {

    private ImageView process_image;
    private boolean approval;

    public ResultDialog(@NonNull Context context, int themeResId, boolean approval) {
        super(context, themeResId);
        setCancelable(false);
        this.approval = approval;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_result);

        process_image = findViewById(R.id.process_image);
        if(!approval) {
            process_image.setImageResource(R.drawable.decline);
        }
    }
}
