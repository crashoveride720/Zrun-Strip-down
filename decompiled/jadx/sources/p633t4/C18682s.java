package p633t4;

import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import java.util.Collections;
import p472m3.C15859a;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p567q2.C17555d0;
import p631t2.C18598a;
import p631t2.C18613h0;
import p631t2.C18615i0;

/* JADX INFO: renamed from: t4.s */
/* JADX INFO: loaded from: classes.dex */
public final class C18682s implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final String f94908a;

    /* JADX INFO: renamed from: b */
    public final int f94909b;

    /* JADX INFO: renamed from: c */
    public final String f94910c;

    /* JADX INFO: renamed from: d */
    public final C18615i0 f94911d;

    /* JADX INFO: renamed from: e */
    public final C18613h0 f94912e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15888o0 f94913f;

    /* JADX INFO: renamed from: g */
    public String f94914g;

    /* JADX INFO: renamed from: h */
    public C1072a f94915h;

    /* JADX INFO: renamed from: i */
    public int f94916i;

    /* JADX INFO: renamed from: j */
    public int f94917j;

    /* JADX INFO: renamed from: k */
    public int f94918k;

    /* JADX INFO: renamed from: l */
    public int f94919l;

    /* JADX INFO: renamed from: m */
    public long f94920m;

    /* JADX INFO: renamed from: n */
    public boolean f94921n;

    /* JADX INFO: renamed from: o */
    public int f94922o;

    /* JADX INFO: renamed from: p */
    public int f94923p;

    /* JADX INFO: renamed from: q */
    public int f94924q;

    /* JADX INFO: renamed from: r */
    public boolean f94925r;

    /* JADX INFO: renamed from: s */
    public long f94926s;

    /* JADX INFO: renamed from: t */
    public int f94927t;

    /* JADX INFO: renamed from: u */
    public long f94928u;

    /* JADX INFO: renamed from: v */
    public int f94929v;

    /* JADX INFO: renamed from: w */
    public String f94930w;

    public C18682s(String str, int i10, String str2) {
        this.f94908a = str;
        this.f94909b = i10;
        this.f94910c = str2;
        C18615i0 c18615i0 = new C18615i0(1024);
        this.f94911d = c18615i0;
        this.f94912e = new C18613h0(c18615i0.m90119f());
        this.f94920m = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: b */
    public static long m90666b(C18613h0 c18613h0) {
        return c18613h0.m90065h((c18613h0.m90065h(2) + 1) * 8);
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94916i = 0;
        this.f94920m = -9223372036854775807L;
        this.f94921n = false;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) throws C17555d0 {
        C18598a.m90020i(this.f94913f);
        while (c18615i0.m90111a() > 0) {
            int i10 = this.f94916i;
            if (i10 != 0) {
                if (i10 == 1) {
                    int iM90096L = c18615i0.m90096L();
                    if ((iM90096L & 224) == 224) {
                        this.f94919l = iM90096L;
                        this.f94916i = 2;
                    } else if (iM90096L != 86) {
                        this.f94916i = 0;
                    }
                } else if (i10 == 2) {
                    int iM90096L2 = ((this.f94919l & (-225)) << 8) | c18615i0.m90096L();
                    this.f94918k = iM90096L2;
                    if (iM90096L2 > this.f94911d.m90119f().length) {
                        m90673m(this.f94918k);
                    }
                    this.f94917j = 0;
                    this.f94916i = 3;
                } else {
                    if (i10 != 3) {
                        C11759a0.m64510a();
                        return;
                    }
                    int iMin = Math.min(c18615i0.m90111a(), this.f94918k - this.f94917j);
                    c18615i0.m90128q(this.f94912e.f94447a, this.f94917j, iMin);
                    int i11 = this.f94917j + iMin;
                    this.f94917j = i11;
                    if (i11 == this.f94918k) {
                        this.f94912e.m90073p(0);
                        m90667g(this.f94912e);
                        this.f94916i = 0;
                    }
                }
            } else if (c18615i0.m90096L() == 86) {
                this.f94916i = 1;
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94920m = j10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94913f = interfaceC15893r.mo72503l(dVar.m90614c(), 1);
        this.f94914g = dVar.m90613b();
    }

    /* JADX INFO: renamed from: g */
    public final void m90667g(C18613h0 c18613h0) throws C17555d0 {
        if (!c18613h0.m90064g()) {
            this.f94921n = true;
            m90672l(c18613h0);
        } else if (!this.f94921n) {
            return;
        }
        if (this.f94922o != 0) {
            throw C17555d0.m85644a(null, null);
        }
        if (this.f94923p != 0) {
            throw C17555d0.m85644a(null, null);
        }
        m90671k(c18613h0, m90670j(c18613h0));
        if (this.f94925r) {
            c18613h0.m90075r((int) this.f94926s);
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m90668h(C18613h0 c18613h0) throws C17555d0 {
        int iM90059b = c18613h0.m90059b();
        C15859a.b bVarM81103d = C15859a.m81103d(c18613h0, true);
        this.f94930w = bVarM81103d.f84140c;
        this.f94927t = bVarM81103d.f84138a;
        this.f94929v = bVarM81103d.f84139b;
        return iM90059b - c18613h0.m90059b();
    }

    /* JADX INFO: renamed from: i */
    public final void m90669i(C18613h0 c18613h0) {
        int iM90065h = c18613h0.m90065h(3);
        this.f94924q = iM90065h;
        if (iM90065h == 0) {
            c18613h0.m90075r(8);
            return;
        }
        if (iM90065h == 1) {
            c18613h0.m90075r(9);
            return;
        }
        if (iM90065h == 3 || iM90065h == 4 || iM90065h == 5) {
            c18613h0.m90075r(6);
        } else if (iM90065h == 6 || iM90065h == 7) {
            c18613h0.m90075r(1);
        } else {
            C11759a0.m64510a();
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m90670j(C18613h0 c18613h0) throws C17555d0 {
        int iM90065h;
        if (this.f94924q != 0) {
            throw C17555d0.m85644a(null, null);
        }
        int i10 = 0;
        do {
            iM90065h = c18613h0.m90065h(8);
            i10 += iM90065h;
        } while (iM90065h == 255);
        return i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m90671k(C18613h0 c18613h0, int i10) {
        int iM90062e = c18613h0.m90062e();
        int i11 = iM90062e & 7;
        C18615i0 c18615i0 = this.f94911d;
        if (i11 == 0) {
            c18615i0.m90112a0(iM90062e >> 3);
        } else {
            c18613h0.m90066i(c18615i0.m90119f(), 0, i10 * 8);
            this.f94911d.m90112a0(0);
        }
        this.f94913f.m81268f(this.f94911d, i10);
        C18598a.m90018g(this.f94920m != -9223372036854775807L);
        this.f94913f.mo72593b(this.f94920m, 1, i10, 0, null);
        this.f94920m += this.f94928u;
    }

    /* JADX INFO: renamed from: l */
    public final void m90672l(C18613h0 c18613h0) throws C17555d0 {
        boolean zM90064g;
        int iM90065h = c18613h0.m90065h(1);
        int iM90065h2 = iM90065h == 1 ? c18613h0.m90065h(1) : 0;
        this.f94922o = iM90065h2;
        if (iM90065h2 != 0) {
            throw C17555d0.m85644a(null, null);
        }
        if (iM90065h == 1) {
            m90666b(c18613h0);
        }
        if (!c18613h0.m90064g()) {
            throw C17555d0.m85644a(null, null);
        }
        this.f94923p = c18613h0.m90065h(6);
        int iM90065h3 = c18613h0.m90065h(4);
        int iM90065h4 = c18613h0.m90065h(3);
        if (iM90065h3 != 0 || iM90065h4 != 0) {
            throw C17555d0.m85644a(null, null);
        }
        if (iM90065h == 0) {
            int iM90062e = c18613h0.m90062e();
            int iM90668h = m90668h(c18613h0);
            c18613h0.m90073p(iM90062e);
            byte[] bArr = new byte[(iM90668h + 7) / 8];
            c18613h0.m90066i(bArr, 0, iM90668h);
            C1072a c1072aM5454P = new C1072a.b().m5474j0(this.f94914g).m5461W(this.f94910c).m5489y0("audio/mp4a-latm").m5459U(this.f94930w).m5458T(this.f94929v).m5490z0(this.f94927t).m5475k0(Collections.singletonList(bArr)).m5478n0(this.f94908a).m5487w0(this.f94909b).m5454P();
            if (!c1072aM5454P.equals(this.f94915h)) {
                this.f94915h = c1072aM5454P;
                this.f94928u = 1024000000 / ((long) c1072aM5454P.f4680H);
                this.f94913f.mo72592a(c1072aM5454P);
            }
        } else {
            c18613h0.m90075r(((int) m90666b(c18613h0)) - m90668h(c18613h0));
        }
        m90669i(c18613h0);
        boolean zM90064g2 = c18613h0.m90064g();
        this.f94925r = zM90064g2;
        this.f94926s = 0L;
        if (zM90064g2) {
            if (iM90065h == 1) {
                this.f94926s = m90666b(c18613h0);
            } else {
                do {
                    zM90064g = c18613h0.m90064g();
                    this.f94926s = (this.f94926s << 8) + ((long) c18613h0.m90065h(8));
                } while (zM90064g);
            }
        }
        if (c18613h0.m90064g()) {
            c18613h0.m90075r(8);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m90673m(int i10) {
        this.f94911d.m90107W(i10);
        this.f94912e.m90071n(this.f94911d.m90119f());
    }
}
