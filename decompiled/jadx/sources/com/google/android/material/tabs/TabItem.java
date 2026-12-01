package com.google.android.material.tabs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.C0646w0;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes4.dex */
public class TabItem extends View {

    /* JADX INFO: renamed from: a */
    public final CharSequence f63520a;

    /* JADX INFO: renamed from: b */
    public final Drawable f63521b;

    /* JADX INFO: renamed from: c */
    public final int f63522c;

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0646w0 c0646w0M2774u = C0646w0.m2774u(context, attributeSet, R$styleable.TabItem);
        this.f63520a = c0646w0M2774u.m2791p(R$styleable.TabItem_android_text);
        this.f63521b = c0646w0M2774u.m2782g(R$styleable.TabItem_android_icon);
        this.f63522c = c0646w0M2774u.m2789n(R$styleable.TabItem_android_layout, 0);
        c0646w0M2774u.m2796x();
    }
}
