package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.v2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9549v2 implements InterfaceC9514u4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hw5 f58294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f58295b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f58296c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C8768a3 f58297d;

    public C9549v2(C8768a3 c8768a3, hw5 hw5Var, int i10, long j10) {
        this.f58294a = hw5Var;
        this.f58295b = i10;
        this.f58296c = j10;
        Objects.requireNonNull(c8768a3);
        this.f58297d = c8768a3;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9514u4
    /* JADX INFO: renamed from: a */
    public final void mo47564a(long j10) {
        this.f58297d.m45950J1(this.f58294a, this.f58295b, this.f58296c, j10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9514u4
    /* JADX INFO: renamed from: p */
    public final void mo47565p() {
        this.f58297d.m45944G1(this.f58294a, this.f58295b, this.f58296c);
    }
}
