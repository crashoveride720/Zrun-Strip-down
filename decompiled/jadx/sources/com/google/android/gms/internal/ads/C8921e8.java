package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.e8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8921e8 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public final rq2 f46810a = new rq2(4);

    /* JADX INFO: renamed from: b */
    public final C8996g7 f46811b = new C8996g7(-1, -1, "image/avif");

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f46811b.mo46837a(j10, j11);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m48589b(InterfaceC8845c6 interfaceC8845c6, int i10) throws IOException {
        rq2 rq2Var = this.f46810a;
        rq2Var.m55279z(4);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
        return rq2Var.m55256Y() == ((long) i10);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        interfaceC8845c6.mo47646S0(4);
        return m48589b(interfaceC8845c6, 1718909296) && m48589b(interfaceC8845c6, 1635150182);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        return this.f46811b.mo46839d(interfaceC8845c6, c8810b7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f46811b.mo46841f(interfaceC8919e6);
    }
}
