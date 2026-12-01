package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class bo2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18466e f44609a;

    /* JADX INFO: renamed from: b */
    public final t53 f44610b;

    /* JADX INFO: renamed from: c */
    public final long f44611c;

    public bo2(InterfaceC18466e interfaceC18466e, t53 t53Var, long j10) {
        this.f44609a = interfaceC18466e;
        this.f44610b = t53Var;
        this.f44611c = j10;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return jf4.m51318a(new co2(this.f44610b, this.f44609a.mo89628b(), this.f44611c));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 4;
    }
}
