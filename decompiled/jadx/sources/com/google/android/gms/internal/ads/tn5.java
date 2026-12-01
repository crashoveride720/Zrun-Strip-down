package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class tn5 implements im5 {

    /* JADX INFO: renamed from: a */
    public boolean f57101a;

    /* JADX INFO: renamed from: b */
    public long f57102b;

    /* JADX INFO: renamed from: c */
    public long f57103c;

    /* JADX INFO: renamed from: d */
    public C8972fl f57104d = C8972fl.f47643d;

    public tn5(zp1 zp1Var) {
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: I0 */
    public final C8972fl mo50763I0() {
        return this.f57104d;
    }

    /* JADX INFO: renamed from: a */
    public final void m56213a() {
        if (this.f57101a) {
            return;
        }
        this.f57103c = SystemClock.elapsedRealtime();
        this.f57101a = true;
    }

    /* JADX INFO: renamed from: b */
    public final void m56214b() {
        if (this.f57101a) {
            m56215c(mo50764e());
            this.f57101a = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m56215c(long j10) {
        this.f57102b = j10;
        if (this.f57101a) {
            this.f57103c = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: e */
    public final long mo50764e() {
        long j10 = this.f57102b;
        if (!this.f57101a) {
            return j10;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f57103c;
        C8972fl c8972fl = this.f57104d;
        return j10 + (c8972fl.f47644a == 1.0f ? m93.m52699T(jElapsedRealtime) : c8972fl.m49361a(jElapsedRealtime));
    }

    @Override // com.google.android.gms.internal.ads.im5
    /* JADX INFO: renamed from: u */
    public final void mo50765u(C8972fl c8972fl) {
        if (this.f57101a) {
            m56215c(mo50764e());
        }
        this.f57104d = c8972fl;
    }
}
