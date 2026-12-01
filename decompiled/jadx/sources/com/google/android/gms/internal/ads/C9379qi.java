package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qi */
/* JADX INFO: loaded from: classes4.dex */
public final class C9379qi implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public final rq2 f54998a = new rq2(4);

    /* JADX INFO: renamed from: b */
    public final C8996g7 f54999b = new C8996g7(-1, -1, "image/webp");

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f54999b.mo46837a(j10, j11);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        rq2 rq2Var = this.f54998a;
        rq2Var.m55279z(4);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
        if (rq2Var.m55256Y() != 1380533830) {
            return false;
        }
        interfaceC8845c6.mo47646S0(4);
        rq2Var.m55279z(4);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
        return rq2Var.m55256Y() == 1464156752;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        return this.f54999b.mo46839d(interfaceC8845c6, c8810b7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f54999b.mo46841f(interfaceC8919e6);
    }
}
