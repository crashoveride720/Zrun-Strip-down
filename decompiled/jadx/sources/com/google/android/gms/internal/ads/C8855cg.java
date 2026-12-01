package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cg */
/* JADX INFO: loaded from: classes4.dex */
public final class C8855cg implements InterfaceC9227mg {

    /* JADX INFO: renamed from: a */
    public final gl2 f45288a;

    /* JADX INFO: renamed from: b */
    public final rq2 f45289b;

    /* JADX INFO: renamed from: c */
    public final String f45290c;

    /* JADX INFO: renamed from: d */
    public final int f45291d;

    /* JADX INFO: renamed from: e */
    public final String f45292e;

    /* JADX INFO: renamed from: f */
    public String f45293f;

    /* JADX INFO: renamed from: g */
    public InterfaceC9293o7 f45294g;

    /* JADX INFO: renamed from: h */
    public int f45295h;

    /* JADX INFO: renamed from: i */
    public int f45296i;

    /* JADX INFO: renamed from: j */
    public boolean f45297j;

    /* JADX INFO: renamed from: k */
    public long f45298k;

    /* JADX INFO: renamed from: l */
    public lv5 f45299l;

    /* JADX INFO: renamed from: m */
    public int f45300m;

    /* JADX INFO: renamed from: n */
    public long f45301n;

    public C8855cg(String str, int i10, String str2) {
        gl2 gl2Var = new gl2(new byte[128], 128);
        this.f45288a = gl2Var;
        this.f45289b = new rq2(gl2Var.f48403a);
        this.f45295h = 0;
        this.f45301n = -9223372036854775807L;
        this.f45290c = str;
        this.f45291d = i10;
        this.f45292e = str2;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) {
        this.f45294g.getClass();
        while (rq2Var.m55234C() > 0) {
            int i10 = this.f45295h;
            if (i10 == 0) {
                while (rq2Var.m55234C() > 0) {
                    if (this.f45297j) {
                        int iM55249R = rq2Var.m55249R();
                        if (iM55249R == 119) {
                            this.f45297j = false;
                            this.f45295h = 1;
                            rq2 rq2Var2 = this.f45289b;
                            rq2Var2.m55239H()[0] = 11;
                            rq2Var2.m55239H()[1] = 119;
                            this.f45296i = 2;
                            break;
                        }
                        this.f45297j = iM55249R == 11;
                    } else {
                        this.f45297j = rq2Var.m55249R() == 11;
                    }
                }
            } else if (i10 != 1) {
                int iMin = Math.min(rq2Var.m55234C(), this.f45300m - this.f45296i);
                this.f45294g.mo49521a(rq2Var, iMin);
                int i11 = this.f45296i + iMin;
                this.f45296i = i11;
                if (i11 == this.f45300m) {
                    g64.m49637h(this.f45301n != -9223372036854775807L);
                    this.f45294g.mo47479e(this.f45301n, 1, this.f45300m, 0, null);
                    this.f45301n += this.f45298k;
                    this.f45295h = 0;
                }
            } else {
                rq2 rq2Var3 = this.f45289b;
                byte[] bArrM55239H = rq2Var3.m55239H();
                int iMin2 = Math.min(rq2Var.m55234C(), 128 - this.f45296i);
                rq2Var.m55243L(bArrM55239H, this.f45296i, iMin2);
                int i12 = this.f45296i + iMin2;
                this.f45296i = i12;
                if (i12 == 128) {
                    gl2 gl2Var = this.f45288a;
                    gl2Var.m49762f(0);
                    C9700z4 c9700z4M46022c = C8770a5.m46022c(gl2Var);
                    lv5 lv5Var = this.f45299l;
                    if (lv5Var == null || c9700z4M46022c.f60693c != lv5Var.f52256I || c9700z4M46022c.f60692b != lv5Var.f52258K || !Objects.equals(c9700z4M46022c.f60691a, lv5Var.f52281p)) {
                        gt5 gt5Var = new gt5();
                        gt5Var.m49949A(this.f45293f);
                        gt5Var.m50020t0(this.f45292e);
                        String str = c9700z4M46022c.f60691a;
                        gt5Var.m50022u0(str);
                        gt5Var.m49995h(c9700z4M46022c.f60693c);
                        gt5Var.m49999j(c9700z4M46022c.f60692b);
                        gt5Var.m50002k0(this.f45290c);
                        gt5Var.m50006m0(this.f45291d);
                        int i13 = c9700z4M46022c.f60696f;
                        gt5Var.m50012p0(i13);
                        if ("audio/ac3".equals(str)) {
                            gt5Var.m50010o0(i13);
                        }
                        lv5 lv5VarM50013q = gt5Var.m50013q();
                        this.f45299l = lv5VarM50013q;
                        this.f45294g.mo47478b(lv5VarM50013q);
                    }
                    this.f45300m = c9700z4M46022c.f60694d;
                    this.f45298k = (((long) c9700z4M46022c.f60695e) * 1000000) / ((long) this.f45299l.f52258K);
                    rq2Var3.m55238G(0);
                    this.f45294g.mo49521a(rq2Var3, 128);
                    this.f45295h = 2;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f45301n = j10;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f45293f = c8857ci.m47789c();
        this.f45294g = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f45295h = 0;
        this.f45296i = 0;
        this.f45297j = false;
        this.f45301n = -9223372036854775807L;
    }
}
