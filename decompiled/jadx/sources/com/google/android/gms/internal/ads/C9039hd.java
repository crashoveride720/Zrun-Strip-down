package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hd */
/* JADX INFO: loaded from: classes4.dex */
public final class C9039hd implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public InterfaceC8919e6 f49209a;

    /* JADX INFO: renamed from: b */
    public AbstractC9299od f49210b;

    /* JADX INFO: renamed from: c */
    public boolean f49211c;

    static {
        int i10 = C9002gd.f48275a;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m50313b(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        C9112jd c9112jd = new C9112jd();
        if (c9112jd.m51262c(interfaceC8845c6, true) && (c9112jd.f50718a & 2) == 2) {
            int iMin = Math.min(c9112jd.f50722e, 8);
            rq2 rq2Var = new rq2(iMin);
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, iMin);
            rq2Var.m55238G(0);
            if (rq2Var.m55234C() >= 5 && rq2Var.m55249R() == 127 && rq2Var.m55256Y() == 1179402563) {
                this.f49210b = new C8964fd();
            } else {
                rq2Var.m55238G(0);
                try {
                    if (jm4.m51410c(1, rq2Var, true)) {
                        this.f49210b = new C9374qd();
                    } else {
                        rq2Var.m55238G(0);
                        if (C9187ld.m52267j(rq2Var)) {
                            this.f49210b = new C9187ld();
                        }
                    }
                } catch (C8896dj unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        AbstractC9299od abstractC9299od = this.f49210b;
        if (abstractC9299od != null) {
            abstractC9299od.m53802e(j10, j11);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        try {
            return m50313b(interfaceC8845c6);
        } catch (C8896dj unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        this.f49209a.getClass();
        if (this.f49210b == null) {
            if (!m50313b(interfaceC8845c6)) {
                throw C8896dj.m48237b("Failed to determine bitstream type", null);
            }
            interfaceC8845c6.mo47642K0();
        }
        if (!this.f49211c) {
            InterfaceC9293o7 interfaceC9293o7Mo46052y = this.f49209a.mo46052y(0, 1);
            this.f49209a.mo46051w();
            this.f49210b.m53801d(this.f49209a, interfaceC9293o7Mo46052y);
            this.f49211c = true;
        }
        return this.f49210b.m53803f(interfaceC8845c6, c8810b7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f49209a = interfaceC8919e6;
    }
}
