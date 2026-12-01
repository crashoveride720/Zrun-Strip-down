package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.p0 */
/* JADX INFO: loaded from: classes4.dex */
public class C9323p0 implements InterfaceC9248n0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9248n0 f54150a;

    public C9323p0(InterfaceC9248n0 interfaceC9248n0) {
        this.f54150a = interfaceC9248n0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9248n0
    /* JADX INFO: renamed from: H0 */
    public final int mo50506H0() {
        return this.f54150a.mo50506H0();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC9248n0 m54065a() {
        return this.f54150a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: c */
    public final int mo50508c(int i10) {
        return this.f54150a.mo50508c(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C9323p0) {
            return this.f54150a.equals(((C9323p0) obj).f54150a);
        }
        return false;
    }

    public int hashCode() {
        return this.f54150a.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: i */
    public final int mo50509i() {
        return this.f54150a.mo50509i();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9435s0
    /* JADX INFO: renamed from: r0 */
    public final int mo50511r0(int i10) {
        return this.f54150a.mo50511r0(i10);
    }
}
