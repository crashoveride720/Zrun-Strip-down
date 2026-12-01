package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.k8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9144k8 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: d */
    public InterfaceC8919e6 f51209d;

    /* JADX INFO: renamed from: e */
    public InterfaceC9293o7 f51210e;

    /* JADX INFO: renamed from: g */
    public C9524ue f51212g;

    /* JADX INFO: renamed from: h */
    public C9292o6 f51213h;

    /* JADX INFO: renamed from: i */
    public int f51214i;

    /* JADX INFO: renamed from: j */
    public int f51215j;

    /* JADX INFO: renamed from: k */
    public C9072i8 f51216k;

    /* JADX INFO: renamed from: l */
    public int f51217l;

    /* JADX INFO: renamed from: m */
    public long f51218m;

    /* JADX INFO: renamed from: a */
    public final byte[] f51206a = new byte[42];

    /* JADX INFO: renamed from: b */
    public final rq2 f51207b = new rq2(new byte[32768], 0);

    /* JADX INFO: renamed from: c */
    public final C9032h6 f51208c = new C9032h6();

    /* JADX INFO: renamed from: f */
    public int f51211f = 0;

    static {
        int i10 = C9107j8.f50667a;
    }

    public C9144k8(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        if (j10 == 0) {
            this.f51211f = 0;
        } else {
            C9072i8 c9072i8 = this.f51216k;
            if (c9072i8 != null) {
                c9072i8.m53272b(j11);
            }
        }
        this.f51218m = j11 != 0 ? -1L : 0L;
        this.f51217l = 0;
        this.f51207b.m55279z(0);
    }

    /* JADX INFO: renamed from: b */
    public final long m51693b(rq2 rq2Var, boolean z10) {
        boolean zM50611a;
        this.f51213h.getClass();
        int iM55237F = rq2Var.m55237F();
        while (iM55237F <= rq2Var.m55235D() - 16) {
            rq2Var.m55238G(iM55237F);
            C9292o6 c9292o6 = this.f51213h;
            int i10 = this.f51215j;
            C9032h6 c9032h6 = this.f51208c;
            if (C9070i6.m50611a(rq2Var, c9292o6, i10, c9032h6)) {
                rq2Var.m55238G(iM55237F);
                return c9032h6.f49110a;
            }
            iM55237F++;
        }
        if (!z10) {
            rq2Var.m55238G(iM55237F);
            return -1L;
        }
        while (iM55237F <= rq2Var.m55235D() - this.f51214i) {
            rq2Var.m55238G(iM55237F);
            try {
                zM50611a = C9070i6.m50611a(rq2Var, this.f51213h, this.f51215j, this.f51208c);
            } catch (IndexOutOfBoundsException unused) {
                zM50611a = false;
            }
            if (rq2Var.m55237F() <= rq2Var.m55235D() && zM50611a) {
                rq2Var.m55238G(iM55237F);
                return this.f51208c.f49110a;
            }
            iM55237F++;
        }
        rq2Var.m55238G(rq2Var.m55235D());
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        C9142k6.m51664a(interfaceC8845c6, false, false);
        rq2 rq2Var = new rq2(4);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
        return rq2Var.m55256Y() == 1716281667;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        boolean zM51665b;
        C9292o6 c9292o6;
        InterfaceC8920e7 c8884d7;
        boolean z10;
        int i10 = this.f51211f;
        if (i10 == 0) {
            interfaceC8845c6.mo47642K0();
            long jMo47643M0 = interfaceC8845c6.mo47643M0();
            C9524ue c9524ueM51664a = C9142k6.m51664a(interfaceC8845c6, true, false);
            interfaceC8845c6.mo47654c((int) (interfaceC8845c6.mo47643M0() - jMo47643M0));
            this.f51212g = c9524ueM51664a;
            this.f51211f = 1;
            return 0;
        }
        if (i10 == 1) {
            interfaceC8845c6.mo47651Y0(this.f51206a, 0, 42);
            interfaceC8845c6.mo47642K0();
            this.f51211f = 2;
            return 0;
        }
        if (i10 == 2) {
            rq2 rq2Var = new rq2(4);
            interfaceC8845c6.mo47650X0(rq2Var.m55239H(), 0, 4);
            if (rq2Var.m55256Y() != 1716281667) {
                throw C8896dj.m48237b("Failed to read FLAC stream marker.", null);
            }
            this.f51211f = 3;
            return 0;
        }
        if (i10 == 3) {
            C9105j6 c9105j6 = new C9105j6(this.f51213h);
            do {
                zM51665b = C9142k6.m51665b(interfaceC8845c6, c9105j6, false);
                c9292o6 = c9105j6.f50649a;
                String str = m93.f52494a;
                this.f51213h = c9292o6;
            } while (!zM51665b);
            c9292o6.getClass();
            this.f51214i = Math.max(c9292o6.f53680c, 6);
            lv5 lv5VarM53745c = this.f51213h.m53745c(this.f51206a, this.f51212g);
            InterfaceC9293o7 interfaceC9293o7 = this.f51210e;
            gt5 gt5VarM52485a = lv5VarM53745c.m52485a();
            gt5VarM52485a.m50020t0("audio/flac");
            interfaceC9293o7.mo47478b(gt5VarM52485a.m50013q());
            this.f51210e.mo53749c(this.f51213h.m53743a());
            this.f51211f = 4;
            return 0;
        }
        if (i10 == 4) {
            interfaceC8845c6.mo47642K0();
            rq2 rq2Var2 = new rq2(2);
            interfaceC8845c6.mo47651Y0(rq2Var2.m55239H(), 0, 2);
            int iM55250S = rq2Var2.m55250S();
            if ((iM55250S >> 2) != 16382) {
                interfaceC8845c6.mo47642K0();
                throw C8896dj.m48237b("First frame does not start with sync code.", null);
            }
            interfaceC8845c6.mo47642K0();
            this.f51215j = iM55250S;
            InterfaceC8919e6 interfaceC8919e6 = this.f51209d;
            String str2 = m93.f52494a;
            long jMo47644O0 = interfaceC8845c6.mo47644O0();
            long jMo47645P0 = interfaceC8845c6.mo47645P0();
            C9292o6 c9292o7 = this.f51213h;
            c9292o7.getClass();
            C9255n6 c9255n6 = c9292o7.f53688k;
            if (c9255n6 != null && c9255n6.f53139a.length > 0) {
                c8884d7 = new C9180l6(c9292o7, jMo47644O0);
            } else if (jMo47645P0 == -1 || c9292o7.f53687j <= 0) {
                c8884d7 = new C8884d7(c9292o7.m53743a(), 0L);
            } else {
                C9072i8 c9072i8 = new C9072i8(c9292o7, this.f51215j, jMo47644O0, jMo47645P0);
                this.f51216k = c9072i8;
                c8884d7 = c9072i8.m53271a();
            }
            interfaceC8919e6.mo46053z(c8884d7);
            this.f51211f = 5;
            return 0;
        }
        this.f51210e.getClass();
        C9292o6 c9292o8 = this.f51213h;
        c9292o8.getClass();
        C9072i8 c9072i9 = this.f51216k;
        if (c9072i9 != null && c9072i9.m53273c()) {
            return c9072i9.m53274d(interfaceC8845c6, c8810b7);
        }
        if (this.f51218m == -1) {
            this.f51218m = C9070i6.m50612b(interfaceC8845c6, c9292o8);
            return 0;
        }
        rq2 rq2Var3 = this.f51207b;
        int iM55235D = rq2Var3.m55235D();
        if (iM55235D < 32768) {
            int iMo46821U0 = interfaceC8845c6.mo46821U0(rq2Var3.m55239H(), iM55235D, 32768 - iM55235D);
            z10 = iMo46821U0 == -1;
            if (!z10) {
                rq2Var3.m55236E(iM55235D + iMo46821U0);
            } else if (rq2Var3.m55234C() == 0) {
                m51694g();
                return -1;
            }
        } else {
            z10 = false;
        }
        int iM55237F = rq2Var3.m55237F();
        int i11 = this.f51217l;
        int i12 = this.f51214i;
        if (i11 < i12) {
            rq2Var3.m55241J(Math.min(i12 - i11, rq2Var3.m55234C()));
        }
        long jM51693b = m51693b(rq2Var3, z10);
        int iM55237F2 = rq2Var3.m55237F() - iM55237F;
        rq2Var3.m55238G(iM55237F);
        this.f51210e.mo49521a(rq2Var3, iM55237F2);
        this.f51217l += iM55237F2;
        if (jM51693b != -1) {
            m51694g();
            this.f51217l = 0;
            this.f51218m = jM51693b;
        }
        int length = rq2Var3.m55239H().length - rq2Var3.m55235D();
        if (rq2Var3.m55234C() >= 16 || length >= 16) {
            return 0;
        }
        int iM55234C = rq2Var3.m55234C();
        System.arraycopy(rq2Var3.m55239H(), rq2Var3.m55237F(), rq2Var3.m55239H(), 0, iM55234C);
        rq2Var3.m55238G(0);
        rq2Var3.m55236E(iM55234C);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f51209d = interfaceC8919e6;
        this.f51210e = interfaceC8919e6.mo46052y(0, 1);
        interfaceC8919e6.mo46051w();
    }

    /* JADX INFO: renamed from: g */
    public final void m51694g() {
        long j10 = this.f51218m * 1000000;
        C9292o6 c9292o6 = this.f51213h;
        String str = m93.f52494a;
        this.f51210e.mo47479e(j10 / ((long) c9292o6.f53682e), 1, this.f51217l, 0, null);
    }
}
