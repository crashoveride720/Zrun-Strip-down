package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.l7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9181l7 implements InterfaceC8919e6 {

    /* JADX INFO: renamed from: a */
    public final long f51873a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8919e6 f51874b;

    public C9181l7(long j10, InterfaceC8919e6 interfaceC8919e6) {
        this.f51873a = j10;
        this.f51874b = interfaceC8919e6;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long m52154a() {
        return this.f51873a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8919e6
    /* JADX INFO: renamed from: w */
    public final void mo46051w() {
        this.f51874b.mo46051w();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8919e6
    /* JADX INFO: renamed from: y */
    public final InterfaceC9293o7 mo46052y(int i10, int i11) {
        return this.f51874b.mo46052y(i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8919e6
    /* JADX INFO: renamed from: z */
    public final void mo46053z(InterfaceC8920e7 interfaceC8920e7) {
        this.f51874b.mo46053z(new C9143k7(this, interfaceC8920e7, interfaceC8920e7));
    }
}
