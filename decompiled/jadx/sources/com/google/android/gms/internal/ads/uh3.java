package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class uh3 {

    /* JADX INFO: renamed from: a */
    public boolean f57953a;

    public uh3(Context context, Looper looper, zp1 zp1Var) {
        context.getApplicationContext();
        zp1Var.mo49555a(looper, null);
        zp1Var.mo49555a(Looper.getMainLooper(), null);
    }

    /* JADX INFO: renamed from: a */
    public final void m56598a(boolean z10) {
        if (this.f57953a == z10) {
            return;
        }
        this.f57953a = z10;
    }
}
