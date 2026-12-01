package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ah */
/* JADX INFO: loaded from: classes4.dex */
public final class C8782ah implements InterfaceC9227mg {

    /* JADX INFO: renamed from: f */
    public String f42748f;

    /* JADX INFO: renamed from: g */
    public InterfaceC9293o7 f42749g;

    /* JADX INFO: renamed from: j */
    public boolean f42752j;

    /* JADX INFO: renamed from: l */
    public int f42754l;

    /* JADX INFO: renamed from: m */
    public int f42755m;

    /* JADX INFO: renamed from: o */
    public int f42757o;

    /* JADX INFO: renamed from: p */
    public int f42758p;

    /* JADX INFO: renamed from: t */
    public int f42762t;

    /* JADX INFO: renamed from: v */
    public boolean f42764v;

    /* JADX INFO: renamed from: a */
    public final String f42743a = "video/mp2t";

    /* JADX INFO: renamed from: e */
    public int f42747e = 0;

    /* JADX INFO: renamed from: b */
    public final rq2 f42744b = new rq2(new byte[15], 2);

    /* JADX INFO: renamed from: c */
    public final gl2 f42745c = new gl2();

    /* JADX INFO: renamed from: d */
    public final rq2 f42746d = new rq2();

    /* JADX INFO: renamed from: q */
    public final C8820bh f42759q = new C8820bh();

    /* JADX INFO: renamed from: r */
    public int f42760r = -2147483647;

    /* JADX INFO: renamed from: s */
    public int f42761s = -1;

    /* JADX INFO: renamed from: u */
    public long f42763u = -1;

    /* JADX INFO: renamed from: k */
    public boolean f42753k = true;

    /* JADX INFO: renamed from: n */
    public boolean f42756n = true;

    /* JADX INFO: renamed from: h */
    public double f42750h = -9.223372036854776E18d;

    /* JADX INFO: renamed from: i */
    public double f42751i = -9.223372036854776E18d;

    public C8782ah(String str) {
    }

    /* JADX INFO: renamed from: d */
    public static final void m46234d(rq2 rq2Var, rq2 rq2Var2, boolean z10) {
        int iM55237F = rq2Var.m55237F();
        int iMin = Math.min(rq2Var.m55234C(), rq2Var2.m55234C());
        rq2Var.m55243L(rq2Var2.m55239H(), rq2Var2.m55237F(), iMin);
        rq2Var2.m55241J(iMin);
        if (z10) {
            rq2Var.m55238G(iM55237F);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: a */
    public final void mo46235a(rq2 rq2Var) throws C8896dj {
        int i10;
        this.f42749g.getClass();
        while (rq2Var.m55234C() > 0) {
            int i11 = this.f42747e;
            int iM49766j = 0;
            if (i11 == 0) {
                int i12 = this.f42754l;
                if ((i12 & 2) != 0) {
                    if ((i12 & 4) == 0) {
                        while (rq2Var.m55234C() > 0) {
                            int i13 = this.f42755m << 8;
                            this.f42755m = i13;
                            int iM55249R = i13 | rq2Var.m55249R();
                            this.f42755m = iM55249R;
                            if ((iM55249R & 16777215) == 12583333) {
                                rq2Var.m55238G(rq2Var.m55237F() - 3);
                                this.f42755m = 0;
                            }
                        }
                    }
                    this.f42747e = 1;
                    break;
                }
                rq2Var.m55238G(rq2Var.m55235D());
            } else if (i11 != 1) {
                C8820bh c8820bh = this.f42759q;
                int i14 = c8820bh.f44456a;
                if (i14 == 1 || i14 == 17) {
                    m46234d(rq2Var, this.f42746d, true);
                }
                int iMin = Math.min(rq2Var.m55234C(), c8820bh.f44458c - this.f42757o);
                this.f42749g.mo49521a(rq2Var, iMin);
                int i15 = this.f42757o + iMin;
                this.f42757o = i15;
                if (i15 == c8820bh.f44458c) {
                    int i16 = c8820bh.f44456a;
                    if (i16 == 1) {
                        byte[] bArrM55239H = this.f42746d.m55239H();
                        C8856ch c8856chM48214b = C8894dh.m48214b(new gl2(bArrM55239H, bArrM55239H.length));
                        this.f42760r = c8856chM48214b.f45313b;
                        this.f42761s = c8856chM48214b.f45314c;
                        long j10 = this.f42763u;
                        long j11 = c8820bh.f44457b;
                        if (j10 != j11) {
                            this.f42763u = j11;
                            int i17 = c8856chM48214b.f45312a;
                            String strConcat = i17 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i17))) : "mhm1";
                            byte[] bArr = c8856chM48214b.f45315d;
                            m94 m94VarM52737t = null;
                            if (bArr != null && bArr.length > 0) {
                                m94VarM52737t = m94.m52737t(m93.f52495b, bArr);
                            }
                            gt5 gt5Var = new gt5();
                            gt5Var.m49949A(this.f42748f);
                            gt5Var.m50020t0(this.f42743a);
                            gt5Var.m50022u0("audio/mhm1");
                            gt5Var.m49999j(this.f42760r);
                            gt5Var.m50014q0(strConcat);
                            gt5Var.m50028x0(m94VarM52737t);
                            this.f42749g.mo47478b(gt5Var.m50013q());
                        }
                        this.f42764v = true;
                    } else if (i16 == 17) {
                        byte[] bArrM55239H2 = this.f42746d.m55239H();
                        gl2 gl2Var = new gl2(bArrM55239H2, bArrM55239H2.length);
                        if (gl2Var.m49765i()) {
                            gl2Var.m49764h(2);
                            iM49766j = gl2Var.m49766j(13);
                        }
                        this.f42762t = iM49766j;
                    } else if (i16 == 2) {
                        if (this.f42764v) {
                            this.f42753k = false;
                            i10 = 1;
                        } else {
                            i10 = 0;
                        }
                        int i18 = this.f42761s - this.f42762t;
                        double d10 = this.f42760r;
                        long jRound = Math.round(this.f42750h);
                        if (this.f42752j) {
                            this.f42752j = false;
                            this.f42750h = this.f42751i;
                        } else {
                            this.f42750h += (((double) i18) * 1000000.0d) / d10;
                        }
                        this.f42749g.mo47479e(jRound, i10, this.f42758p, 0, null);
                        this.f42764v = false;
                        this.f42762t = 0;
                        this.f42758p = 0;
                    }
                    this.f42747e = 1;
                }
            } else {
                rq2 rq2Var2 = this.f42744b;
                m46234d(rq2Var, rq2Var2, false);
                if (rq2Var2.m55234C() == 0) {
                    gl2 gl2Var2 = this.f42745c;
                    int iM55235D = rq2Var2.m55235D();
                    gl2Var2.m49758b(rq2Var2.m55239H(), iM55235D);
                    C8820bh c8820bh2 = this.f42759q;
                    if (C8894dh.m48213a(gl2Var2, c8820bh2)) {
                        this.f42757o = 0;
                        this.f42758p += c8820bh2.f44458c + iM55235D;
                        rq2Var2.m55238G(0);
                        this.f42749g.mo49521a(rq2Var2, rq2Var2.m55235D());
                        rq2Var2.m55279z(2);
                        this.f42746d.m55279z(c8820bh2.f44458c);
                        this.f42756n = true;
                        this.f42747e = 2;
                    } else if (rq2Var2.m55235D() < 15) {
                        rq2Var2.m55236E(rq2Var2.m55235D() + 1);
                    }
                }
                this.f42756n = false;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: b */
    public final void mo46236b(long j10, int i10) {
        this.f42754l = i10;
        if (!this.f42753k && (this.f42758p != 0 || !this.f42756n)) {
            this.f42752j = true;
        }
        if (j10 != -9223372036854775807L) {
            double d10 = j10;
            if (this.f42752j) {
                this.f42751i = d10;
            } else {
                this.f42750h = d10;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: c */
    public final void mo46237c(InterfaceC8919e6 interfaceC8919e6, C8857ci c8857ci) {
        c8857ci.m47787a();
        this.f42748f = c8857ci.m47789c();
        this.f42749g = interfaceC8919e6.mo46052y(c8857ci.m47788b(), 1);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9227mg
    /* JADX INFO: renamed from: k */
    public final void mo46238k() {
        this.f42747e = 0;
        this.f42755m = 0;
        this.f42744b.m55279z(2);
        this.f42757o = 0;
        this.f42758p = 0;
        this.f42760r = -2147483647;
        this.f42761s = -1;
        this.f42762t = 0;
        this.f42763u = -1L;
        this.f42764v = false;
        this.f42752j = false;
        this.f42756n = true;
        this.f42753k = true;
        this.f42750h = -9.223372036854776E18d;
        this.f42751i = -9.223372036854776E18d;
    }
}
