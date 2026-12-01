package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.x8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9630x8 implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: b */
    public InterfaceC8919e6 f59636b;

    /* JADX INFO: renamed from: c */
    public int f59637c;

    /* JADX INFO: renamed from: d */
    public int f59638d;

    /* JADX INFO: renamed from: e */
    public int f59639e;

    /* JADX INFO: renamed from: g */
    public C8922e9 f59641g;

    /* JADX INFO: renamed from: h */
    public InterfaceC8845c6 f59642h;

    /* JADX INFO: renamed from: i */
    public C9106j7 f59643i;

    /* JADX INFO: renamed from: j */
    public C9335pc f59644j;

    /* JADX INFO: renamed from: a */
    public final rq2 f59635a = new rq2(2);

    /* JADX INFO: renamed from: f */
    public long f59640f = -1;

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        if (j10 == 0) {
            this.f59637c = 0;
            this.f59644j = null;
        } else if (this.f59637c == 5) {
            C9335pc c9335pc = this.f59644j;
            c9335pc.getClass();
            c9335pc.mo46837a(j10, j11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m57753b(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        rq2 rq2Var = this.f59635a;
        rq2Var.m55279z(2);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 2);
        return rq2Var.m55250S();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        int iM57754g;
        if (m57753b(interfaceC8845c6) == 65496) {
            while (true) {
                int iM57753b = m57753b(interfaceC8845c6);
                this.f59638d = iM57753b;
                if (iM57753b == 65498 || (iM57754g = m57754g(interfaceC8845c6)) < 0) {
                    break;
                }
                if (this.f59638d != 65505) {
                    interfaceC8845c6.mo47646S0(iM57754g);
                } else {
                    rq2 rq2Var = this.f59635a;
                    rq2Var.m55279z(iM57754g);
                    interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, iM57754g);
                    if (!Objects.equals(rq2Var.m55269m((char) 0), "http://ns.adobe.com/xap/1.0/") ? false : C8774a9.m46107b(rq2Var.m55269m((char) 0))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0109  */
    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        String strM55269m;
        C9704z8 c9704z8M46106a;
        C8922e9 c8922e9;
        long j10;
        int i10 = this.f59637c;
        long j11 = -1;
        if (i10 == 0) {
            rq2 rq2Var = this.f59635a;
            rq2Var.m55279z(2);
            interfaceC8845c6.mo47650X0(rq2Var.m55239H(), 0, 2);
            int iM55250S = rq2Var.m55250S();
            this.f59638d = iM55250S;
            if (iM55250S == 65498) {
                if (this.f59640f != -1) {
                    this.f59637c = 4;
                } else {
                    m57755h();
                }
            } else if ((iM55250S < 65488 || iM55250S > 65497) && iM55250S != 65281) {
                this.f59637c = 1;
            }
            return 0;
        }
        if (i10 == 1) {
            this.f59639e = m57754g(interfaceC8845c6);
            interfaceC8845c6.mo47654c(2);
            this.f59637c = 2;
            return 0;
        }
        if (i10 != 2) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 == 6) {
                        return -1;
                    }
                    C11759a0.m64510a();
                    return 0;
                }
                if (this.f59643i == null || interfaceC8845c6 != this.f59642h) {
                    this.f59642h = interfaceC8845c6;
                    this.f59643i = new C9106j7(interfaceC8845c6, this.f59640f);
                }
                C9335pc c9335pc = this.f59644j;
                c9335pc.getClass();
                int iMo46839d = c9335pc.mo46839d(this.f59643i, c8810b7);
                if (iMo46839d == 1) {
                    c8810b7.f44327a += this.f59640f;
                }
                return iMo46839d;
            }
            long jMo47644O0 = interfaceC8845c6.mo47644O0();
            long j12 = this.f59640f;
            if (jMo47644O0 != j12) {
                c8810b7.f44327a = j12;
                return 1;
            }
            if (interfaceC8845c6.mo47649W0(this.f59635a.m55239H(), 0, 1, true)) {
                interfaceC8845c6.mo47642K0();
                if (this.f59644j == null) {
                    this.f59644j = new C9335pc(InterfaceC9709zd.f61001a, 8);
                }
                C9106j7 c9106j7 = new C9106j7(interfaceC8845c6, this.f59640f);
                this.f59643i = c9106j7;
                if (this.f59644j.mo46838c(c9106j7)) {
                    C9335pc c9335pc2 = this.f59644j;
                    long j13 = this.f59640f;
                    InterfaceC8919e6 interfaceC8919e6 = this.f59636b;
                    interfaceC8919e6.getClass();
                    c9335pc2.mo46841f(new C9181l7(j13, interfaceC8919e6));
                    C8922e9 c8922e10 = this.f59641g;
                    c8922e10.getClass();
                    InterfaceC8919e6 interfaceC8919e7 = this.f59636b;
                    interfaceC8919e7.getClass();
                    InterfaceC9293o7 interfaceC9293o7Mo46052y = interfaceC8919e7.mo46052y(1024, 4);
                    gt5 gt5Var = new gt5();
                    gt5Var.m50020t0("image/jpeg");
                    gt5Var.m50016r0(new C9524ue(-9223372036854775807L, c8922e10));
                    interfaceC9293o7Mo46052y.mo47478b(gt5Var.m50013q());
                    this.f59637c = 5;
                } else {
                    m57755h();
                }
            } else {
                m57755h();
            }
            return 0;
        }
        if (this.f59638d == 65505) {
            rq2 rq2Var2 = new rq2(this.f59639e);
            interfaceC8845c6.mo47650X0(rq2Var2.m55239H(), 0, this.f59639e);
            if (this.f59641g == null && "http://ns.adobe.com/xap/1.0/".equals(rq2Var2.m55269m((char) 0)) && (strM55269m = rq2Var2.m55269m((char) 0)) != null) {
                long jMo47645P0 = interfaceC8845c6.mo47645P0();
                if (jMo47645P0 == -1 || (c9704z8M46106a = C8774a9.m46106a(strM55269m)) == null) {
                    c8922e9 = null;
                } else {
                    List list = c9704z8M46106a.f60858b;
                    if (list.size() < 2) {
                        c8922e9 = null;
                    } else {
                        int size = list.size() - 1;
                        long j14 = -1;
                        long j15 = -1;
                        long j16 = -1;
                        long j17 = -1;
                        while (size >= 0) {
                            C9667y8 c9667y8 = (C9667y8) list.get(size);
                            String str = c9667y8.f60137a;
                            long j18 = j11;
                            boolean z10 = str.equals("video/mp4") || str.equals("video/quicktime");
                            if (size == 0) {
                                jMo47645P0 -= c9667y8.f60139c;
                                j10 = 0;
                            } else {
                                j10 = jMo47645P0 - c9667y8.f60138b;
                            }
                            long j19 = j10;
                            long j20 = jMo47645P0;
                            jMo47645P0 = j19;
                            if (z10 && jMo47645P0 != j20) {
                                j17 = j20 - jMo47645P0;
                                j16 = jMo47645P0;
                            }
                            if (size == 0) {
                                j15 = j20;
                            }
                            if (size == 0) {
                                j14 = jMo47645P0;
                            }
                            size--;
                            j11 = j18;
                        }
                        long j21 = j11;
                        if (j16 == j21 || j17 == j21 || j14 == j21 || j15 == j21) {
                            c8922e9 = null;
                        } else {
                            c8922e9 = new C8922e9(j14, j15, c9704z8M46106a.f60857a, j16, j17);
                        }
                    }
                }
                this.f59641g = c8922e9;
                if (c8922e9 != null) {
                    this.f59640f = c8922e9.f46826d;
                }
            }
        } else {
            interfaceC8845c6.mo47654c(this.f59639e);
        }
        this.f59637c = 0;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        this.f59636b = interfaceC8919e6;
    }

    /* JADX INFO: renamed from: g */
    public final int m57754g(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        rq2 rq2Var = this.f59635a;
        rq2Var.m55279z(2);
        interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 2);
        return rq2Var.m55250S() - 2;
    }

    /* JADX INFO: renamed from: h */
    public final void m57755h() {
        InterfaceC8919e6 interfaceC8919e6 = this.f59636b;
        interfaceC8919e6.getClass();
        interfaceC8919e6.mo46051w();
        this.f59636b.mo46053z(new C8884d7(-9223372036854775807L, 0L));
        this.f59637c = 6;
    }
}
