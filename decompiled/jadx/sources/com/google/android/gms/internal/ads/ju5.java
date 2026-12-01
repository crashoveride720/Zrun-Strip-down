package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ju5 {

    /* JADX INFO: renamed from: a */
    public Exception f50996a;

    /* JADX INFO: renamed from: b */
    public long f50997b;

    /* JADX INFO: renamed from: c */
    public long f50998c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ku5 f50999d;

    public ju5(ku5 ku5Var) {
        Objects.requireNonNull(ku5Var);
        this.f50999d = ku5Var;
        this.f50997b = -9223372036854775807L;
        this.f50998c = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: a */
    public final void m51488a(Exception exc) throws Exception {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f50996a == null) {
            this.f50996a = exc;
        }
        if (this.f50997b == -9223372036854775807L && !ot5.m54008a()) {
            this.f50997b = 200 + jElapsedRealtime;
        }
        long j10 = this.f50997b;
        if (j10 == -9223372036854775807L || jElapsedRealtime < j10) {
            this.f50998c = jElapsedRealtime + 50;
            return;
        }
        Exception exc2 = this.f50996a;
        if (exc2 != exc) {
            exc2.addSuppressed(exc);
        }
        Exception exc3 = this.f50996a;
        m51490c();
        throw exc3;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m51489b() {
        if (this.f50996a == null) {
            return false;
        }
        return ot5.m54008a() || SystemClock.elapsedRealtime() < this.f50998c;
    }

    /* JADX INFO: renamed from: c */
    public final void m51490c() {
        this.f50996a = null;
        this.f50997b = -9223372036854775807L;
        this.f50998c = -9223372036854775807L;
    }
}
