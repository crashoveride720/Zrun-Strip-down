package p290dp;

import bo.C2019j;
import bo.InterfaceC2018i;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p739xn.C20221e0;
import p766yo.AbstractC20858j0;
import p766yo.C20868l0;
import p766yo.C20901t0;
import p766yo.InterfaceC20844g1;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20913w0;

/* JADX INFO: renamed from: dp.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C13198l extends AbstractC20858j0 implements InterfaceC20913w0 {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f74297i = AtomicIntegerFieldUpdater.newUpdater(C13198l.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC20913w0 f74298c;

    /* JADX INFO: renamed from: d */
    public final AbstractC20858j0 f74299d;

    /* JADX INFO: renamed from: e */
    public final int f74300e;

    /* JADX INFO: renamed from: f */
    public final String f74301f;

    /* JADX INFO: renamed from: g */
    public final C13208q<Runnable> f74302g;

    /* JADX INFO: renamed from: h */
    public final Object f74303h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: dp.l$a */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public Runnable f74304a;

        public a(Runnable runnable) {
            this.f74304a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f74304a.run();
                } catch (Throwable th2) {
                    C20868l0.m97957a(C2019j.f9277a, th2);
                }
                try {
                    Runnable runnableM70889H1 = C13198l.this.m70889H1();
                    if (runnableM70889H1 == null) {
                        return;
                    }
                    this.f74304a = runnableM70889H1;
                    i10++;
                    if (i10 >= 16 && C13194j.m70878d(C13198l.this.f74299d, C13198l.this)) {
                        C13194j.m70877c(C13198l.this.f74299d, C13198l.this, this);
                        return;
                    }
                } catch (Throwable th3) {
                    Object obj = C13198l.this.f74303h;
                    C13198l c13198l = C13198l.this;
                    synchronized (obj) {
                        C13198l.m70887G1().decrementAndGet(c13198l);
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13198l(AbstractC20858j0 abstractC20858j0, int i10, String str) {
        InterfaceC20913w0 interfaceC20913w0 = abstractC20858j0 instanceof InterfaceC20913w0 ? (InterfaceC20913w0) abstractC20858j0 : null;
        this.f74298c = interfaceC20913w0 == null ? C20901t0.m98050a() : interfaceC20913w0;
        this.f74299d = abstractC20858j0;
        this.f74300e = i10;
        this.f74301f = str;
        this.f74302g = new C13208q<>(false);
        this.f74303h = new Object();
    }

    /* JADX INFO: renamed from: G1 */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m70887G1() {
        return f74297i;
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: A1 */
    public AbstractC20858j0 mo70888A1(int i10, String str) {
        C13200m.m70901a(i10);
        return i10 >= this.f74300e ? C13200m.m70902b(this, str) : super.mo70888A1(i10, str);
    }

    /* JADX INFO: renamed from: H1 */
    public final Runnable m70889H1() {
        while (true) {
            Runnable runnableM70941e = this.f74302g.m70941e();
            if (runnableM70941e != null) {
                return runnableM70941e;
            }
            synchronized (this.f74303h) {
                f74297i.decrementAndGet(this);
                if (this.f74302g.m70940c() == 0) {
                    return null;
                }
                f74297i.incrementAndGet(this);
            }
        }
    }

    @Override // p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: I0 */
    public InterfaceC20844g1 mo70890I0(long j10, Runnable runnable, InterfaceC2018i interfaceC2018i) {
        return this.f74298c.mo70890I0(j10, runnable, interfaceC2018i);
    }

    /* JADX INFO: renamed from: I1 */
    public final boolean m70891I1() {
        synchronized (this.f74303h) {
            if (f74297i.get(this) >= this.f74300e) {
                return false;
            }
            f74297i.incrementAndGet(this);
            return true;
        }
    }

    @Override // p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: p0 */
    public void mo70892p0(long j10, InterfaceC20867l<? super C20221e0> interfaceC20867l) {
        this.f74298c.mo70892p0(j10, interfaceC20867l);
    }

    @Override // p766yo.AbstractC20858j0
    public String toString() {
        String str = this.f74301f;
        if (str != null) {
            return str;
        }
        return this.f74299d + ".limitedParallelism(" + this.f74300e + ')';
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: w1 */
    public void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        Runnable runnableM70889H1;
        this.f74302g.m70938a(runnable);
        if (f74297i.get(this) >= this.f74300e || !m70891I1() || (runnableM70889H1 = m70889H1()) == null) {
            return;
        }
        try {
            C13194j.m70877c(this.f74299d, this, new a(runnableM70889H1));
        } catch (Throwable th2) {
            f74297i.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: x1 */
    public void mo70894x1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        Runnable runnableM70889H1;
        this.f74302g.m70938a(runnable);
        if (f74297i.get(this) >= this.f74300e || !m70891I1() || (runnableM70889H1 = m70889H1()) == null) {
            return;
        }
        try {
            this.f74299d.mo70894x1(this, new a(runnableM70889H1));
        } catch (Throwable th2) {
            f74297i.decrementAndGet(this);
            throw th2;
        }
    }
}
