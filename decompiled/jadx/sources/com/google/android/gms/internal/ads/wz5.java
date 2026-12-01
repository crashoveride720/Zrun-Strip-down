package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes4.dex */
public final class wz5 implements InterfaceC9622x0 {

    /* JADX INFO: renamed from: a */
    public long f59442a;

    /* JADX INFO: renamed from: b */
    public long f59443b;

    /* JADX INFO: renamed from: c */
    public C9584w0 f59444c;

    /* JADX INFO: renamed from: d */
    public wz5 f59445d;

    public wz5(long j10, int i10) {
        m57652a(j10, 65536);
    }

    /* JADX INFO: renamed from: a */
    public final void m57652a(long j10, int i10) {
        g64.m49637h(this.f59444c == null);
        this.f59442a = j10;
        this.f59443b = j10 + PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
    }

    /* JADX INFO: renamed from: b */
    public final int m57653b(long j10) {
        long j11 = j10 - this.f59442a;
        int i10 = this.f59444c.f58835b;
        return (int) j11;
    }

    /* JADX INFO: renamed from: c */
    public final wz5 m57654c() {
        this.f59444c = null;
        wz5 wz5Var = this.f59445d;
        this.f59445d = null;
        return wz5Var;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9622x0
    /* JADX INFO: renamed from: i */
    public final InterfaceC9622x0 mo57655i() {
        wz5 wz5Var = this.f59445d;
        if (wz5Var == null || wz5Var.f59444c == null) {
            return null;
        }
        return wz5Var;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9622x0
    /* JADX INFO: renamed from: j */
    public final C9584w0 mo57656j() {
        C9584w0 c9584w0 = this.f59444c;
        c9584w0.getClass();
        return c9584w0;
    }
}
