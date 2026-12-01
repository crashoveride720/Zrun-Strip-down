package com.gowtham.library.utils;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.gowtham.library.C10686R;

/* JADX INFO: loaded from: classes4.dex */
public class CustomProgress extends ProgressBar {
    public CustomProgress(Context context) {
        super(context);
        setTintColor(context);
    }

    private void setTintColor(Context context) {
        getIndeterminateDrawable().setColorFilter(TrimmerUtils.getColor(context, C10686R.color.colorAccent), PorterDuff.Mode.MULTIPLY);
    }

    public CustomProgress(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setTintColor(context);
    }

    public CustomProgress(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setTintColor(context);
    }

    public CustomProgress(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        setTintColor(context);
    }
}
