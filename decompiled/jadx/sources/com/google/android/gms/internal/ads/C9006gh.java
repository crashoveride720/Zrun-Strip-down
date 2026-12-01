package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gh */
/* JADX INFO: loaded from: classes4.dex */
public final class C9006gh implements InterfaceC8895di {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9227mg f48323a;

    /* JADX INFO: renamed from: b */
    public final gl2 f48324b = new gl2(new byte[10], 10);

    /* JADX INFO: renamed from: c */
    public int f48325c = 0;

    /* JADX INFO: renamed from: d */
    public int f48326d;

    /* JADX INFO: renamed from: e */
    public k63 f48327e;

    /* JADX INFO: renamed from: f */
    public boolean f48328f;

    /* JADX INFO: renamed from: g */
    public boolean f48329g;

    /* JADX INFO: renamed from: h */
    public boolean f48330h;

    /* JADX INFO: renamed from: i */
    public int f48331i;

    /* JADX INFO: renamed from: j */
    public int f48332j;

    /* JADX INFO: renamed from: k */
    public boolean f48333k;

    public C9006gh(InterfaceC9227mg interfaceC9227mg) {
        this.f48323a = interfaceC9227mg;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8895di
    /* JADX INFO: renamed from: a */
    public final void mo48230a(rq2 rq2Var, int i10) throws C8896dj {
        int i11;
        int i12;
        long jM51673e;
        this.f48327e.getClass();
        int i13 = -1;
        int i14 = 2;
        if ((i10 & 1) != 0) {
            int i15 = this.f48325c;
            if (i15 != 0 && i15 != 1) {
                if (i15 != 2) {
                    int i16 = this.f48332j;
                    if (i16 != -1) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i16).length() + 48);
                        sb2.append("Unexpected start indicator: expected ");
                        sb2.append(i16);
                        sb2.append(" more bytes");
                        t82.m56035c("PesReader", sb2.toString());
                    }
                    this.f48323a.mo52281G0();
                } else {
                    t82.m56035c("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (rq2Var.m55235D() == 0) {
                this.f48323a.mo51791M0();
            }
            m49723d(1);
        }
        int i17 = i10;
        while (rq2Var.m55234C() > 0) {
            int i18 = this.f48325c;
            if (i18 != 0) {
                if (i18 != 1) {
                    if (i18 != i14) {
                        int iM55234C = rq2Var.m55234C();
                        int i19 = this.f48332j;
                        int i20 = i19 != i13 ? iM55234C - i19 : 0;
                        if (i20 > 0) {
                            iM55234C -= i20;
                            rq2Var.m55236E(rq2Var.m55237F() + iM55234C);
                        }
                        InterfaceC9227mg interfaceC9227mg = this.f48323a;
                        interfaceC9227mg.mo46235a(rq2Var);
                        int i21 = this.f48332j;
                        if (i21 != i13) {
                            int i22 = i21 - iM55234C;
                            this.f48332j = i22;
                            if (i22 == 0) {
                                interfaceC9227mg.mo52281G0();
                                m49723d(1);
                            }
                        }
                    } else {
                        int iMin = Math.min(10, this.f48331i);
                        gl2 gl2Var = this.f48324b;
                        if (m49724e(rq2Var, gl2Var.f48403a, iMin) && m49724e(rq2Var, null, this.f48331i)) {
                            gl2Var.m49762f(0);
                            if (this.f48328f) {
                                gl2Var.m49764h(4);
                                long jM49766j = gl2Var.m49766j(3);
                                gl2Var.m49764h(1);
                                int iM49766j = gl2Var.m49766j(15) << 15;
                                gl2Var.m49764h(1);
                                long jM49766j2 = gl2Var.m49766j(15);
                                gl2Var.m49764h(1);
                                if (!this.f48330h && this.f48329g) {
                                    gl2Var.m49764h(4);
                                    long jM49766j3 = ((long) gl2Var.m49766j(3)) << 30;
                                    gl2Var.m49764h(1);
                                    int iM49766j2 = gl2Var.m49766j(15) << 15;
                                    gl2Var.m49764h(1);
                                    long jM49766j4 = gl2Var.m49766j(15);
                                    gl2Var.m49764h(1);
                                    this.f48327e.m51673e(jM49766j3 | ((long) iM49766j2) | jM49766j4);
                                    this.f48330h = true;
                                }
                                jM51673e = this.f48327e.m51673e(jM49766j2 | (jM49766j << 30) | ((long) iM49766j));
                            } else {
                                jM51673e = -9223372036854775807L;
                            }
                            i17 |= true != this.f48333k ? 0 : 4;
                            this.f48323a.mo46236b(jM51673e, i17);
                            m49723d(3);
                            i13 = -1;
                            i14 = 2;
                        }
                    }
                    i11 = i14;
                } else {
                    gl2 gl2Var2 = this.f48324b;
                    if (m49724e(rq2Var, gl2Var2.f48403a, 9)) {
                        gl2Var2.m49762f(0);
                        int iM49766j3 = gl2Var2.m49766j(24);
                        if (iM49766j3 != 1) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(iM49766j3).length() + 30);
                            sb3.append("Unexpected start code prefix: ");
                            sb3.append(iM49766j3);
                            t82.m56035c("PesReader", sb3.toString());
                            i13 = -1;
                            this.f48332j = -1;
                            i12 = 0;
                            i11 = 2;
                        } else {
                            gl2Var2.m49764h(8);
                            int iM49766j4 = gl2Var2.m49766j(16);
                            gl2Var2.m49764h(5);
                            this.f48333k = gl2Var2.m49765i();
                            i11 = 2;
                            gl2Var2.m49764h(2);
                            this.f48328f = gl2Var2.m49765i();
                            this.f48329g = gl2Var2.m49765i();
                            gl2Var2.m49764h(6);
                            int iM49766j5 = gl2Var2.m49766j(8);
                            this.f48331i = iM49766j5;
                            if (iM49766j4 == 0) {
                                this.f48332j = -1;
                                i13 = -1;
                            } else {
                                int i23 = (iM49766j4 - 3) - iM49766j5;
                                this.f48332j = i23;
                                if (i23 < 0) {
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(i23).length() + 36);
                                    sb4.append("Found negative packet payload size: ");
                                    sb4.append(i23);
                                    t82.m56035c("PesReader", sb4.toString());
                                    i13 = -1;
                                    this.f48332j = -1;
                                } else {
                                    i13 = -1;
                                }
                            }
                            i12 = 2;
                        }
                        m49723d(i12);
                    } else {
                        i13 = -1;
                        i11 = 2;
                    }
                }
            } else {
                i11 = i14;
                rq2Var.m55241J(rq2Var.m55234C());
            }
            i14 = i11;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8895di
    /* JADX INFO: renamed from: b */
    public final void mo48231b(k63 k63Var, InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        this.f48327e = k63Var;
        this.f48323a.mo46237c(interfaceC8919e6, c8857ci);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m49722c(boolean z10) {
        int i10 = this.f48325c;
        if (i10 == 3) {
            if (this.f48332j != -1) {
                return false;
            }
        } else if (i10 != 1) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m49723d(int i10) {
        this.f48325c = i10;
        this.f48326d = 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m49724e(rq2 rq2Var, byte[] bArr, int i10) {
        int iMin = Math.min(rq2Var.m55234C(), i10 - this.f48326d);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            rq2Var.m55241J(iMin);
        } else {
            rq2Var.m55243L(bArr, this.f48326d, iMin);
        }
        int i11 = this.f48326d + iMin;
        this.f48326d = i11;
        return i11 == i10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8895di
    /* JADX INFO: renamed from: p */
    public final void mo48232p() {
        this.f48325c = 0;
        this.f48326d = 0;
        this.f48330h = false;
        this.f48323a.mo46238k();
    }
}
