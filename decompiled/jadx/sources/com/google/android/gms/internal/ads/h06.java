package com.google.android.gms.internal.ads;

import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class h06 extends AbstractC9653xv {

    /* JADX INFO: renamed from: g */
    public static final Object f49050g = new Object();

    /* JADX INFO: renamed from: b */
    public final long f49051b;

    /* JADX INFO: renamed from: c */
    public final long f49052c;

    /* JADX INFO: renamed from: d */
    public final boolean f49053d;

    /* JADX INFO: renamed from: e */
    public final C9332p9 f49054e;

    /* JADX INFO: renamed from: f */
    public final C9178l4 f49055f;

    static {
        qz5 qz5Var = new qz5();
        qz5Var.m54901a("SinglePeriodTimeline");
        qz5Var.m54902b(Uri.EMPTY);
        qz5Var.m54903c();
    }

    public h06(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, C9332p9 c9332p9, C9178l4 c9178l4) {
        this.f49051b = j13;
        this.f49052c = j14;
        this.f49053d = z10;
        c9332p9.getClass();
        this.f49054e = c9332p9;
        this.f49055f = c9178l4;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: a */
    public final int mo47985a() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: b */
    public final C9615wu mo47403b(int i10, C9615wu c9615wu, long j10) {
        g64.m49641l(i10, 1, "index");
        boolean z10 = this.f49053d;
        c9615wu.m57604a(C9615wu.f59351o, this.f49054e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, z10, false, this.f49055f, 0L, this.f49052c, 0, 0, 0L);
        return c9615wu;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: c */
    public final int mo47986c() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: d */
    public final C9539ut mo47404d(int i10, C9539ut c9539ut, boolean z10) {
        g64.m49641l(i10, 1, "index");
        c9539ut.m56693a(null, z10 ? f49050g : null, 0, this.f49051b, 0L, wj0.f59116e, false);
        return c9539ut;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: e */
    public final int mo47405e(Object obj) {
        return f49050g.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9653xv
    /* JADX INFO: renamed from: f */
    public final Object mo47406f(int i10) {
        g64.m49641l(i10, 1, "index");
        return f49050g;
    }
}
