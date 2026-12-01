package com.google.android.gms.internal.ads;

import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class vp0 {

    /* JADX INFO: renamed from: a */
    public final Object f58674a = new Object();

    /* JADX INFO: renamed from: c */
    public volatile int f58676c = 1;

    /* JADX INFO: renamed from: b */
    public volatile long f58675b = 0;

    public /* synthetic */ vp0(byte[] bArr) {
    }

    /* JADX INFO: renamed from: a */
    public final void m57135a() {
        long jMo89628b = C19070s.m92449o().mo89628b();
        synchronized (this.f58674a) {
            try {
                if (this.f58676c == 3) {
                    if (this.f58675b + ((Long) C19327a0.m93451c().m58502d(b40.f43926h7)).longValue() <= jMo89628b) {
                        this.f58676c = 1;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        long jMo89628b2 = C19070s.m92449o().mo89628b();
        synchronized (this.f58674a) {
            try {
                if (this.f58676c != 2) {
                    return;
                }
                this.f58676c = 3;
                if (this.f58676c == 3) {
                    this.f58675b = jMo89628b2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
