package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.za */
/* JADX INFO: loaded from: classes4.dex */
public final class C9706za implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: s */
    public static final /* synthetic */ int f60933s = 0;

    /* JADX INFO: renamed from: a */
    public final rq2 f60934a;

    /* JADX INFO: renamed from: b */
    public final C9665y6 f60935b;

    /* JADX INFO: renamed from: c */
    public final C9516u6 f60936c;

    /* JADX INFO: renamed from: d */
    public final C9591w6 f60937d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9293o7 f60938e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8919e6 f60939f;

    /* JADX INFO: renamed from: g */
    public InterfaceC9293o7 f60940g;

    /* JADX INFO: renamed from: h */
    public InterfaceC9293o7 f60941h;

    /* JADX INFO: renamed from: i */
    public int f60942i;

    /* JADX INFO: renamed from: j */
    public C9524ue f60943j;

    /* JADX INFO: renamed from: k */
    public C9524ue f60944k;

    /* JADX INFO: renamed from: l */
    public long f60945l;

    /* JADX INFO: renamed from: m */
    public long f60946m;

    /* JADX INFO: renamed from: n */
    public long f60947n;

    /* JADX INFO: renamed from: o */
    public long f60948o;

    /* JADX INFO: renamed from: p */
    public int f60949p;

    /* JADX INFO: renamed from: q */
    public InterfaceC8924eb f60950q;

    /* JADX INFO: renamed from: r */
    public boolean f60951r;

    static {
        int i10 = C9632xa.f59671a;
    }

    public C9706za(int i10, long j10) {
        this.f60934a = new rq2(10);
        this.f60935b = new C9665y6();
        this.f60936c = new C9516u6();
        this.f60945l = -9223372036854775807L;
        this.f60937d = new C9591w6();
        C9664y5 c9664y5 = new C9664y5();
        this.f60938e = c9664y5;
        this.f60941h = c9664y5;
        this.f60948o = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103  */
    /* JADX WARN: Code duplicated, block: B:58:0x0110  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:64:0x0128  */
    /* JADX INFO: renamed from: g */
    private final int m58576g(InterfaceC8845c6 interfaceC8845c6) throws Throwable {
        int i10;
        long j10;
        Throwable th2;
        int iM55258b;
        C9000gb c9000gbM49668a;
        C9516u6 c9516u6;
        C8814bb c8814bb;
        C9524ue c9524ue;
        long jMo47644O0;
        long jMo47645P0;
        long jM49669b;
        long j11;
        long j12;
        long j13;
        long j14;
        int iM47707a;
        InterfaceC8924eb c9520ua;
        int i11;
        int i12;
        C9705z9 c9705z9;
        C9595wa c9595waM57309c;
        InterfaceC8924eb c8888db;
        if (this.f60942i == 0) {
            try {
                m58580i(interfaceC8845c6, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f60950q == null) {
            C9665y6 c9665y6 = this.f60935b;
            rq2 rq2Var = new rq2(c9665y6.f60107c);
            interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, c9665y6.f60107c);
            int i13 = c9665y6.f60105a & 1;
            int i14 = c9665y6.f60109e;
            int i15 = 21;
            if (i13 != 0) {
                if (i14 != 1) {
                    i15 = 36;
                }
            } else if (i14 == 1) {
                i15 = 13;
            }
            th2 = null;
            if (rq2Var.m55235D() >= i15 + 4) {
                rq2Var.m55238G(i15);
                iM55258b = rq2Var.m55258b();
                if (iM55258b != 1483304551) {
                    if (iM55258b == 1231971951) {
                        iM55258b = 1231971951;
                    } else if (rq2Var.m55235D() >= 40) {
                        rq2Var.m55238G(36);
                        if (rq2Var.m55258b() == 1447187017) {
                            iM55258b = 1447187017;
                        } else {
                            iM55258b = 0;
                        }
                    } else {
                        iM55258b = 0;
                    }
                }
            } else if (rq2Var.m55235D() >= 40) {
                rq2Var.m55238G(36);
                if (rq2Var.m55258b() == 1447187017) {
                    iM55258b = 1447187017;
                } else {
                    iM55258b = 0;
                }
            } else {
                iM55258b = 0;
            }
            if (iM55258b == 1231971951) {
                c9000gbM49668a = C9000gb.m49668a(c9665y6, rq2Var);
                c9516u6 = this.f60936c;
                if (!c9516u6.m56424b() && (i11 = c9000gbM49668a.f48246e) != -1 && (i12 = c9000gbM49668a.f48247f) != -1) {
                    c9516u6.f57785a = i11;
                    c9516u6.f57786b = i12;
                }
                c8814bb = c9000gbM49668a.f48245d;
                if (c8814bb != null) {
                    c9524ue = new C9524ue(-9223372036854775807L, c8814bb);
                } else {
                    c9524ue = null;
                }
                this.f60944k = c9524ue;
                jMo47644O0 = interfaceC8845c6.mo47644O0();
                interfaceC8845c6.mo47654c(c9665y6.f60107c);
                if (iM55258b == 1483304551) {
                    c9520ua = C9037hb.m50281c(c9000gbM49668a, jMo47644O0, interfaceC8845c6.mo47645P0());
                    i10 = -1;
                    j10 = -9223372036854775807L;
                } else {
                    jMo47645P0 = interfaceC8845c6.mo47645P0();
                    j10 = -9223372036854775807L;
                    jM49669b = c9000gbM49668a.m49669b();
                    if (jM49669b == -9223372036854775807L) {
                        i10 = -1;
                    } else {
                        j11 = jMo47645P0;
                        j12 = c9000gbM49668a.f48244c;
                        if (j12 != -1) {
                            j11 = jMo47644O0 + j12;
                            i10 = -1;
                            j13 = j12 - ((long) c9000gbM49668a.f48242a.f60107c);
                        } else {
                            i10 = -1;
                            if (j11 != -1) {
                                j13 = (j11 - jMo47644O0) - ((long) c9000gbM49668a.f48242a.f60107c);
                            }
                        }
                        j14 = j11;
                        iM47707a = C8850cb.m47707a(j13, jM49669b);
                        if (iM47707a == -2147483647) {
                            c9520ua = new C9520ua(j14, jMo47644O0 + ((long) c9000gbM49668a.f48242a.f60107c), iM47707a, fd4.m49195a(zc4.m58617a(j13, c9000gbM49668a.f48243b, RoundingMode.HALF_UP)), false, jM49669b);
                        }
                    }
                    c9520ua = null;
                }
            } else {
                if (iM55258b != 1447187017) {
                    if (iM55258b != 1483304551) {
                        interfaceC8845c6.mo47642K0();
                        i10 = -1;
                        j10 = -9223372036854775807L;
                    } else {
                        c9000gbM49668a = C9000gb.m49668a(c9665y6, rq2Var);
                        c9516u6 = this.f60936c;
                        if (!c9516u6.m56424b()) {
                            c9516u6.f57785a = i11;
                            c9516u6.f57786b = i12;
                        }
                        c8814bb = c9000gbM49668a.f48245d;
                        if (c8814bb != null) {
                            c9524ue = new C9524ue(-9223372036854775807L, c8814bb);
                        } else {
                            c9524ue = null;
                        }
                        this.f60944k = c9524ue;
                        jMo47644O0 = interfaceC8845c6.mo47644O0();
                        interfaceC8845c6.mo47654c(c9665y6.f60107c);
                        if (iM55258b == 1483304551) {
                            c9520ua = C9037hb.m50281c(c9000gbM49668a, jMo47644O0, interfaceC8845c6.mo47645P0());
                        } else {
                            jMo47645P0 = interfaceC8845c6.mo47645P0();
                            j10 = -9223372036854775807L;
                            jM49669b = c9000gbM49668a.m49669b();
                            if (jM49669b == -9223372036854775807L) {
                                i10 = -1;
                            } else {
                                j11 = jMo47645P0;
                                j12 = c9000gbM49668a.f48244c;
                                if (j12 != -1) {
                                    j11 = jMo47644O0 + j12;
                                    i10 = -1;
                                    j13 = j12 - ((long) c9000gbM49668a.f48242a.f60107c);
                                } else {
                                    i10 = -1;
                                    if (j11 != -1) {
                                        j13 = (j11 - jMo47644O0) - ((long) c9000gbM49668a.f48242a.f60107c);
                                    }
                                }
                                j14 = j11;
                                iM47707a = C8850cb.m47707a(j13, jM49669b);
                                if (iM47707a == -2147483647) {
                                    c9520ua = new C9520ua(j14, jMo47644O0 + ((long) c9000gbM49668a.f48242a.f60107c), iM47707a, fd4.m49195a(zc4.m58617a(j13, c9000gbM49668a.f48243b, RoundingMode.HALF_UP)), false, jM49669b);
                                }
                            }
                        }
                    }
                    c9520ua = null;
                } else {
                    c9520ua = C8962fb.m49164c(interfaceC8845c6.mo47645P0(), interfaceC8845c6.mo47644O0(), c9665y6, rq2Var);
                    c9665y6 = c9665y6;
                    interfaceC8845c6.mo47654c(c9665y6.f60107c);
                }
                i10 = -1;
                j10 = -9223372036854775807L;
            }
            C9524ue c9524ue2 = this.f60943j;
            long jMo47644O1 = interfaceC8845c6.mo47644O0();
            if (c9524ue2 == null || (c9705z9 = (C9705z9) c9524ue2.m56544c(C9705z9.class, l64.m52152a())) == null) {
                c9595waM57309c = null;
            } else {
                C8813ba c8813ba = (C8813ba) c9524ue2.m56544c(C8813ba.class, new i64() { // from class: com.google.android.gms.internal.ads.ya
                    @Override // com.google.android.gms.internal.ads.i64
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ boolean mo48098a(Object obj) {
                        int i16 = C9706za.f60933s;
                        return ((C8813ba) obj).f58970a.equals("TLEN");
                    }
                });
                c9595waM57309c = C9595wa.m57309c(jMo47644O1, c9705z9, c8813ba == null ? j10 : m93.m52699T(Long.parseLong((String) c8813ba.f44370c.get(0))));
            }
            if (this.f60951r) {
                c8888db = new C8888db();
            } else {
                if (c9595waM57309c != null) {
                    c9520ua = c9595waM57309c;
                } else if (c9520ua == null) {
                    rq2 rq2Var2 = this.f60934a;
                    interfaceC8845c6.mo47651Y0(rq2Var2.m55239H(), 0, 4);
                    rq2Var2.m55238G(0);
                    c9665y6.m58138a(rq2Var2.m55258b());
                    c9520ua = new C9520ua(interfaceC8845c6.mo47645P0(), interfaceC8845c6.mo47644O0(), c9665y6, false);
                }
                if (!(c9520ua instanceof C9520ua)) {
                    c9520ua.mo46910p();
                }
                c8888db = c9520ua;
            }
            this.f60950q = c8888db;
            this.f60940g.mo53749c(c8888db.mo46909k());
            this.f60939f.mo46053z(this.f60950q);
            C9524ue c9524ueM56547f = this.f60943j;
            C9524ue c9524ue3 = this.f60944k;
            if (c9524ueM56547f == null) {
                c9524ueM56547f = c9524ue3;
            } else if (c9524ue3 != null) {
                c9524ueM56547f = c9524ueM56547f.m56547f(c9524ue3);
            }
            gt5 gt5Var = new gt5();
            gt5Var.m50020t0("audio/mpeg");
            gt5Var.m50022u0(c9665y6.f60106b);
            gt5Var.m50024v0(4096);
            gt5Var.m49995h(c9665y6.f60109e);
            gt5Var.m49999j(c9665y6.f60108d);
            C9516u6 c9516u7 = this.f60936c;
            gt5Var.m50003l(c9516u7.f57785a);
            gt5Var.m50005m(c9516u7.f57786b);
            gt5Var.m50016r0(c9524ueM56547f);
            if (this.f60950q.mo48142J0() != -2147483647) {
                gt5Var.m50010o0(this.f60950q.mo48142J0());
            }
            this.f60941h.mo47478b(gt5Var.m50013q());
            this.f60947n = interfaceC8845c6.mo47644O0();
        } else {
            i10 = -1;
            j10 = -9223372036854775807L;
            th2 = null;
            long j15 = this.f60947n;
            if (j15 != 0) {
                long jMo47644O2 = interfaceC8845c6.mo47644O0();
                if (jMo47644O2 < j15) {
                    interfaceC8845c6.mo47654c((int) (j15 - jMo47644O2));
                }
            }
        }
        int i16 = this.f60949p;
        if (i16 == 0) {
            interfaceC8845c6.mo47642K0();
            if (m58581j(interfaceC8845c6)) {
                return i10;
            }
            rq2 rq2Var3 = this.f60934a;
            rq2Var3.m55238G(0);
            int iM55258b2 = rq2Var3.m55258b();
            if (!m58577l(iM55258b2, this.f60942i) || C9702z6.m58529a(iM55258b2) == i10) {
                interfaceC8845c6.mo47654c(1);
                this.f60942i = 0;
                return 0;
            }
            C9665y6 c9665y7 = this.f60935b;
            c9665y7.m58138a(iM55258b2);
            if (this.f60945l == j10) {
                this.f60945l = this.f60950q.mo48143b(interfaceC8845c6.mo47644O0());
            }
            i16 = c9665y7.f60107c;
            this.f60949p = i16;
            this.f60948o = interfaceC8845c6.mo47644O0() + ((long) i16);
            if (this.f60950q instanceof C9557va) {
                m58579h(this.f60946m + ((long) c9665y7.f60111g));
                throw th2;
            }
        }
        int iMo49522d = this.f60941h.mo49522d(interfaceC8845c6, i16, true);
        if (iMo49522d == -1) {
            return -1;
        }
        int i17 = this.f60949p - iMo49522d;
        this.f60949p = i17;
        if (i17 > 0) {
            return 0;
        }
        InterfaceC9293o7 interfaceC9293o7 = this.f60941h;
        long jM58579h = m58579h(this.f60946m);
        C9665y6 c9665y8 = this.f60935b;
        interfaceC9293o7.mo47479e(jM58579h, 1, c9665y8.f60107c, 0, null);
        this.f60946m += (long) c9665y8.f60111g;
        this.f60949p = 0;
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m58577l(int i10, long j10) {
        return ((long) (i10 & (-128000))) == (j10 & (-128000));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f60942i = 0;
        this.f60945l = -9223372036854775807L;
        this.f60946m = 0L;
        this.f60949p = 0;
        this.f60948o = -1L;
        if (this.f60950q instanceof C9557va) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m58578b() {
        this.f60951r = true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        return m58580i(interfaceC8845c6, true);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws Throwable {
        this.f60940g.getClass();
        String str = m93.f52494a;
        int iM58576g = m58576g(interfaceC8845c6);
        if (iM58576g == -1 && (this.f60950q instanceof C9557va)) {
            long j10 = this.f60946m - 1;
            long jM58579h = -9223372036854775807L;
            if (j10 >= 0) {
                C9516u6 c9516u6 = this.f60936c;
                if (c9516u6.m56424b()) {
                    j10 = (j10 - ((long) c9516u6.f57785a)) - ((long) c9516u6.f57786b);
                }
                if (j10 >= 0) {
                    jM58579h = m58579h(j10);
                }
            }
            if (this.f60950q.mo46909k() != jM58579h) {
                throw null;
            }
        }
        return iM58576g;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f60939f = interfaceC8919e6;
        InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e6.mo46052y(0, 1);
        this.f60940g = interfaceC9293o7Mo46052y;
        this.f60941h = interfaceC9293o7Mo46052y;
        this.f60939f.mo46051w();
    }

    /* JADX INFO: renamed from: h */
    public final long m58579h(long j10) {
        return this.f60945l + ((j10 * 1000000) / ((long) this.f60935b.f60108d));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m58580i(InterfaceC8845c6 interfaceC8845c6, boolean z10) throws IOException {
        int iMo47643M0;
        int i10;
        int iM58529a;
        interfaceC8845c6.mo47642K0();
        if (interfaceC8845c6.mo47644O0() == 0) {
            C9524ue c9524ueM57255a = this.f60937d.m57255a(interfaceC8845c6, null, 131072);
            this.f60943j = c9524ueM57255a;
            if (c9524ueM57255a != null) {
                this.f60936c.m56423a(c9524ueM57255a);
            }
            iMo47643M0 = (int) interfaceC8845c6.mo47643M0();
            if (!z10) {
                interfaceC8845c6.mo47654c(iMo47643M0);
            }
            i10 = 0;
        } else {
            iMo47643M0 = 0;
            i10 = 0;
        }
        int i11 = i10;
        int i12 = i11;
        while (true) {
            if (m58581j(interfaceC8845c6)) {
                if (i11 > 0) {
                    break;
                }
                m58582k();
                C18221f.m88573a();
                return false;
            }
            rq2 rq2Var = this.f60934a;
            rq2Var.m55238G(0);
            int iM55258b = rq2Var.m55258b();
            if ((i10 == 0 || m58577l(iM55258b, i10)) && (iM58529a = C9702z6.m58529a(iM55258b)) != -1) {
                i11++;
                if (i11 != 1) {
                    if (i11 == 4) {
                        break;
                    }
                } else {
                    this.f60935b.m58138a(iM55258b);
                    i10 = iM55258b;
                }
                interfaceC8845c6.mo47646S0(iM58529a - 4);
            } else {
                int i13 = i12 + 1;
                if (i12 == 131072) {
                    if (z10) {
                        return false;
                    }
                    m58582k();
                    C18221f.m88573a();
                    return false;
                }
                if (z10) {
                    interfaceC8845c6.mo47642K0();
                    interfaceC8845c6.mo47646S0(iMo47643M0 + i13);
                } else {
                    interfaceC8845c6.mo47654c(1);
                }
                i11 = 0;
                i12 = i13;
                i10 = 0;
            }
        }
        if (z10) {
            interfaceC8845c6.mo47654c(iMo47643M0 + i12);
        } else {
            interfaceC8845c6.mo47642K0();
        }
        this.f60942i = i10;
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m58581j(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        InterfaceC8924eb interfaceC8924eb = this.f60950q;
        if (interfaceC8924eb != null) {
            long jMo48141I0 = interfaceC8924eb.mo48141I0();
            if (jMo48141I0 != -1 && interfaceC8845c6.mo47643M0() > jMo48141I0 - 4) {
                return true;
            }
        }
        try {
            return !interfaceC8845c6.mo47649W0(this.f60934a.m55239H(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m58582k() {
        InterfaceC8924eb interfaceC8924eb = this.f60950q;
        if ((interfaceC8924eb instanceof C9520ua) && interfaceC8924eb.mo46910p()) {
            long j10 = this.f60948o;
            if (j10 == -1 || j10 == this.f60950q.mo48141I0()) {
                return;
            }
            this.f60950q = ((C9520ua) this.f60950q).m56443h(this.f60948o);
            InterfaceC8919e6 interfaceC8919e6 = this.f60939f;
            interfaceC8919e6.getClass();
            interfaceC8919e6.mo46053z(this.f60950q);
            this.f60940g.getClass();
            this.f60950q.mo46909k();
        }
    }

    public C9706za() {
        throw null;
    }
}
