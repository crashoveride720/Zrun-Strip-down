package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class nl3 {

    /* JADX INFO: renamed from: a */
    public final byte[] f53390a;

    /* JADX INFO: renamed from: b */
    public int f53391b;

    /* JADX INFO: renamed from: c */
    public int f53392c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ol3 f53393d;

    public /* synthetic */ nl3(ol3 ol3Var, byte[] bArr, byte[] bArr2) {
        Objects.requireNonNull(ol3Var);
        this.f53393d = ol3Var;
        this.f53390a = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m53512a() {
        try {
            ol3 ol3Var = this.f53393d;
            if (ol3Var.f53943b) {
                rl3 rl3Var = ol3Var.f53942a;
                rl3Var.mo54305j2(this.f53390a);
                rl3Var.mo54303d(this.f53391b);
                rl3Var.mo54301B(this.f53392c);
                rl3Var.mo54306x3(null);
                rl3Var.mo54304i();
            }
        } catch (RemoteException e10) {
            Log.d("GASS", "Clearcut log failed", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final nl3 m53513b(int i10) {
        this.f53391b = i10;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final nl3 m53514c(int i10) {
        this.f53392c = i10;
        return this;
    }
}
