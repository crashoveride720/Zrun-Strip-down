package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ej0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gj0 f46969a;

    public ej0(gj0 gj0Var) {
        Objects.requireNonNull(gj0Var);
        this.f46969a = gj0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f46969a.m49738i(true);
    }
}
