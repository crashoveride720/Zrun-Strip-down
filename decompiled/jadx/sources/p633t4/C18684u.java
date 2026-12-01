package p633t4;

import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import kg.AbstractC15407z;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: t4.u */
/* JADX INFO: loaded from: classes.dex */
public final class C18684u implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final String f94945a;

    /* JADX INFO: renamed from: f */
    public String f94950f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15888o0 f94951g;

    /* JADX INFO: renamed from: j */
    public boolean f94954j;

    /* JADX INFO: renamed from: l */
    public int f94956l;

    /* JADX INFO: renamed from: m */
    public int f94957m;

    /* JADX INFO: renamed from: o */
    public int f94959o;

    /* JADX INFO: renamed from: p */
    public int f94960p;

    /* JADX INFO: renamed from: t */
    public int f94964t;

    /* JADX INFO: renamed from: v */
    public boolean f94966v;

    /* JADX INFO: renamed from: e */
    public int f94949e = 0;

    /* JADX INFO: renamed from: b */
    public final C18615i0 f94946b = new C18615i0(new byte[15], 2);

    /* JADX INFO: renamed from: c */
    public final C18613h0 f94947c = new C18613h0();

    /* JADX INFO: renamed from: d */
    public final C18615i0 f94948d = new C18615i0();

    /* JADX INFO: renamed from: q */
    public C18685v.b f94961q = new C18685v.b();

    /* JADX INFO: renamed from: r */
    public int f94962r = -2147483647;

    /* JADX INFO: renamed from: s */
    public int f94963s = -1;

    /* JADX INFO: renamed from: u */
    public long f94965u = -1;

    /* JADX INFO: renamed from: k */
    public boolean f94955k = true;

    /* JADX INFO: renamed from: n */
    public boolean f94958n = true;

    /* JADX INFO: renamed from: h */
    public double f94952h = -9.223372036854776E18d;

    /* JADX INFO: renamed from: i */
    public double f94953i = -9.223372036854776E18d;

    public C18684u(String str) {
        this.f94945a = str;
    }

    /* JADX INFO: renamed from: k */
    private boolean m90677k(C18615i0 c18615i0) {
        int i10 = this.f94956l;
        if ((i10 & 2) == 0) {
            c18615i0.m90112a0(c18615i0.m90121j());
            return false;
        }
        if ((i10 & 4) != 0) {
            return true;
        }
        while (c18615i0.m90111a() > 0) {
            int i11 = this.f94957m << 8;
            this.f94957m = i11;
            int iM90096L = i11 | c18615i0.m90096L();
            this.f94957m = iM90096L;
            if (C18685v.m90688e(iM90096L)) {
                c18615i0.m90112a0(c18615i0.m90120g() - 3);
                this.f94957m = 0;
                return true;
            }
        }
        return false;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94949e = 0;
        this.f94957m = 0;
        this.f94946b.m90107W(2);
        this.f94959o = 0;
        this.f94960p = 0;
        this.f94962r = -2147483647;
        this.f94963s = -1;
        this.f94964t = 0;
        this.f94965u = -1L;
        this.f94966v = false;
        this.f94954j = false;
        this.f94958n = true;
        this.f94955k = true;
        this.f94952h = -9.223372036854776E18d;
        this.f94953i = -9.223372036854776E18d;
    }

    /* JADX INFO: renamed from: b */
    public final void m90678b(C18615i0 c18615i0, C18615i0 c18615i1, boolean z10) {
        int iM90120g = c18615i0.m90120g();
        int iMin = Math.min(c18615i0.m90111a(), c18615i1.m90111a());
        c18615i0.m90128q(c18615i1.m90119f(), c18615i1.m90120g(), iMin);
        c18615i1.m90114b0(iMin);
        if (z10) {
            c18615i0.m90112a0(iM90120g);
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) throws C17555d0 {
        C18598a.m90020i(this.f94951g);
        while (c18615i0.m90111a() > 0) {
            int i10 = this.f94949e;
            if (i10 != 0) {
                if (i10 == 1) {
                    m90678b(c18615i0, this.f94946b, false);
                    if (this.f94946b.m90111a() == 0) {
                        boolean zM90681i = m90681i();
                        C18615i0 c18615i1 = this.f94946b;
                        if (zM90681i) {
                            c18615i1.m90112a0(0);
                            InterfaceC15888o0 interfaceC15888o0 = this.f94951g;
                            C18615i0 c18615i2 = this.f94946b;
                            interfaceC15888o0.m81268f(c18615i2, c18615i2.m90121j());
                            this.f94946b.m90107W(2);
                            this.f94948d.m90107W(this.f94961q.f94969c);
                            this.f94958n = true;
                            this.f94949e = 2;
                        } else if (c18615i1.m90121j() < 15) {
                            C18615i0 c18615i3 = this.f94946b;
                            c18615i3.m90110Z(c18615i3.m90121j() + 1);
                            this.f94958n = false;
                        }
                    } else {
                        this.f94958n = false;
                    }
                } else {
                    if (i10 != 2) {
                        C11759a0.m64510a();
                        return;
                    }
                    if (m90682j(this.f94961q.f94967a)) {
                        m90678b(c18615i0, this.f94948d, true);
                    }
                    m90683l(c18615i0);
                    int i11 = this.f94959o;
                    C18685v.b bVar = this.f94961q;
                    if (i11 == bVar.f94969c) {
                        int i12 = bVar.f94967a;
                        if (i12 == 1) {
                            m90680h(new C18613h0(this.f94948d.m90119f()));
                        } else if (i12 == 17) {
                            this.f94964t = C18685v.m90689f(new C18613h0(this.f94948d.m90119f()));
                        } else if (i12 == 2) {
                            m90679g();
                        }
                        this.f94949e = 1;
                    }
                }
            } else if (m90677k(c18615i0)) {
                this.f94949e = 1;
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94956l = i10;
        if (!this.f94955k && (this.f94960p != 0 || !this.f94958n)) {
            this.f94954j = true;
        }
        if (j10 != -9223372036854775807L) {
            if (this.f94954j) {
                this.f94953i = j10;
            } else {
                this.f94952h = j10;
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94950f = dVar.m90613b();
        this.f94951g = interfaceC15893r.mo72503l(dVar.m90614c(), 1);
    }

    /* JADX INFO: renamed from: g */
    public final void m90679g() {
        int i10;
        if (this.f94966v) {
            this.f94955k = false;
            i10 = 1;
        } else {
            i10 = 0;
        }
        double d10 = (((double) (this.f94963s - this.f94964t)) * 1000000.0d) / ((double) this.f94962r);
        long jRound = Math.round(this.f94952h);
        if (this.f94954j) {
            this.f94954j = false;
            this.f94952h = this.f94953i;
        } else {
            this.f94952h += d10;
        }
        this.f94951g.mo72593b(jRound, i10, this.f94960p, 0, null);
        this.f94966v = false;
        this.f94964t = 0;
        this.f94960p = 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m90680h(C18613h0 c18613h0) throws C17555d0 {
        C18685v.c cVarM90691h = C18685v.m90691h(c18613h0);
        this.f94962r = cVarM90691h.f94971b;
        this.f94963s = cVarM90691h.f94972c;
        long j10 = this.f94965u;
        long j11 = this.f94961q.f94968b;
        if (j10 != j11) {
            this.f94965u = j11;
            int i10 = cVarM90691h.f94970a;
            String strConcat = i10 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i10))) : "mhm1";
            byte[] bArr = cVarM90691h.f94973d;
            this.f94951g.mo72592a(new C1072a.b().m5474j0(this.f94950f).m5461W(this.f94945a).m5489y0("audio/mhm1").m5490z0(this.f94962r).m5459U(strConcat).m5475k0((bArr == null || bArr.length <= 0) ? null : AbstractC15407z.m79721E(C18643w0.f94552f, bArr)).m5454P());
        }
        this.f94966v = true;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m90681i() throws C17555d0 {
        int iM90121j = this.f94946b.m90121j();
        this.f94947c.m90072o(this.f94946b.m90119f(), iM90121j);
        boolean zM90690g = C18685v.m90690g(this.f94947c, this.f94961q);
        if (zM90690g) {
            this.f94959o = 0;
            this.f94960p += this.f94961q.f94969c + iM90121j;
        }
        return zM90690g;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m90682j(int i10) {
        return i10 == 1 || i10 == 17;
    }

    /* JADX INFO: renamed from: l */
    public final void m90683l(C18615i0 c18615i0) {
        int iMin = Math.min(c18615i0.m90111a(), this.f94961q.f94969c - this.f94959o);
        this.f94951g.m81268f(c18615i0, iMin);
        this.f94959o += iMin;
    }
}
