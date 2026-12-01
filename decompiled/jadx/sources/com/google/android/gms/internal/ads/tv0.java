package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class tv0 implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ho0 f57402a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ew0 f57403b;

    public tv0(ew0 ew0Var, ho0 ho0Var) {
        this.f57402a = ho0Var;
        Objects.requireNonNull(ew0Var);
        this.f57403b = ew0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f57403b.m48896K(view, this.f57402a, 10);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
