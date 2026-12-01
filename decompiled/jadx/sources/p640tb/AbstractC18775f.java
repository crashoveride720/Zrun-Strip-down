package p640tb;

import java.io.IOException;
import p456ld.C15678a;
import p456ld.InterfaceC15712u;
import p603rc.InterfaceC18065i0;
import p655ub.C19027o1;
import p701wb.C19692g;

/* JADX INFO: renamed from: tb.f */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18775f implements InterfaceC18872z2, InterfaceC18754a3 {

    /* JADX INFO: renamed from: a */
    public final int f95337a;

    /* JADX INFO: renamed from: c */
    public C18759b3 f95339c;

    /* JADX INFO: renamed from: d */
    public int f95340d;

    /* JADX INFO: renamed from: e */
    public C19027o1 f95341e;

    /* JADX INFO: renamed from: f */
    public int f95342f;

    /* JADX INFO: renamed from: g */
    public InterfaceC18065i0 f95343g;

    /* JADX INFO: renamed from: h */
    public C18822o1[] f95344h;

    /* JADX INFO: renamed from: i */
    public long f95345i;

    /* JADX INFO: renamed from: j */
    public long f95346j;

    /* JADX INFO: renamed from: l */
    public boolean f95348l;

    /* JADX INFO: renamed from: m */
    public boolean f95349m;

    /* JADX INFO: renamed from: b */
    public final C18827p1 f95338b = new C18827p1();

    /* JADX INFO: renamed from: k */
    public long f95347k = Long.MIN_VALUE;

    public AbstractC18775f(int i10) {
        this.f95337a = i10;
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: B */
    public final void mo91076B(int i10, C19027o1 c19027o1) {
        this.f95340d = i10;
        this.f95341e = c19027o1;
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: C */
    public final void mo91077C(C18759b3 c18759b3, C18822o1[] c18822o1Arr, InterfaceC18065i0 interfaceC18065i0, long j10, boolean z10, boolean z11, long j11, long j12) throws C18835r {
        C15678a.m80394f(this.f95342f == 0);
        this.f95339c = c18759b3;
        this.f95342f = 1;
        mo76979O(z10, z11);
        mo91078D(c18822o1Arr, interfaceC18065i0, j11, j12);
        m91088V(j10, z10);
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: D */
    public final void mo91078D(C18822o1[] c18822o1Arr, InterfaceC18065i0 interfaceC18065i0, long j10, long j11) throws C18835r {
        C15678a.m80394f(!this.f95348l);
        this.f95343g = interfaceC18065i0;
        if (this.f95347k == Long.MIN_VALUE) {
            this.f95347k = j10;
        }
        this.f95344h = c18822o1Arr;
        this.f95345i = j11;
        mo45229T(c18822o1Arr, j10, j11);
    }

    /* JADX INFO: renamed from: F */
    public final C18835r m91079F(Throwable th2, C18822o1 c18822o1, int i10) {
        return m91080G(th2, c18822o1, false, i10);
    }

    /* JADX INFO: renamed from: G */
    public final C18835r m91080G(Throwable th2, C18822o1 c18822o1, boolean z10, int i10) {
        int iM90922A;
        if (c18822o1 == null || this.f95349m) {
            iM90922A = 4;
        } else {
            this.f95349m = true;
            try {
                iM90922A = InterfaceC18754a3.m90922A(mo45235b(c18822o1));
                this.f95349m = false;
            } catch (C18835r unused) {
                this.f95349m = false;
                iM90922A = 4;
            } catch (Throwable th3) {
                this.f95349m = false;
                throw th3;
            }
        }
        return C18835r.m91513g(th2, getName(), m91083J(), c18822o1, iM90922A, z10, i10);
    }

    /* JADX INFO: renamed from: H */
    public final C18759b3 m91081H() {
        return (C18759b3) C15678a.m80393e(this.f95339c);
    }

    /* JADX INFO: renamed from: I */
    public final C18827p1 m91082I() {
        this.f95338b.m91494a();
        return this.f95338b;
    }

    /* JADX INFO: renamed from: J */
    public final int m91083J() {
        return this.f95340d;
    }

    /* JADX INFO: renamed from: K */
    public final C19027o1 m91084K() {
        return (C19027o1) C15678a.m80393e(this.f95341e);
    }

    /* JADX INFO: renamed from: L */
    public final C18822o1[] m91085L() {
        return (C18822o1[]) C15678a.m80393e(this.f95344h);
    }

    /* JADX INFO: renamed from: M */
    public final boolean m91086M() {
        return mo91091i() ? this.f95348l : ((InterfaceC18065i0) C15678a.m80393e(this.f95343g)).mo88028c();
    }

    /* JADX INFO: renamed from: N */
    public abstract void mo45227N();

    /* JADX INFO: renamed from: O */
    public void mo76979O(boolean z10, boolean z11) throws C18835r {
    }

    /* JADX INFO: renamed from: P */
    public abstract void mo45228P(long j10, boolean z10) throws C18835r;

    /* JADX INFO: renamed from: Q */
    public void mo76982Q() {
    }

    /* JADX INFO: renamed from: R */
    public void mo76984R() throws C18835r {
    }

    /* JADX INFO: renamed from: S */
    public void mo76986S() {
    }

    /* JADX INFO: renamed from: T */
    public abstract void mo45229T(C18822o1[] c18822o1Arr, long j10, long j11) throws C18835r;

    /* JADX INFO: renamed from: U */
    public final int m91087U(C18827p1 c18827p1, C19692g c19692g, int i10) {
        int iMo88026a = ((InterfaceC18065i0) C15678a.m80393e(this.f95343g)).mo88026a(c18827p1, c19692g, i10);
        if (iMo88026a != -4) {
            if (iMo88026a == -5) {
                C18822o1 c18822o1 = (C18822o1) C15678a.m80393e(c18827p1.f95686b);
                if (c18822o1.f95618p != Long.MAX_VALUE) {
                    c18827p1.f95686b = c18822o1.m91414b().m91478i0(c18822o1.f95618p + this.f95345i).m91448E();
                }
            }
            return iMo88026a;
        }
        if (c19692g.m94174n()) {
            this.f95347k = Long.MIN_VALUE;
            return this.f95348l ? -4 : -3;
        }
        long j10 = c19692g.f98373e + this.f95345i;
        c19692g.f98373e = j10;
        this.f95347k = Math.max(this.f95347k, j10);
        return iMo88026a;
    }

    /* JADX INFO: renamed from: V */
    public final void m91088V(long j10, boolean z10) throws C18835r {
        this.f95348l = false;
        this.f95346j = j10;
        this.f95347k = j10;
        mo45228P(j10, z10);
    }

    /* JADX INFO: renamed from: W */
    public int m91089W(long j10) {
        return ((InterfaceC18065i0) C15678a.m80393e(this.f95343g)).mo88030e(j10 - this.f95345i);
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: d */
    public final void mo91090d() {
        C15678a.m80394f(this.f95342f == 1);
        this.f95338b.m91494a();
        this.f95342f = 0;
        this.f95343g = null;
        this.f95344h = null;
        this.f95348l = false;
        mo45227N();
    }

    @Override // p640tb.InterfaceC18872z2, p640tb.InterfaceC18754a3
    /* JADX INFO: renamed from: f */
    public final int mo90930f() {
        return this.f95337a;
    }

    @Override // p640tb.InterfaceC18872z2
    public final int getState() {
        return this.f95342f;
    }

    @Override // p640tb.InterfaceC18872z2
    public final InterfaceC18065i0 getStream() {
        return this.f95343g;
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: i */
    public final boolean mo91091i() {
        return this.f95347k == Long.MIN_VALUE;
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: k */
    public final void mo91092k() {
        this.f95348l = true;
    }

    @Override // p640tb.C18852u2.b
    /* JADX INFO: renamed from: p */
    public void mo81523p(int i10, Object obj) throws C18835r {
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: q */
    public final void mo91093q() throws IOException {
        ((InterfaceC18065i0) C15678a.m80393e(this.f95343g)).mo88029d();
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: r */
    public final boolean mo91094r() {
        return this.f95348l;
    }

    @Override // p640tb.InterfaceC18872z2
    public final void reset() {
        C15678a.m80394f(this.f95342f == 0);
        this.f95338b.m91494a();
        mo76982Q();
    }

    @Override // p640tb.InterfaceC18872z2
    public final void start() throws C18835r {
        C15678a.m80394f(this.f95342f == 1);
        this.f95342f = 2;
        mo76984R();
    }

    @Override // p640tb.InterfaceC18872z2
    public final void stop() {
        C15678a.m80394f(this.f95342f == 2);
        this.f95342f = 1;
        mo76986S();
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: t */
    public final InterfaceC18754a3 mo91095t() {
        return this;
    }

    /* JADX INFO: renamed from: w */
    public int mo77033w() throws C18835r {
        return 0;
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: x */
    public final long mo91096x() {
        return this.f95347k;
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: y */
    public final void mo91097y(long j10) throws C18835r {
        m91088V(j10, false);
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: z */
    public InterfaceC15712u mo91098z() {
        return null;
    }
}
