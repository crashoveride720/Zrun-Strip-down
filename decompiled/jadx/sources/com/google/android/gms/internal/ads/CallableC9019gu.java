package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gu */
/* JADX INFO: loaded from: classes4.dex */
public final class CallableC9019gu implements Callable {

    /* JADX INFO: renamed from: a */
    public final C9203lt f48615a;

    /* JADX INFO: renamed from: b */
    public final C9497to f48616b;

    public CallableC9019gu(C9203lt c9203lt, C9497to c9497to) {
        this.f48615a = c9203lt;
        this.f48616b = c9497to;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        C9203lt c9203lt = this.f48615a;
        if (c9203lt.m52454m() != null) {
            c9203lt.m52454m().get();
        }
        C9572vp c9572vpM52453l = c9203lt.m52453l();
        if (c9572vpM52453l == null) {
            return null;
        }
        try {
            C9497to c9497to = this.f48616b;
            synchronized (c9497to) {
                try {
                    c9497to.m51129j(c9572vpM52453l.m51687e(), t85.m56047b());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return null;
        } catch (ca5 | NullPointerException unused) {
            return null;
        }
    }
}
