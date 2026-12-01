package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qk */
/* JADX INFO: loaded from: classes4.dex */
public final class C9381qk {

    /* JADX INFO: renamed from: c */
    public static final boolean f55034c = C9418rk.f55661b;

    /* JADX INFO: renamed from: a */
    public final List f55035a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public boolean f55036b = false;

    /* JADX INFO: renamed from: a */
    public final synchronized void m54718a(String str, long j10) {
        if (this.f55036b) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.f55035a.add(new C9344pk(str, j10, SystemClock.elapsedRealtime()));
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m54719b(String str) {
        this.f55036b = true;
        List<C9344pk> list = this.f55035a;
        long j10 = list.size() == 0 ? 0L : ((C9344pk) list.get(list.size() - 1)).f54543c - ((C9344pk) list.get(0)).f54543c;
        if (j10 > 0) {
            long j11 = ((C9344pk) list.get(0)).f54543c;
            C9418rk.m55137b("(%-4d ms) %s", Long.valueOf(j10), str);
            for (C9344pk c9344pk : list) {
                long j12 = c9344pk.f54543c;
                C9418rk.m55137b("(+%-4d) [%2d] %s", Long.valueOf(j12 - j11), Long.valueOf(c9344pk.f54542b), c9344pk.f54541a);
                j11 = j12;
            }
        }
    }

    public final void finalize() throws Throwable {
        if (this.f55036b) {
            return;
        }
        m54719b("Request on the loose");
        C9418rk.m55138c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }
}
