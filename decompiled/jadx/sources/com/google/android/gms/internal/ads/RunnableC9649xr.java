package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xr */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9649xr implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9686yr f59853a;

    public RunnableC9649xr(C9686yr c9686yr) {
        Objects.requireNonNull(c9686yr);
        this.f59853a = c9686yr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9686yr c9686yr = this.f59853a;
        synchronized (c9686yr.m58354p()) {
            if (c9686yr.m58355q()) {
                return;
            }
            c9686yr.m58356r(true);
            try {
                c9686yr.m58352n();
            } catch (Exception e10) {
                this.f59853a.m58353o().mo56156c(2023, -1L, e10);
            }
            C9686yr c9686yr2 = this.f59853a;
            synchronized (c9686yr2.m58354p()) {
                c9686yr2.m58356r(false);
            }
        }
    }
}
