package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9675yg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: a */
    public final String f60216a;

    /* JADX INFO: renamed from: b */
    public final int f60217b;

    /* JADX INFO: renamed from: c */
    public final String f60218c = "video/mp2t";

    /* JADX INFO: renamed from: d */
    public final rq2 f60219d;

    /* JADX INFO: renamed from: e */
    public final gl2 f60220e;

    /* JADX INFO: renamed from: f */
    public InterfaceC9293o7 f60221f;

    /* JADX INFO: renamed from: g */
    public String f60222g;

    /* JADX INFO: renamed from: h */
    public lv5 f60223h;

    /* JADX INFO: renamed from: i */
    public int f60224i;

    /* JADX INFO: renamed from: j */
    public int f60225j;

    /* JADX INFO: renamed from: k */
    public int f60226k;

    /* JADX INFO: renamed from: l */
    public int f60227l;

    /* JADX INFO: renamed from: m */
    public long f60228m;

    /* JADX INFO: renamed from: n */
    public boolean f60229n;

    /* JADX INFO: renamed from: o */
    public int f60230o;

    /* JADX INFO: renamed from: p */
    public int f60231p;

    /* JADX INFO: renamed from: q */
    public int f60232q;

    /* JADX INFO: renamed from: r */
    public boolean f60233r;

    /* JADX INFO: renamed from: s */
    public long f60234s;

    /* JADX INFO: renamed from: t */
    public int f60235t;

    /* JADX INFO: renamed from: u */
    public long f60236u;

    /* JADX INFO: renamed from: v */
    public int f60237v;

    /* JADX INFO: renamed from: w */
    public String f60238w;

    public C9675yg(String str, int i10, String str2) {
        this.f60216a = str;
        this.f60217b = i10;
        rq2 rq2Var = new rq2(1024);
        this.f60219d = rq2Var;
        byte[] bArrM55239H = rq2Var.m55239H();
        this.f60220e = new gl2(bArrM55239H, bArrM55239H.length);
        this.f60228m = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: e */
    public static long m58214e(gl2 gl2Var) {
        return gl2Var.m49766j((gl2Var.m49766j(2) + 1) * 8);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) throws C8896dj {
        int i10;
        int i11;
        int iM49766j;
        boolean zM49765i;
        this.f60221f.getClass();
        while (rq2Var.m55234C() > 0) {
            int i12 = this.f60224i;
            if (i12 != 0) {
                if (i12 == 1) {
                    int iM55249R = rq2Var.m55249R();
                    if ((iM55249R & 224) == 224) {
                        this.f60227l = iM55249R;
                        this.f60224i = 2;
                    } else if (iM55249R != 86) {
                        this.f60224i = 0;
                    }
                } else if (i12 != 2) {
                    int iMin = Math.min(rq2Var.m55234C(), this.f60226k - this.f60225j);
                    gl2 gl2Var = this.f60220e;
                    rq2Var.m55243L(gl2Var.f48403a, this.f60225j, iMin);
                    int i13 = this.f60225j + iMin;
                    this.f60225j = i13;
                    if (i13 == this.f60226k) {
                        gl2Var.m49762f(0);
                        if (gl2Var.m49765i()) {
                            if (this.f60229n) {
                            }
                            this.f60224i = 0;
                        } else {
                            this.f60229n = true;
                            int iM49766j2 = gl2Var.m49766j(1);
                            if (iM49766j2 == 1) {
                                iM49766j = gl2Var.m49766j(1);
                                i11 = 1;
                            } else {
                                i11 = iM49766j2;
                                iM49766j = 0;
                            }
                            this.f60230o = iM49766j;
                            if (iM49766j != 0) {
                                throw C8896dj.m48237b(null, null);
                            }
                            if (i11 == 1) {
                                m58214e(gl2Var);
                                i11 = 1;
                            }
                            if (!gl2Var.m49765i()) {
                                throw C8896dj.m48237b(null, null);
                            }
                            this.f60231p = gl2Var.m49766j(6);
                            int iM49766j3 = gl2Var.m49766j(4);
                            int iM49766j4 = gl2Var.m49766j(3);
                            if (iM49766j3 != 0 || iM49766j4 != 0) {
                                throw C8896dj.m48237b(null, null);
                            }
                            if (i11 == 0) {
                                int iM49760d = gl2Var.m49760d();
                                int iM58215d = m58215d(gl2Var);
                                gl2Var.m49762f(iM49760d);
                                byte[] bArr = new byte[(iM58215d + 7) / 8];
                                gl2Var.m49768l(bArr, 0, iM58215d);
                                gt5 gt5Var = new gt5();
                                gt5Var.m49949A(this.f60222g);
                                gt5Var.m50020t0(this.f60218c);
                                gt5Var.m50022u0("audio/mp4a-latm");
                                gt5Var.m50014q0(this.f60238w);
                                gt5Var.m49995h(this.f60237v);
                                gt5Var.m49999j(this.f60235t);
                                gt5Var.m50028x0(Collections.singletonList(bArr));
                                gt5Var.m50002k0(this.f60216a);
                                gt5Var.m50006m0(this.f60217b);
                                lv5 lv5VarM50013q = gt5Var.m50013q();
                                if (!lv5VarM50013q.equals(this.f60223h)) {
                                    this.f60223h = lv5VarM50013q;
                                    this.f60236u = 1024000000 / ((long) lv5VarM50013q.f52258K);
                                    this.f60221f.mo47478b(lv5VarM50013q);
                                }
                            } else {
                                gl2Var.m49764h(((int) m58214e(gl2Var)) - m58215d(gl2Var));
                            }
                            int iM49766j5 = gl2Var.m49766j(3);
                            this.f60232q = iM49766j5;
                            if (iM49766j5 == 0) {
                                gl2Var.m49764h(8);
                            } else if (iM49766j5 == 1) {
                                gl2Var.m49764h(9);
                            } else if (iM49766j5 == 3 || iM49766j5 == 4 || iM49766j5 == 5) {
                                gl2Var.m49764h(6);
                            } else {
                                if (iM49766j5 != 6 && iM49766j5 != 7) {
                                    C11759a0.m64510a();
                                    return;
                                }
                                gl2Var.m49764h(1);
                            }
                            boolean zM49765i2 = gl2Var.m49765i();
                            this.f60233r = zM49765i2;
                            this.f60234s = 0L;
                            if (zM49765i2) {
                                if (i11 != 1) {
                                    do {
                                        zM49765i = gl2Var.m49765i();
                                        this.f60234s = (this.f60234s << 8) + ((long) gl2Var.m49766j(8));
                                    } while (zM49765i);
                                } else {
                                    this.f60234s = m58214e(gl2Var);
                                }
                            }
                            if (gl2Var.m49765i()) {
                                gl2Var.m49764h(8);
                            }
                        }
                        if (this.f60230o != 0) {
                            throw C8896dj.m48237b(null, null);
                        }
                        if (this.f60231p != 0) {
                            throw C8896dj.m48237b(null, null);
                        }
                        if (this.f60232q != 0) {
                            throw C8896dj.m48237b(null, null);
                        }
                        int i14 = 0;
                        while (true) {
                            int iM49766j6 = gl2Var.m49766j(8);
                            i10 = i14 + iM49766j6;
                            if (iM49766j6 != 255) {
                                break;
                            } else {
                                i14 = i10;
                            }
                        }
                        int iM49760d2 = gl2Var.m49760d();
                        int i15 = iM49760d2 & 7;
                        rq2 rq2Var2 = this.f60219d;
                        if (i15 == 0) {
                            rq2Var2.m55238G(iM49760d2 >> 3);
                        } else {
                            gl2Var.m49768l(rq2Var2.m55239H(), 0, i10 * 8);
                            rq2Var2.m55238G(0);
                        }
                        this.f60221f.mo49521a(this.f60219d, i10);
                        g64.m49637h(this.f60228m != -9223372036854775807L);
                        this.f60221f.mo47479e(this.f60228m, 1, i10, 0, null);
                        this.f60228m += this.f60236u;
                        if (this.f60233r) {
                            gl2Var.m49764h((int) this.f60234s);
                        }
                        this.f60224i = 0;
                    } else {
                        continue;
                    }
                } else {
                    int iM55249R2 = ((this.f60227l & (-225)) << 8) | rq2Var.m55249R();
                    this.f60226k = iM55249R2;
                    rq2 rq2Var3 = this.f60219d;
                    if (iM55249R2 > rq2Var3.m55239H().length) {
                        rq2Var3.m55279z(iM55249R2);
                        gl2 gl2Var2 = this.f60220e;
                        byte[] bArrM55239H = rq2Var3.m55239H();
                        gl2Var2.m49758b(bArrM55239H, bArrM55239H.length);
                    }
                    this.f60225j = 0;
                    this.f60224i = 3;
                }
            } else if (rq2Var.m55249R() == 86) {
                this.f60224i = 1;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f60228m = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f60221f = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 1);
        this.f60222g = c8857ci.m47789c();
    }

    /* JADX INFO: renamed from: d */
    public final int m58215d(gl2 gl2Var) throws C8896dj {
        int iM49759c = gl2Var.m49759c();
        C9626x4 c9626x4M58122b = C9663y4.m58122b(gl2Var, true);
        this.f60238w = c9626x4M58122b.f59520c;
        this.f60235t = c9626x4M58122b.f59518a;
        this.f60237v = c9626x4M58122b.f59519b;
        return iM49759c - gl2Var.m49759c();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f60224i = 0;
        this.f60228m = -9223372036854775807L;
        this.f60229n = false;
    }
}
