package p745y2;

import java.io.IOException;
import p321f3.C13507d;
import p321f3.C13527j1;
import p321f3.C13544r;
import p321f3.InterfaceC13502b0;
import p321f3.InterfaceC13505c0;
import p321f3.InterfaceC13561z0;
import p359h3.AbstractC14121e0;
import p359h3.C14123f0;
import p359h3.InterfaceC14142y;
import p384i3.InterfaceC14464b;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;
import p631t2.C18642w;

/* JADX INFO: renamed from: y2.a3 */
/* JADX INFO: loaded from: classes.dex */
public final class C20384a3 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13502b0 f100455a;

    /* JADX INFO: renamed from: b */
    public final Object f100456b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13561z0[] f100457c;

    /* JADX INFO: renamed from: d */
    public final long f100458d;

    /* JADX INFO: renamed from: e */
    public boolean f100459e;

    /* JADX INFO: renamed from: f */
    public boolean f100460f;

    /* JADX INFO: renamed from: g */
    public boolean f100461g;

    /* JADX INFO: renamed from: h */
    public C20390b3 f100462h;

    /* JADX INFO: renamed from: i */
    public boolean f100463i;

    /* JADX INFO: renamed from: j */
    public final boolean[] f100464j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC20518x3[] f100465k;

    /* JADX INFO: renamed from: l */
    public final AbstractC14121e0 f100466l;

    /* JADX INFO: renamed from: m */
    public final C20486r3 f100467m;

    /* JADX INFO: renamed from: n */
    public C20384a3 f100468n;

    /* JADX INFO: renamed from: o */
    public C13527j1 f100469o;

    /* JADX INFO: renamed from: p */
    public C14123f0 f100470p;

    /* JADX INFO: renamed from: q */
    public long f100471q;

    /* JADX INFO: renamed from: y2.a3$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        C20384a3 mo96200a(C20390b3 c20390b3, long j10);
    }

    public C20384a3(InterfaceC20518x3[] interfaceC20518x3Arr, long j10, AbstractC14121e0 abstractC14121e0, InterfaceC14464b interfaceC14464b, C20486r3 c20486r3, C20390b3 c20390b3, C14123f0 c14123f0, long j11) {
        this.f100465k = interfaceC20518x3Arr;
        this.f100471q = j10;
        this.f100466l = abstractC14121e0;
        this.f100467m = c20486r3;
        InterfaceC13505c0.b bVar = c20390b3.f100475a;
        this.f100456b = bVar.f75577a;
        this.f100462h = c20390b3;
        this.f100458d = j11;
        this.f100469o = C13527j1.f75718d;
        this.f100470p = c14123f0;
        this.f100457c = new InterfaceC13561z0[interfaceC20518x3Arr.length];
        this.f100464j = new boolean[interfaceC20518x3Arr.length];
        this.f100455a = m96169f(bVar, c20486r3, interfaceC14464b, c20390b3.f100476b, c20390b3.f100478d, c20390b3.f100480f);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC13502b0 m96169f(InterfaceC13505c0.b bVar, C20486r3 c20486r3, InterfaceC14464b interfaceC14464b, long j10, long j11, boolean z10) {
        InterfaceC13502b0 interfaceC13502b0M96585h = c20486r3.m96585h(bVar, interfaceC14464b, j10);
        return j11 != -9223372036854775807L ? new C13507d(interfaceC13502b0M96585h, !z10, 0L, j11) : interfaceC13502b0M96585h;
    }

    /* JADX INFO: renamed from: y */
    public static void m96170y(C20486r3 c20486r3, InterfaceC13502b0 interfaceC13502b0) {
        try {
            if (interfaceC13502b0 instanceof C13507d) {
                c20486r3.m96598z(((C13507d) interfaceC13502b0).f75597a);
            } else {
                c20486r3.m96598z(interfaceC13502b0);
            }
        } catch (RuntimeException e10) {
            C18642w.m90340e("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m96171A(C20384a3 c20384a3) {
        if (c20384a3 == this.f100468n) {
            return;
        }
        m96181g();
        this.f100468n = c20384a3;
        m96183i();
    }

    /* JADX INFO: renamed from: B */
    public void m96172B(long j10) {
        this.f100471q = j10;
    }

    /* JADX INFO: renamed from: C */
    public long m96173C(long j10) {
        return j10 - m96187m();
    }

    /* JADX INFO: renamed from: D */
    public long m96174D(long j10) {
        return j10 + m96187m();
    }

    /* JADX INFO: renamed from: E */
    public void m96175E() {
        InterfaceC13502b0 interfaceC13502b0 = this.f100455a;
        if (interfaceC13502b0 instanceof C13507d) {
            long j10 = this.f100462h.f100478d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((C13507d) interfaceC13502b0).m72309u(0L, j10);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m96176a(C14123f0 c14123f0, long j10, boolean z10) {
        return m96177b(c14123f0, j10, z10, new boolean[this.f100465k.length]);
    }

    /* JADX INFO: renamed from: b */
    public long m96177b(C14123f0 c14123f0, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= c14123f0.f77969a) {
                break;
            }
            boolean[] zArr2 = this.f100464j;
            if (z10 || !c14123f0.m74379b(this.f100470p, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        m96182h(this.f100457c);
        m96181g();
        this.f100470p = c14123f0;
        m96183i();
        long jMo72263p = this.f100455a.mo72263p(c14123f0.f77971c, this.f100464j, this.f100457c, zArr, j10);
        m96178c(this.f100457c);
        this.f100461g = false;
        int i11 = 0;
        while (true) {
            InterfaceC13561z0[] interfaceC13561z0Arr = this.f100457c;
            if (i11 >= interfaceC13561z0Arr.length) {
                return jMo72263p;
            }
            if (interfaceC13561z0Arr[i11] != null) {
                C18598a.m90018g(c14123f0.m74380c(i11));
                if (this.f100465k[i11].mo96434f() != -2) {
                    this.f100461g = true;
                }
            } else {
                C18598a.m90018g(c14123f0.f77971c[i11] == null);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m96178c(InterfaceC13561z0[] interfaceC13561z0Arr) {
        int i10 = 0;
        while (true) {
            InterfaceC20518x3[] interfaceC20518x3Arr = this.f100465k;
            if (i10 >= interfaceC20518x3Arr.length) {
                return;
            }
            if (interfaceC20518x3Arr[i10].mo96434f() == -2 && this.f100470p.m74380c(i10)) {
                interfaceC13561z0Arr[i10] = new C13544r();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m96179d(C20390b3 c20390b3) {
        if (!C20402d3.m96338e(this.f100462h.f100479e, c20390b3.f100479e)) {
            return false;
        }
        C20390b3 c20390b4 = this.f100462h;
        return c20390b4.f100476b == c20390b3.f100476b && c20390b4.f100475a.equals(c20390b3.f100475a);
    }

    /* JADX INFO: renamed from: e */
    public void m96180e(C20522y2 c20522y2) {
        C18598a.m90018g(m96195u());
        this.f100455a.mo72255f(c20522y2);
    }

    /* JADX INFO: renamed from: g */
    public final void m96181g() {
        if (!m96195u()) {
            return;
        }
        int i10 = 0;
        while (true) {
            C14123f0 c14123f0 = this.f100470p;
            if (i10 >= c14123f0.f77969a) {
                return;
            }
            boolean zM74380c = c14123f0.m74380c(i10);
            InterfaceC14142y interfaceC14142y = this.f100470p.f77971c[i10];
            if (zM74380c && interfaceC14142y != null) {
                interfaceC14142y.mo74335d();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m96182h(InterfaceC13561z0[] interfaceC13561z0Arr) {
        int i10 = 0;
        while (true) {
            InterfaceC20518x3[] interfaceC20518x3Arr = this.f100465k;
            if (i10 >= interfaceC20518x3Arr.length) {
                return;
            }
            if (interfaceC20518x3Arr[i10].mo96434f() == -2) {
                interfaceC13561z0Arr[i10] = null;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m96183i() {
        if (!m96195u()) {
            return;
        }
        int i10 = 0;
        while (true) {
            C14123f0 c14123f0 = this.f100470p;
            if (i10 >= c14123f0.f77969a) {
                return;
            }
            boolean zM74380c = c14123f0.m74380c(i10);
            InterfaceC14142y interfaceC14142y = this.f100470p.f77971c[i10];
            if (zM74380c && interfaceC14142y != null) {
                interfaceC14142y.mo74338j();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: j */
    public long m96184j() {
        if (!this.f100460f) {
            return this.f100462h.f100476b;
        }
        long jMo72253c = this.f100461g ? this.f100455a.mo72253c() : Long.MIN_VALUE;
        return jMo72253c == Long.MIN_VALUE ? this.f100462h.f100479e : jMo72253c;
    }

    /* JADX INFO: renamed from: k */
    public C20384a3 m96185k() {
        return this.f100468n;
    }

    /* JADX INFO: renamed from: l */
    public long m96186l() {
        if (this.f100460f) {
            return this.f100455a.mo72251a();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: m */
    public long m96187m() {
        return this.f100471q;
    }

    /* JADX INFO: renamed from: n */
    public long m96188n() {
        return this.f100462h.f100476b + this.f100471q;
    }

    /* JADX INFO: renamed from: o */
    public C13527j1 m96189o() {
        return this.f100469o;
    }

    /* JADX INFO: renamed from: p */
    public C14123f0 m96190p() {
        return this.f100470p;
    }

    /* JADX INFO: renamed from: q */
    public void m96191q(float f10, AbstractC17569k0 abstractC17569k0, boolean z10) throws C20471p0 {
        this.f100460f = true;
        this.f100469o = this.f100455a.mo72260k();
        C14123f0 c14123f0M96199z = m96199z(f10, abstractC17569k0, z10);
        C20390b3 c20390b3 = this.f100462h;
        long jMax = c20390b3.f100476b;
        long j10 = c20390b3.f100479e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jM96176a = m96176a(c14123f0M96199z, jMax, false);
        long j11 = this.f100471q;
        C20390b3 c20390b4 = this.f100462h;
        this.f100471q = j11 + (c20390b4.f100476b - jM96176a);
        this.f100462h = c20390b4.m96204b(jM96176a);
    }

    /* JADX INFO: renamed from: r */
    public boolean m96192r() {
        try {
            if (this.f100460f) {
                for (InterfaceC13561z0 interfaceC13561z0 : this.f100457c) {
                    if (interfaceC13561z0 != null) {
                        interfaceC13561z0.mo72312d();
                    }
                }
            } else {
                this.f100455a.mo72259i();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: s */
    public boolean m96193s() {
        if (this.f100460f) {
            return !this.f100461g || this.f100455a.mo72253c() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public boolean m96194t() {
        if (this.f100460f) {
            return m96193s() || m96184j() - this.f100462h.f100476b >= this.f100458d;
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m96195u() {
        return this.f100468n == null;
    }

    /* JADX INFO: renamed from: v */
    public void m96196v(InterfaceC13502b0.a aVar, long j10) {
        this.f100459e = true;
        this.f100455a.mo72264v(aVar, j10);
    }

    /* JADX INFO: renamed from: w */
    public void m96197w(long j10) {
        C18598a.m90018g(m96195u());
        if (this.f100460f) {
            this.f100455a.mo72254d(m96173C(j10));
        }
    }

    /* JADX INFO: renamed from: x */
    public void m96198x() {
        m96181g();
        m96170y(this.f100467m, this.f100455a);
    }

    /* JADX INFO: renamed from: z */
    public C14123f0 m96199z(float f10, AbstractC17569k0 abstractC17569k0, boolean z10) throws C20471p0 {
        C14123f0 c14123f0Mo74352j = this.f100466l.mo74352j(this.f100465k, m96189o(), this.f100462h.f100475a, abstractC17569k0);
        for (int i10 = 0; i10 < c14123f0Mo74352j.f77969a; i10++) {
            boolean zM74380c = c14123f0Mo74352j.m74380c(i10);
            InterfaceC14142y[] interfaceC14142yArr = c14123f0Mo74352j.f77971c;
            boolean z11 = true;
            if (zM74380c) {
                if (interfaceC14142yArr[i10] == null && this.f100465k[i10].mo96434f() != -2) {
                    z11 = false;
                }
                C18598a.m90018g(z11);
            } else {
                C18598a.m90018g(interfaceC14142yArr[i10] == null);
            }
        }
        for (InterfaceC14142y interfaceC14142y : c14123f0Mo74352j.f77971c) {
            if (interfaceC14142y != null) {
                interfaceC14142y.mo74337f(f10);
                interfaceC14142y.mo74344i(z10);
            }
        }
        return c14123f0Mo74352j;
    }
}
