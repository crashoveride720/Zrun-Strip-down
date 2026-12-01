package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bg */
/* JADX INFO: loaded from: classes4.dex */
public final class C8819bg implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public final C8855cg f44441a = new C8855cg(null, 0, "audio/ac3");

    /* JADX INFO: renamed from: b */
    public final rq2 f44442b = new rq2(2786);

    /* JADX INFO: renamed from: c */
    public boolean f44443c;

    static {
        int i10 = C8781ag.f42734a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f44443c = false;
        this.f44441a.mo46238k();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        rq2 rq2Var = new rq2(10);
        int i10 = 0;
        while (true) {
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 10);
            rq2Var.m55238G(0);
            if (rq2Var.m55254W() != 4801587) {
                break;
            }
            rq2Var.m55241J(3);
            int iM55263g = rq2Var.m55263g();
            i10 += iM55263g + 10;
            interfaceC8845c6.mo47646S0(iM55263g);
        }
        interfaceC8845c6.mo47642K0();
        interfaceC8845c6.mo47646S0(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 6);
            rq2Var.m55238G(0);
            if (rq2Var.m55250S() != 2935) {
                interfaceC8845c6.mo47642K0();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                interfaceC8845c6.mo47646S0(i12);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iM46023d = C8770a5.m46023d(rq2Var.m55239H());
                if (iM46023d == -1) {
                    return false;
                }
                interfaceC8845c6.mo47646S0(iM46023d - 6);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        rq2 rq2Var = this.f44442b;
        int iMo46821U0 = interfaceC8845c6.mo46821U0(rq2Var.m55239H(), 0, 2786);
        if (iMo46821U0 == -1) {
            return -1;
        }
        rq2Var.m55238G(0);
        rq2Var.m55236E(iMo46821U0);
        if (!this.f44443c) {
            this.f44441a.mo46236b(0L, 4);
            this.f44443c = true;
        }
        this.f44441a.mo46235a(rq2Var);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f44441a.mo46237c(interfaceC8919e6, new C8857ci(Integer.MIN_VALUE, 0, 1));
        interfaceC8919e6.mo46051w();
        interfaceC8919e6.mo46053z(new C8884d7(-9223372036854775807L, 0L));
    }
}
