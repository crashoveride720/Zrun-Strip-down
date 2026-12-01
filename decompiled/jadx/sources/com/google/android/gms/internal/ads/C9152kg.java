package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.kg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9152kg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: a */
    public final rq2 f51365a;

    /* JADX INFO: renamed from: c */
    public final String f51367c;

    /* JADX INFO: renamed from: d */
    public final int f51368d;

    /* JADX INFO: renamed from: f */
    public String f51370f;

    /* JADX INFO: renamed from: g */
    public InterfaceC9293o7 f51371g;

    /* JADX INFO: renamed from: i */
    public int f51373i;

    /* JADX INFO: renamed from: j */
    public int f51374j;

    /* JADX INFO: renamed from: k */
    public int f51375k;

    /* JADX INFO: renamed from: l */
    public long f51376l;

    /* JADX INFO: renamed from: m */
    public lv5 f51377m;

    /* JADX INFO: renamed from: n */
    public int f51378n;

    /* JADX INFO: renamed from: o */
    public int f51379o;

    /* JADX INFO: renamed from: p */
    public int f51380p;

    /* JADX INFO: renamed from: s */
    public boolean f51383s;

    /* JADX INFO: renamed from: v */
    public boolean f51386v;

    /* JADX INFO: renamed from: w */
    public boolean f51387w;

    /* JADX INFO: renamed from: h */
    public int f51372h = 0;

    /* JADX INFO: renamed from: t */
    public long f51384t = -9223372036854775807L;

    /* JADX INFO: renamed from: u */
    public long f51385u = -9223372036854775807L;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f51366b = new AtomicInteger();

    /* JADX INFO: renamed from: q */
    public int f51381q = -1;

    /* JADX INFO: renamed from: r */
    public int f51382r = -1;

    /* JADX INFO: renamed from: e */
    public final String f51369e = "video/mp2t";

    public C9152kg(String str, int i10, int i11, String str2) {
        this.f51365a = new rq2(new byte[i11]);
        this.f51367c = str;
        this.f51368d = i10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: M0 */
    public final void mo51791M0() {
        if (this.f51372h == 7) {
            InterfaceC9293o7 interfaceC9293o7 = this.f51371g;
            interfaceC9293o7.getClass();
            if (this.f51383s) {
                lv5 lv5Var = this.f51377m;
                lv5Var.getClass();
                interfaceC9293o7.mo47478b(lv5Var);
                this.f51383s = false;
            }
            long j10 = this.f51384t;
            if (j10 != -9223372036854775807L) {
                this.f51371g.mo47479e(j10, 1, this.f51379o, 0, null);
                this.f51384t += this.f51376l;
            }
            this.f51379o = 0;
            this.f51373i = 0;
            this.f51375k = 0;
            this.f51374j = 0;
            this.f51372h = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) throws C8896dj {
        int i10;
        int i11;
        int i12;
        byte b10;
        int i13;
        this.f51371g.getClass();
        while (rq2Var.m55234C() > 0) {
            int i14 = 2;
            switch (this.f51372h) {
                case 0:
                    while (rq2Var.m55234C() > 0) {
                        int i15 = this.f51375k << 8;
                        this.f51375k = i15;
                        int iM55249R = i15 | rq2Var.m55249R();
                        this.f51375k = iM55249R;
                        int iM46029b = C8771a6.m46029b(iM55249R);
                        this.f51380p = iM46029b;
                        if (iM46029b != 0) {
                            m51793e(this.f51375k);
                            this.f51375k = 0;
                            if (!this.f51387w || this.f51380p != 2) {
                                int i16 = this.f51380p;
                                if (i16 == 1) {
                                    this.f51387w = false;
                                    i16 = 1;
                                }
                                int i17 = i16;
                                if (i16 != 3 && i16 != 4) {
                                    if (i17 != 1) {
                                        this.f51372h = 2;
                                    } else {
                                        this.f51372h = 1;
                                    }
                                }
                                this.f51372h = 4;
                            }
                            this.f51373i = 0;
                        }
                        break;
                    }
                    break;
                case 1:
                    rq2 rq2Var2 = this.f51365a;
                    if (m51792d(rq2Var, rq2Var2.m55239H(), 18)) {
                        this.f51386v = true;
                        byte[] bArrM55239H = rq2Var2.m55239H();
                        if (this.f51377m == null) {
                            this.f51377m = C8771a6.m46030c(bArrM55239H, this.f51370f, this.f51367c, this.f51368d, this.f51369e, null);
                            this.f51383s = true;
                        }
                        this.f51378n = C8771a6.m46031d(bArrM55239H);
                        byte b11 = bArrM55239H[0];
                        if (b11 != -2) {
                            if (b11 != -1) {
                                if (b11 != 31) {
                                    i12 = (bArrM55239H[4] & 1) << 6;
                                    i10 = (bArrM55239H[5] & 252) >> 2;
                                } else {
                                    i10 = (bArrM55239H[5] & 7) << 4;
                                    b10 = bArrM55239H[6];
                                }
                                this.f51376l = fd4.m49195a(m93.m52700U(((i10 | i12) + 1) * 32, this.f51377m.f52258K));
                                rq2Var2.m55238G(0);
                                this.f51371g.mo49521a(rq2Var2, 18);
                                this.f51372h = 6;
                            } else {
                                i10 = (bArrM55239H[4] & 7) << 4;
                                b10 = bArrM55239H[7];
                            }
                            i11 = b10 & 60;
                        } else {
                            i10 = (bArrM55239H[5] & 1) << 6;
                            i11 = bArrM55239H[4] & 252;
                        }
                        i12 = i11 >> 2;
                        this.f51376l = fd4.m49195a(m93.m52700U(((i10 | i12) + 1) * 32, this.f51377m.f52258K));
                        rq2Var2.m55238G(0);
                        this.f51371g.mo49521a(rq2Var2, 18);
                        this.f51372h = 6;
                        break;
                    }
                    break;
                case 2:
                    rq2 rq2Var3 = this.f51365a;
                    if (m51792d(rq2Var, rq2Var3.m55239H(), 7)) {
                        this.f51381q = C8771a6.m46033f(rq2Var3.m55239H());
                        this.f51372h = 3;
                    }
                    break;
                case 3:
                    rq2 rq2Var4 = this.f51365a;
                    if (m51792d(rq2Var, rq2Var4.m55239H(), this.f51381q)) {
                        C9701z5 c9701z5M46032e = C8771a6.m46032e(rq2Var4.m55239H());
                        m51794f(c9701z5M46032e);
                        this.f51378n = c9701z5M46032e.f60805d;
                        long j10 = c9701z5M46032e.f60806e;
                        if (j10 != -9223372036854775807L) {
                            this.f51376l = j10;
                        }
                        rq2Var4.m55238G(0);
                        this.f51371g.mo49521a(rq2Var4, this.f51381q);
                        this.f51372h = 6;
                    }
                    break;
                case 4:
                    rq2 rq2Var5 = this.f51365a;
                    if (m51792d(rq2Var, rq2Var5.m55239H(), 6)) {
                        int iM46035h = C8771a6.m46035h(rq2Var5.m55239H());
                        this.f51382r = iM46035h;
                        int i18 = this.f51373i;
                        if (i18 > iM46035h) {
                            int i19 = i18 - iM46035h;
                            this.f51373i = i18 - i19;
                            rq2Var.m55238G(rq2Var.m55237F() - i19);
                        }
                        this.f51372h = 5;
                    }
                    break;
                case 5:
                    rq2 rq2Var6 = this.f51365a;
                    if (m51792d(rq2Var, rq2Var6.m55239H(), this.f51382r)) {
                        C9701z5 c9701z5M46034g = C8771a6.m46034g(rq2Var6.m55239H(), this.f51366b);
                        if (this.f51380p == 3) {
                            m51794f(c9701z5M46034g);
                        }
                        this.f51378n = c9701z5M46034g.f60805d;
                        long j11 = c9701z5M46034g.f60806e;
                        if (j11 == -9223372036854775807L) {
                            j11 = 0;
                        }
                        this.f51376l = j11;
                        rq2Var6.m55238G(0);
                        this.f51371g.mo49521a(rq2Var6, this.f51382r);
                        this.f51372h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(rq2Var.m55234C(), this.f51378n - this.f51373i);
                    this.f51371g.mo49521a(rq2Var, iMin);
                    int i20 = this.f51373i + iMin;
                    this.f51373i = i20;
                    int i21 = this.f51378n;
                    if (i20 == i21) {
                        if (this.f51380p != 1) {
                            g64.m49637h(this.f51384t != -9223372036854775807L);
                            int i22 = this.f51378n;
                            int i23 = this.f51380p;
                            if (i23 == 2) {
                                i13 = this.f51379o;
                            } else {
                                i14 = i23;
                                i13 = 0;
                            }
                            int i24 = i22 + i13;
                            long j12 = this.f51384t;
                            this.f51371g.mo47479e(j12, i14 == 4 ? 0 : 1, i24, 0, null);
                            this.f51384t += this.f51376l;
                            long j13 = this.f51385u;
                            if (j13 != -9223372036854775807L) {
                                if (j13 != j12) {
                                    this.f51384t = j13;
                                }
                                this.f51385u = -9223372036854775807L;
                            }
                            this.f51379o = 0;
                            this.f51372h = 0;
                        } else {
                            this.f51379o = i21;
                            this.f51373i = 0;
                            this.f51374j = 0;
                            this.f51372h = 7;
                        }
                    }
                    break;
                default:
                    while (rq2Var.m55234C() > 0 && this.f51373i < 4) {
                        int i25 = this.f51374j << 8;
                        this.f51374j = i25;
                        this.f51374j = i25 | rq2Var.m55249R();
                        this.f51373i++;
                    }
                    if (this.f51373i == 4) {
                        if (C8771a6.m46029b(this.f51374j) != 2) {
                            if (this.f51383s) {
                                InterfaceC9293o7 interfaceC9293o7 = this.f51371g;
                                lv5 lv5Var = this.f51377m;
                                lv5Var.getClass();
                                interfaceC9293o7.mo47478b(lv5Var);
                                this.f51383s = false;
                            }
                            g64.m49637h(this.f51384t != -9223372036854775807L);
                            long j14 = this.f51384t;
                            this.f51371g.mo47479e(j14, 1, this.f51379o, 0, null);
                            this.f51384t += this.f51376l;
                            long j15 = this.f51385u;
                            if (j15 != -9223372036854775807L) {
                                if (j15 != j14) {
                                    this.f51384t = j15;
                                }
                                this.f51385u = -9223372036854775807L;
                            }
                            this.f51379o = 0;
                            int i26 = this.f51374j;
                            this.f51375k = i26;
                            this.f51374j = 0;
                            int iM46029b2 = C8771a6.m46029b(i26);
                            this.f51380p = iM46029b2;
                            if (iM46029b2 == 3 || iM46029b2 == 4) {
                                m51793e(i26);
                                this.f51375k = 0;
                                this.f51372h = 4;
                            } else if (iM46029b2 != 1) {
                                this.f51373i = 0;
                                this.f51372h = 0;
                            } else {
                                m51793e(i26);
                                this.f51375k = 0;
                                this.f51372h = 1;
                            }
                        } else {
                            m51793e(this.f51374j);
                            this.f51380p = 2;
                            this.f51374j = 0;
                            this.f51372h = 2;
                        }
                    }
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            if (this.f51372h != 0) {
                this.f51385u = j10;
            } else {
                this.f51384t = j10;
                this.f51385u = -9223372036854775807L;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f51370f = c8857ci.m47789c();
        this.f51371g = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 1);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m51792d(rq2 rq2Var, byte[] bArr, int i10) {
        int iMin = Math.min(rq2Var.m55234C(), i10 - this.f51373i);
        rq2Var.m55243L(bArr, this.f51373i, iMin);
        int i11 = this.f51373i + iMin;
        this.f51373i = i11;
        return i11 == i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m51793e(int i10) {
        byte[] bArrM55239H = this.f51365a.m55239H();
        bArrM55239H[0] = (byte) ((i10 >> 24) & 255);
        bArrM55239H[1] = (byte) ((i10 >> 16) & 255);
        bArrM55239H[2] = (byte) ((i10 >> 8) & 255);
        bArrM55239H[3] = (byte) (i10 & 255);
        this.f51373i = 4;
    }

    /* JADX INFO: renamed from: f */
    public final void m51794f(C9701z5 c9701z5) {
        int i10;
        int i11 = c9701z5.f60803b;
        if (i11 == -2147483647 || (i10 = c9701z5.f60804c) == -1) {
            return;
        }
        String str = c9701z5.f60802a;
        if (str == null) {
            lv5 lv5Var = this.f51377m;
            str = lv5Var != null ? lv5Var.f52281p : null;
        }
        lv5 lv5Var2 = this.f51377m;
        if (lv5Var2 != null && !this.f51383s && i10 == lv5Var2.f52256I && i11 == lv5Var2.f52258K && Objects.equals(str, lv5Var2.f52281p)) {
            return;
        }
        lv5 lv5Var3 = this.f51377m;
        gt5 gt5Var = lv5Var3 == null ? new gt5() : lv5Var3.m52485a();
        gt5Var.m49949A(this.f51370f);
        gt5Var.m50020t0(this.f51369e);
        gt5Var.m50022u0(str);
        gt5Var.m49995h(i10);
        gt5Var.m49999j(i11);
        gt5Var.m50002k0(this.f51367c);
        gt5Var.m50006m0(this.f51368d);
        lv5 lv5VarM50013q = gt5Var.m50013q();
        this.f51377m = lv5VarM50013q;
        this.f51371g.mo47478b(lv5VarM50013q);
        this.f51383s = false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f51372h = 0;
        this.f51373i = 0;
        this.f51375k = 0;
        this.f51374j = 0;
        this.f51379o = 0;
        this.f51384t = -9223372036854775807L;
        this.f51385u = -9223372036854775807L;
        this.f51366b.set(0);
        this.f51383s = false;
        this.f51387w = this.f51386v;
    }
}
