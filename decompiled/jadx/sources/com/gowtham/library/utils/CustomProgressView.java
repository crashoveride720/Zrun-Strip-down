package com.gowtham.library.utils;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.gowtham.library.C10686R;

/* JADX INFO: loaded from: classes4.dex */
public class CustomProgressView extends Dialog {
    @SuppressLint({"InflateParams"})
    public CustomProgressView(Context context) {
        super(context);
        View viewInflate = LayoutInflater.from(context).inflate(C10686R.layout.progress_dialog, (ViewGroup) null);
        requestWindowFeature(1);
        getWindow().setLayout(-1, -1);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCancelable(false);
        setContentView(viewInflate);
    }
}
