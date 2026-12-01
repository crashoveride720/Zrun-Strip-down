package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9042hg implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: c */
    public final rq2 f49250c;

    /* JADX INFO: renamed from: d */
    public final gl2 f49251d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8919e6 f49252e;

    /* JADX INFO: renamed from: f */
    public long f49253f;

    /* JADX INFO: renamed from: h */
    public boolean f49255h;

    /* JADX INFO: renamed from: i */
    public boolean f49256i;

    /* JADX INFO: renamed from: a */
    public final C9079ig f49248a = new C9079ig(true, null, 0, "audio/mp4a-latm");

    /* JADX INFO: renamed from: b */
    public final rq2 f49249b = new rq2(2048);

    /* JADX INFO: renamed from: g */
    public long f49254g = -1;

    static {
        int i10 = C9005gg.f48312a;
    }

    public C9042hg(int i10) {
        rq2 rq2Var = new rq2(10);
        this.f49250c = rq2Var;
        byte[] bArrM55239H = rq2Var.m55239H();
        this.f49251d = new gl2(bArrM55239H, bArrM55239H.length);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f49255h = false;
        this.f49248a.mo46238k();
        this.f49253f = j11;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        rq2 rq2Var;
        int i10 = 0;
        while (true) {
            rq2Var = this.f49250c;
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
        if (this.f49254g == -1) {
            this.f49254g = i10;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = i10;
        do {
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 2);
            rq2Var.m55238G(0);
            if (C9079ig.m50724d(rq2Var.m55250S())) {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
                gl2 gl2Var = this.f49251d;
                gl2Var.m49762f(14);
                int iM49766j = gl2Var.m49766j(13);
                if (iM49766j <= 6) {
                    i13++;
                    interfaceC8845c6.mo47642K0();
                    interfaceC8845c6.mo47646S0(i13);
                } else {
                    interfaceC8845c6.mo47646S0(iM49766j - 6);
                    i12 += iM49766j;
                }
            } else {
                i13++;
                interfaceC8845c6.mo47642K0();
                interfaceC8845c6.mo47646S0(i13);
            }
            i11 = 0;
            i12 = 0;
        } while (i13 - i10 < 8192);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        this.f49252e.getClass();
        rq2 rq2Var = this.f49249b;
        int iMo46821U0 = interfaceC8845c6.mo46821U0(rq2Var.m55239H(), 0, 2048);
        if (!this.f49256i) {
            this.f49252e.mo46053z(new C8884d7(-9223372036854775807L, 0L));
            this.f49256i = true;
        }
        if (iMo46821U0 == -1) {
            return -1;
        }
        rq2Var.m55238G(0);
        rq2Var.m55236E(iMo46821U0);
        if (!this.f49255h) {
            this.f49248a.mo46236b(this.f49253f, 4);
            this.f49255h = true;
        }
        this.f49248a.mo46235a(rq2Var);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f49252e = interfaceC8919e6;
        this.f49248a.mo46237c(interfaceC8919e6, new C8857ci(Integer.MIN_VALUE, 0, 1));
        interfaceC8919e6.mo46051w();
    }
}
