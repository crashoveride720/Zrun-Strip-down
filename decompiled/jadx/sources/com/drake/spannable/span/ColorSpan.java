package com.drake.spannable.span;

import android.content.Context;
import android.graphics.Color;
import android.text.style.ForegroundColorSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class ColorSpan extends ForegroundColorSpan {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorSpan(Context context, int i10) {
        this(context.getResources().getColor(i10));
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorSpan(String str) {
        this(Color.parseColor(str));
        str.getClass();
    }

    public ColorSpan(int i10) {
        super(i10);
    }
}
