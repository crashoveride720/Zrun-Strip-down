package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zr */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9723zr implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8793as f61239a;

    public RunnableC9723zr(C8793as c8793as) {
        Objects.requireNonNull(c8793as);
        this.f61239a = c8793as;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        C8793as c8793as = this.f61239a;
        if (c8793as.f42945b != null) {
            return;
        }
        synchronized (C8793as.f42941c) {
            if (c8793as.f42945b != null) {
                return;
            }
            boolean z10 = false;
            try {
                zBooleanValue = ((Boolean) b40.f43388C3.m53280e()).booleanValue();
            } catch (IllegalStateException unused) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                try {
                    C8793as.f42942d = ol3.m53930b(this.f61239a.m46503b().f52176a, "ADSHIELD", null);
                } catch (Throwable unused2) {
                }
            }
            z10 = zBooleanValue;
            this.f61239a.f42945b = Boolean.valueOf(z10);
            C8793as.f42941c.open();
        }
    }
}
