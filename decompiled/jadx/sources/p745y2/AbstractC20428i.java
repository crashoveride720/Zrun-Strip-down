package p745y2;

import androidx.media3.common.C1072a;
import java.io.IOException;
import java.util.Objects;
import p321f3.InterfaceC13505c0;
import p321f3.InterfaceC13561z0;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;
import p631t2.InterfaceC18614i;
import p692w2.C19652f;
import p771z2.C20942a4;

/* JADX INFO: renamed from: y2.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20428i implements InterfaceC20513w3, InterfaceC20518x3 {

    /* JADX INFO: renamed from: b */
    public final int f100665b;

    /* JADX INFO: renamed from: d */
    public C20523y3 f100667d;

    /* JADX INFO: renamed from: e */
    public int f100668e;

    /* JADX INFO: renamed from: f */
    public C20942a4 f100669f;

    /* JADX INFO: renamed from: g */
    public InterfaceC18614i f100670g;

    /* JADX INFO: renamed from: h */
    public int f100671h;

    /* JADX INFO: renamed from: i */
    public InterfaceC13561z0 f100672i;

    /* JADX INFO: renamed from: j */
    public C1072a[] f100673j;

    /* JADX INFO: renamed from: k */
    public long f100674k;

    /* JADX INFO: renamed from: l */
    public long f100675l;

    /* JADX INFO: renamed from: n */
    public boolean f100677n;

    /* JADX INFO: renamed from: o */
    public boolean f100678o;

    /* JADX INFO: renamed from: q */
    public InterfaceC13505c0.b f100680q;

    /* JADX INFO: renamed from: r */
    public InterfaceC20518x3.a f100681r;

    /* JADX INFO: renamed from: a */
    public final Object f100664a = new Object();

    /* JADX INFO: renamed from: c */
    public final C20507v2 f100666c = new C20507v2();

    /* JADX INFO: renamed from: m */
    public long f100676m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: p */
    public AbstractC17569k0 f100679p = AbstractC17569k0.f89505a;

    public AbstractC20428i(int i10) {
        this.f100665b = i10;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: C */
    public final void mo96416C(int i10, C20942a4 c20942a4, InterfaceC18614i interfaceC18614i) {
        this.f100668e = i10;
        this.f100669f = c20942a4;
        this.f100670g = interfaceC18614i;
        mo78561f0();
    }

    @Override // p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: H */
    public final void mo96417H(InterfaceC20518x3.a aVar) {
        synchronized (this.f100664a) {
            this.f100681r = aVar;
        }
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: L */
    public final void mo96418L(C1072a[] c1072aArr, InterfaceC13561z0 interfaceC13561z0, long j10, long j11, InterfaceC13505c0.b bVar) throws C20471p0 {
        C18598a.m90018g(!this.f100677n);
        this.f100672i = interfaceC13561z0;
        this.f100680q = bVar;
        if (this.f100676m == Long.MIN_VALUE) {
            this.f100676m = j10;
        }
        this.f100673j = c1072aArr;
        this.f100674k = j11;
        mo9057m0(c1072aArr, j10, j11, bVar);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: N */
    public final void mo96419N(AbstractC17569k0 abstractC17569k0) {
        if (Objects.equals(this.f100679p, abstractC17569k0)) {
            return;
        }
        this.f100679p = abstractC17569k0;
        m96439n0(abstractC17569k0);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: P */
    public final void mo96420P(C20523y3 c20523y3, C1072a[] c1072aArr, InterfaceC13561z0 interfaceC13561z0, long j10, boolean z10, boolean z11, long j11, long j12, InterfaceC13505c0.b bVar) throws C20471p0 {
        C18598a.m90018g(this.f100671h == 0);
        this.f100667d = c20523y3;
        this.f100680q = bVar;
        this.f100671h = 1;
        mo635e0(z10, z11);
        mo96418L(c1072aArr, interfaceC13561z0, j11, j12, bVar);
        m96441p0(j11, z10);
    }

    /* JADX INFO: renamed from: R */
    public final C20471p0 m96421R(Throwable th2, C1072a c1072a, int i10) {
        return m96422S(th2, c1072a, false, i10);
    }

    /* JADX INFO: renamed from: S */
    public final C20471p0 m96422S(Throwable th2, C1072a c1072a, boolean z10, int i10) {
        int iM96828A;
        if (c1072a == null || this.f100678o) {
            iM96828A = 4;
        } else {
            this.f100678o = true;
            try {
                iM96828A = InterfaceC20518x3.m96828A(mo9055b(c1072a));
                this.f100678o = false;
            } catch (C20471p0 unused) {
                this.f100678o = false;
                iM96828A = 4;
            } catch (Throwable th3) {
                this.f100678o = false;
                throw th3;
            }
        }
        return C20471p0.m96540d(th2, getName(), m96426W(), c1072a, iM96828A, this.f100680q, z10, i10);
    }

    /* JADX INFO: renamed from: T */
    public final InterfaceC18614i m96423T() {
        return (InterfaceC18614i) C18598a.m90016e(this.f100670g);
    }

    /* JADX INFO: renamed from: U */
    public final C20523y3 m96424U() {
        return (C20523y3) C18598a.m90016e(this.f100667d);
    }

    /* JADX INFO: renamed from: V */
    public final C20507v2 m96425V() {
        this.f100666c.m96813a();
        return this.f100666c;
    }

    /* JADX INFO: renamed from: W */
    public final int m96426W() {
        return this.f100668e;
    }

    /* JADX INFO: renamed from: X */
    public final long m96427X() {
        return this.f100675l;
    }

    /* JADX INFO: renamed from: Y */
    public final C20942a4 m96428Y() {
        return (C20942a4) C18598a.m90016e(this.f100669f);
    }

    /* JADX INFO: renamed from: Z */
    public final C1072a[] m96429Z() {
        return (C1072a[]) C18598a.m90016e(this.f100673j);
    }

    /* JADX INFO: renamed from: a0 */
    public final long m96430a0() {
        return this.f100674k;
    }

    /* JADX INFO: renamed from: b0 */
    public final AbstractC17569k0 m96431b0() {
        return this.f100679p;
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m96432c0() {
        return mo96436i() ? this.f100677n : ((InterfaceC13561z0) C18598a.m90016e(this.f100672i)).mo72311c();
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: d */
    public final void mo96433d() {
        C18598a.m90018g(this.f100671h == 1);
        this.f100666c.m96813a();
        this.f100671h = 0;
        this.f100672i = null;
        this.f100673j = null;
        this.f100677n = false;
        mo633d0();
        this.f100680q = null;
    }

    /* JADX INFO: renamed from: d0 */
    public void mo633d0() {
    }

    /* JADX INFO: renamed from: e0 */
    public void mo635e0(boolean z10, boolean z11) throws C20471p0 {
    }

    @Override // p745y2.InterfaceC20513w3, p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: f */
    public final int mo96434f() {
        return this.f100665b;
    }

    /* JADX INFO: renamed from: f0 */
    public void mo78561f0() {
    }

    @Override // p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: g */
    public final void mo96435g() {
        synchronized (this.f100664a) {
            this.f100681r = null;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void mo636g0(long j10, boolean z10) throws C20471p0 {
    }

    @Override // p745y2.InterfaceC20513w3
    public final int getState() {
        return this.f100671h;
    }

    @Override // p745y2.InterfaceC20513w3
    public final InterfaceC13561z0 getStream() {
        return this.f100672i;
    }

    /* JADX INFO: renamed from: h0 */
    public void mo637h0() {
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: i */
    public final boolean mo96436i() {
        return this.f100676m == Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m96437i0() {
        InterfaceC20518x3.a aVar;
        synchronized (this.f100664a) {
            aVar = this.f100681r;
        }
        if (aVar != null) {
            aVar.mo74420c(this);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void mo638j0() {
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: k */
    public final void mo96438k() {
        this.f100677n = true;
    }

    /* JADX INFO: renamed from: k0 */
    public void mo639k0() throws C20471p0 {
    }

    /* JADX INFO: renamed from: l0 */
    public void mo640l0() {
    }

    /* JADX INFO: renamed from: m0 */
    public void mo9057m0(C1072a[] c1072aArr, long j10, long j11, InterfaceC13505c0.b bVar) throws C20471p0 {
    }

    /* JADX INFO: renamed from: n0 */
    public void m96439n0(AbstractC17569k0 abstractC17569k0) {
    }

    /* JADX INFO: renamed from: o0 */
    public final int m96440o0(C20507v2 c20507v2, C19652f c19652f, int i10) {
        int iMo72314f = ((InterfaceC13561z0) C18598a.m90016e(this.f100672i)).mo72314f(c20507v2, c19652f, i10);
        if (iMo72314f != -4) {
            if (iMo72314f == -5) {
                C1072a c1072a = (C1072a) C18598a.m90016e(c20507v2.f101089b);
                if (c1072a.f4709t != Long.MAX_VALUE) {
                    c20507v2.f101089b = c1072a.m5405b().m5452C0(c1072a.f4709t + this.f100674k).m5454P();
                }
            }
            return iMo72314f;
        }
        if (c19652f.m94044l()) {
            this.f100676m = Long.MIN_VALUE;
            return this.f100677n ? -4 : -3;
        }
        long j10 = c19652f.f98247f + this.f100674k;
        c19652f.f98247f = j10;
        this.f100676m = Math.max(this.f100676m, j10);
        return iMo72314f;
    }

    @Override // p745y2.C20503u3.b
    /* JADX INFO: renamed from: p */
    public void mo641p(int i10, Object obj) throws C20471p0 {
    }

    /* JADX INFO: renamed from: p0 */
    public final void m96441p0(long j10, boolean z10) throws C20471p0 {
        this.f100677n = false;
        this.f100675l = j10;
        this.f100676m = j10;
        mo636g0(j10, z10);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: q */
    public final void mo96442q() throws IOException {
        ((InterfaceC13561z0) C18598a.m90016e(this.f100672i)).mo72312d();
    }

    /* JADX INFO: renamed from: q0 */
    public int m96443q0(long j10) {
        return ((InterfaceC13561z0) C18598a.m90016e(this.f100672i)).mo72313e(j10 - this.f100674k);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: r */
    public final boolean mo96444r() {
        return this.f100677n;
    }

    @Override // p745y2.InterfaceC20513w3
    public final void release() {
        C18598a.m90018g(this.f100671h == 0);
        mo637h0();
    }

    @Override // p745y2.InterfaceC20513w3
    public final void reset() {
        C18598a.m90018g(this.f100671h == 0);
        this.f100666c.m96813a();
        mo638j0();
    }

    @Override // p745y2.InterfaceC20513w3
    public final void start() throws C20471p0 {
        C18598a.m90018g(this.f100671h == 1);
        this.f100671h = 2;
        mo639k0();
    }

    @Override // p745y2.InterfaceC20513w3
    public final void stop() {
        C18598a.m90018g(this.f100671h == 2);
        this.f100671h = 1;
        mo640l0();
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: t */
    public final InterfaceC20518x3 mo96445t() {
        return this;
    }

    /* JADX INFO: renamed from: w */
    public int mo69940w() throws C20471p0 {
        return 0;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: x */
    public final long mo96446x() {
        return this.f100676m;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: y */
    public final void mo96447y(long j10) throws C20471p0 {
        m96441p0(j10, false);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: z */
    public InterfaceC20527z2 mo658z() {
        return null;
    }
}
