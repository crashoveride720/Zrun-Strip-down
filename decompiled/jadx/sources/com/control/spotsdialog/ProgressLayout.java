package com.control.spotsdialog;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.control.mndialoglibrary.R$styleable;

/* JADX INFO: loaded from: classes3.dex */
public class ProgressLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public int f39971a;

    public ProgressLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m43784a(attributeSet, i10, 0);
    }

    /* JADX INFO: renamed from: a */
    public final void m43784a(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, R$styleable.Dialog, i10, i11);
        this.f39971a = typedArrayObtainStyledAttributes.getInt(R$styleable.Dialog_DialogSpotCount, 5);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getSpotsCount() {
        return this.f39971a;
    }

    public ProgressLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
