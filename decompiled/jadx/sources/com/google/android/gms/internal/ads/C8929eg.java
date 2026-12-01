package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.eg */
/* JADX INFO: loaded from: classes4.dex */
public final class C8929eg implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: a */
    public final C8967fg f46936a = new C8967fg(null, 0, "audio/ac4");

    /* JADX INFO: renamed from: b */
    public final rq2 f46937b = new rq2(16384);

    /* JADX INFO: renamed from: c */
    public boolean f46938c;

    static {
        int i10 = C8893dg.f45933a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f46938c = false;
        this.f46936a.mo46238k();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        int i10;
        rq2 rq2Var = new rq2(10);
        int i11 = 0;
        while (true) {
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 10);
            rq2Var.m55238G(0);
            if (rq2Var.m55254W() != 4801587) {
                break;
            }
            rq2Var.m55241J(3);
            int iM55263g = rq2Var.m55263g();
            i11 += iM55263g + 10;
            interfaceC8845c6.mo47646S0(iM55263g);
        }
        interfaceC8845c6.mo47642K0();
        interfaceC8845c6.mo47646S0(i11);
        int i12 = 0;
        int i13 = i11;
        while (true) {
            int i14 = 7;
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 7);
            rq2Var.m55238G(0);
            int iM55250S = rq2Var.m55250S();
            if (iM55250S == 44096 || iM55250S == 44097) {
                i12++;
                if (i12 >= 4) {
                    return true;
                }
                byte[] bArrM55239H = rq2Var.m55239H();
                int[] iArr = C8882d5.f45718a;
                if (bArrM55239H.length < 7) {
                    i10 = -1;
                } else {
                    int i15 = ((bArrM55239H[2] & 255) << 8) | (bArrM55239H[3] & 255);
                    if (i15 == 65535) {
                        i15 = ((bArrM55239H[4] & 255) << 16) | ((bArrM55239H[5] & 255) << 8) | (bArrM55239H[6] & 255);
                    } else {
                        i14 = 4;
                    }
                    if (iM55250S == 44097) {
                        i14 += 2;
                    }
                    i10 = i15 + i14;
                }
                if (i10 == -1) {
                    return false;
                }
                interfaceC8845c6.mo47646S0(i10 - 7);
            } else {
                interfaceC8845c6.mo47642K0();
                i13++;
                if (i13 - i11 >= 8192) {
                    return false;
                }
                interfaceC8845c6.mo47646S0(i13);
                i12 = 0;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        rq2 rq2Var = this.f46937b;
        int iMo46821U0 = interfaceC8845c6.mo46821U0(rq2Var.m55239H(), 0, 16384);
        if (iMo46821U0 == -1) {
            return -1;
        }
        rq2Var.m55238G(0);
        rq2Var.m55236E(iMo46821U0);
        if (!this.f46938c) {
            this.f46936a.mo46236b(0L, 4);
            this.f46938c = true;
        }
        this.f46936a.mo46235a(rq2Var);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f46936a.mo46237c(interfaceC8919e6, new C8857ci(Integer.MIN_VALUE, 0, 1));
        interfaceC8919e6.mo46051w();
        interfaceC8919e6.mo46053z(new C8884d7(-9223372036854775807L, 0L));
    }
}
