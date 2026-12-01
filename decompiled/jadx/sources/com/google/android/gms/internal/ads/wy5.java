package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class wy5 extends C9323p0 {

    /* JADX INFO: renamed from: b */
    public final C9691yw f59425b;

    public wy5(InterfaceC9248n0 interfaceC9248n0, C9691yw c9691yw) {
        super(interfaceC9248n0);
        this.f59425b = c9691yw;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: b */
    public final lv5 mo50507b(int i10) {
        return this.f59425b.m58391a(m54065a().mo50508c(i10));
    }

    @Override // com.google.android.gms.internal.ads.C9323p0
    public final boolean equals(Object obj) {
        if (super.equals(obj) && (obj instanceof wy5)) {
            return this.f59425b.equals(((wy5) obj).f59425b);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.C9323p0
    public final int hashCode() {
        return (super.hashCode() * 31) + this.f59425b.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: k */
    public final C9691yw mo50510k() {
        return this.f59425b;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9248n0
    public final lv5 zzc() {
        return this.f59425b.m58391a(m54065a().mo50506H0());
    }
}
