package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: renamed from: com.google.android.material.internal.x */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
public class C10413x extends ImageButton {

    /* JADX INFO: renamed from: a */
    public int f63234a;

    public C10413x(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f63234a = getVisibility();
    }

    /* JADX INFO: renamed from: b */
    public final void m60795b(int i10, boolean z10) {
        super.setVisibility(i10);
        if (z10) {
            this.f63234a = i10;
        }
    }

    public final int getUserSetVisibility() {
        return this.f63234a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        m60795b(i10, true);
    }
}
