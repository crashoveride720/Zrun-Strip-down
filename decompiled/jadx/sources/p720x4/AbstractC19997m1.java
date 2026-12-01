package p720x4;

import androidx.media3.common.C1072a;
import p321f3.InterfaceC13505c0;
import p567q2.C17549a0;
import p614rp.C18248r0;
import p631t2.C18598a;
import p692w2.C19652f;
import p745y2.AbstractC20428i;
import p745y2.C20507v2;
import p745y2.InterfaceC20518x3;
import p745y2.InterfaceC20527z2;

/* JADX INFO: renamed from: x4.m1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19997m1 extends AbstractC20428i {

    /* JADX INFO: renamed from: A */
    public final C19652f f99225A;

    /* JADX INFO: renamed from: B */
    public boolean f99226B;

    /* JADX INFO: renamed from: C */
    public boolean f99227C;

    /* JADX INFO: renamed from: D */
    public boolean f99228D;

    /* JADX INFO: renamed from: s */
    public long f99229s;

    /* JADX INFO: renamed from: t */
    public InterfaceC19965f2 f99230t;

    /* JADX INFO: renamed from: u */
    public InterfaceC19977i f99231u;

    /* JADX INFO: renamed from: v */
    public boolean f99232v;

    /* JADX INFO: renamed from: w */
    public C1072a f99233w;

    /* JADX INFO: renamed from: x */
    public C1072a f99234x;

    /* JADX INFO: renamed from: y */
    public final C19956d3 f99235y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC19937a.c f99236z;

    public AbstractC19997m1(int i10, C19956d3 c19956d3, InterfaceC19937a.c cVar) {
        super(i10);
        this.f99235y = c19956d3;
        this.f99236z = cVar;
        this.f99225A = new C19652f(0);
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m94931A0(C19652f c19652f) {
        int iM96440o0 = m96440o0(m96425V(), c19652f, 0);
        if (iM96440o0 == -5) {
            C18248r0.m88772a("Format changes are not supported.");
            return false;
        }
        if (iM96440o0 != -4) {
            return false;
        }
        c19652f.m94058u();
        if (c19652f.m94044l()) {
            return true;
        }
        this.f99235y.m94720a(mo96434f(), c19652f.f98247f);
        return true;
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m94932B0() throws C20013q1 {
        C1072a c1072a = this.f99233w;
        if (c1072a != null && !this.f99227C) {
            return true;
        }
        if (c1072a == null) {
            C20507v2 c20507v2M96425V = m96425V();
            if (m96440o0(c20507v2M96425V, this.f99225A, 2) != -5) {
                return false;
            }
            C1072a c1072aMo94938y0 = mo94938y0((C1072a) C18598a.m90016e(c20507v2M96425V.f101089b));
            this.f99233w = c1072aMo94938y0;
            mo94937x0(c1072aMo94938y0);
            this.f99227C = this.f99236z.mo94572b(this.f99233w, 3);
        }
        if (this.f99227C) {
            if (C19961e3.m94736g(this.f99233w.f4704o) == 2 && !m94933r0()) {
                return false;
            }
            mo94885v0(this.f99233w);
            this.f99227C = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: C0 */
    public abstract boolean mo94883C0(C19652f c19652f);

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: a */
    public boolean mo629a() {
        return this.f99232v;
    }

    @Override // p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: b */
    public int mo9055b(C1072a c1072a) {
        return InterfaceC20518x3.m96837o(C17549a0.m85621j(c1072a.f4704o) == mo96434f() ? 4 : 0);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: c */
    public boolean mo631c() {
        return true;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: e0 */
    public void mo635e0(boolean z10, boolean z11) {
        this.f99235y.m94720a(mo96434f(), 0L);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: h */
    public void mo9056h(long j10, long j11) {
        try {
            if (this.f99226B && !mo629a() && m94932B0()) {
                if (this.f99231u != null) {
                    do {
                    } while ((m94933r0() ? mo94884s0() : false) | m94935u0());
                } else if (m94933r0()) {
                    while (m94934t0()) {
                    }
                }
            }
        } catch (C20013q1 e10) {
            this.f99226B = false;
            this.f99236z.mo94575f(e10);
        }
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: j0 */
    public void mo638j0() {
        InterfaceC19977i interfaceC19977i = this.f99231u;
        if (interfaceC19977i != null) {
            interfaceC19977i.release();
        }
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: k0 */
    public void mo639k0() {
        this.f99226B = true;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: l0 */
    public void mo640l0() {
        this.f99226B = false;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: m0 */
    public void mo9057m0(C1072a[] c1072aArr, long j10, long j11, InterfaceC13505c0.b bVar) {
        this.f99229s = j10;
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m94933r0() throws C20013q1 {
        if (this.f99230t != null) {
            return true;
        }
        if (this.f99234x == null) {
            if (this.f99231u == null || C19961e3.m94736g(this.f99233w.f4704o) != 1) {
                this.f99234x = mo94939z0(this.f99233w);
            } else {
                C1072a c1072aMo94824b = this.f99231u.mo94824b();
                if (c1072aMo94824b == null) {
                    return false;
                }
                this.f99234x = mo94939z0(c1072aMo94824b);
            }
        }
        InterfaceC19965f2 interfaceC19965f2Mo94571a = this.f99236z.mo94571a(this.f99234x);
        if (interfaceC19965f2Mo94571a == null) {
            return false;
        }
        this.f99230t = interfaceC19965f2Mo94571a;
        return true;
    }

    /* JADX INFO: renamed from: s0 */
    public abstract boolean mo94884s0() throws C20013q1;

    /* JADX INFO: renamed from: t0 */
    public final boolean m94934t0() {
        C19652f c19652fMo94703f = this.f99230t.mo94703f();
        if (c19652fMo94703f == null) {
            return false;
        }
        if (!this.f99228D) {
            if (!m94931A0(c19652fMo94703f)) {
                return false;
            }
            if (mo94883C0(c19652fMo94703f)) {
                return true;
            }
            this.f99228D = true;
        }
        boolean zM94044l = c19652fMo94703f.m94044l();
        if (!this.f99230t.mo94702a()) {
            return false;
        }
        this.f99228D = false;
        this.f99232v = zM94044l;
        return !zM94044l;
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m94935u0() throws C20013q1 {
        if (!this.f99231u.mo94828f(this.f99225A) || !m94931A0(this.f99225A)) {
            return false;
        }
        if (mo94883C0(this.f99225A)) {
            return true;
        }
        mo94936w0(this.f99225A);
        this.f99231u.mo94827e(this.f99225A);
        return true;
    }

    /* JADX INFO: renamed from: v0 */
    public abstract void mo94885v0(C1072a c1072a) throws C20013q1;

    /* JADX INFO: renamed from: w0 */
    public void mo94936w0(C19652f c19652f) {
    }

    /* JADX INFO: renamed from: x0 */
    public void mo94937x0(C1072a c1072a) {
    }

    /* JADX INFO: renamed from: y0 */
    public C1072a mo94938y0(C1072a c1072a) {
        return c1072a;
    }

    @Override // p745y2.AbstractC20428i, p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: z */
    public InterfaceC20527z2 mo658z() {
        return this.f99235y;
    }

    /* JADX INFO: renamed from: z0 */
    public C1072a mo94939z0(C1072a c1072a) {
        return c1072a;
    }
}
