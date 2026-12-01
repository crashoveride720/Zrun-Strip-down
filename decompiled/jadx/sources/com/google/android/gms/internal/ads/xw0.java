package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class xw0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final WeakReference f59937a;

    public xw0(yw0 yw0Var) {
        this.f59937a = new WeakReference(yw0Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        yw0 yw0Var = (yw0) this.f59937a.get();
        if (yw0Var != null) {
            yw0Var.mo54402D();
        }
    }
}
