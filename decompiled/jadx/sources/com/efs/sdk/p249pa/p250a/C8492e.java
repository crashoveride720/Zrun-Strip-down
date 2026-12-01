package com.efs.sdk.p249pa.p250a;

import android.os.SystemClock;
import android.util.Printer;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: renamed from: com.efs.sdk.pa.a.e */
/* JADX INFO: loaded from: classes3.dex */
final class C8492e implements Printer {

    /* JADX INFO: renamed from: f */
    private long f41382f;

    /* JADX INFO: renamed from: b */
    private boolean f41378b = false;

    /* JADX INFO: renamed from: c */
    private String f41379c = null;

    /* JADX INFO: renamed from: d */
    private long f41380d = -1;

    /* JADX INFO: renamed from: e */
    private long f41381e = -1;

    /* JADX INFO: renamed from: a */
    Vector<InterfaceC8491d> f41377a = new Vector<>();

    @Override // android.util.Printer
    public final void println(String str) {
        if (str.startsWith(">")) {
            this.f41380d = SystemClock.elapsedRealtime();
            this.f41381e = SystemClock.currentThreadTimeMillis();
            this.f41379c = str;
            this.f41378b = true;
            Iterator<InterfaceC8491d> it = this.f41377a.iterator();
            while (it.hasNext()) {
                it.next();
            }
            return;
        }
        if (this.f41378b && str.startsWith("<")) {
            this.f41378b = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f41380d;
            if (jElapsedRealtime > this.f41382f) {
                long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis() - this.f41381e;
                Iterator<InterfaceC8491d> it2 = this.f41377a.iterator();
                while (it2.hasNext()) {
                    it2.next().mo44791a(this.f41379c, jElapsedRealtime, jCurrentThreadTimeMillis);
                }
            }
        }
    }
}
