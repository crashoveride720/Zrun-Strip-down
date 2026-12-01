package p338fp;

import android.support.v4.media.session.PlaybackStateCompat;
import com.efs.sdk.memleaksdk.monitor.internal.C8347a0;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import p290dp.C13185e0;
import p290dp.C13220z;
import p508o6.C16666h;
import p614rp.C18208a1;
import p614rp.C18254u0;
import p739xn.C20221e0;
import p766yo.C20822c;
import p766yo.C20893r0;
import to.C18912h;

/* JADX INFO: renamed from: fp.a */
/* JADX INFO: loaded from: classes5.dex */
public final class ExecutorC13784a implements Executor, Closeable {

    /* JADX INFO: renamed from: h */
    public static final a f76695h = new a(null);

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicLongFieldUpdater f76696i = AtomicLongFieldUpdater.newUpdater(ExecutorC13784a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ AtomicLongFieldUpdater f76697j = AtomicLongFieldUpdater.newUpdater(ExecutorC13784a.class, "controlState$volatile");

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f76698k = AtomicIntegerFieldUpdater.newUpdater(ExecutorC13784a.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: l */
    public static final C13185e0 f76699l = new C13185e0("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a */
    public final int f76700a;

    /* JADX INFO: renamed from: b */
    public final int f76701b;

    /* JADX INFO: renamed from: c */
    public final long f76702c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d */
    public final String f76703d;

    /* JADX INFO: renamed from: e */
    public final C13787d f76704e;

    /* JADX INFO: renamed from: f */
    public final C13787d f76705f;

    /* JADX INFO: renamed from: g */
    public final C13220z<c> f76706g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: fp.a$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f76707a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f76707a = iArr;
        }
    }

    /* JADX INFO: renamed from: fp.a$d */
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;


        /* JADX INFO: renamed from: g */
        public static final /* synthetic */ InterfaceC13781a f76723g = C13782b.m73170a(m73218a());
    }

    public ExecutorC13784a(int i10, int i11, long j10, String str) {
        this.f76700a = i10;
        this.f76701b = i11;
        this.f76702c = j10;
        this.f76703d = str;
        if (i10 < 1) {
            C18254u0.m88793a("Core pool size ", i10, " should be at least 1");
            throw null;
        }
        if (i11 < i10) {
            C18208a1.m88517a("Max pool size ", i11, " should be greater than or equals to core pool size ", i10);
            throw null;
        }
        if (i11 > 2097150) {
            C18254u0.m88793a("Max pool size ", i11, " should not exceed maximal supported number of threads 2097150");
            throw null;
        }
        if (j10 <= 0) {
            C8347a0.m44115a("Idle worker keep alive time ", j10, " must be positive");
            throw null;
        }
        this.f76704e = new C13787d();
        this.f76705f = new C13787d();
        this.f76706g = new C13220z<>((i10 + 1) * 2);
        this.controlState$volatile = ((long) i10) << 42;
    }

    /* JADX INFO: renamed from: J0 */
    public static /* synthetic */ boolean m73176J0(ExecutorC13784a executorC13784a, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f76697j.get(executorC13784a);
        }
        return executorC13784a.m73187I0(j10);
    }

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ void m73177P(ExecutorC13784a executorC13784a, Runnable runnable, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        executorC13784a.m73185F(runnable, z10, z11);
    }

    /* JADX INFO: renamed from: W */
    public static final /* synthetic */ AtomicLongFieldUpdater m73178W() {
        return f76697j;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m73182A0(long j10) {
        if (m73189f1() || m73187I0(j10)) {
            return;
        }
        m73189f1();
    }

    /* JADX INFO: renamed from: D */
    public final c m73183D() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !C15526s.m79938b(ExecutorC13784a.this, this)) {
            return null;
        }
        return cVar;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m73184E0() {
        if (m73189f1() || m73176J0(this, 0L, 1, null)) {
            return;
        }
        m73189f1();
    }

    /* JADX INFO: renamed from: F */
    public final void m73185F(Runnable runnable, boolean z10, boolean z11) {
        C20822c.m97783a();
        AbstractRunnableC13791h abstractRunnableC13791hM73194n = m73194n(runnable, z10);
        boolean z12 = abstractRunnableC13791hM73194n.f76734b;
        long jAddAndGet = z12 ? f76697j.addAndGet(this, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) : 0L;
        AbstractRunnableC13791h abstractRunnableC13791hM73186H0 = m73186H0(m73183D(), abstractRunnableC13791hM73194n, z11);
        if (abstractRunnableC13791hM73186H0 == null || m73192j(abstractRunnableC13791hM73186H0)) {
            if (z12) {
                m73182A0(jAddAndGet);
                return;
            } else {
                m73184E0();
                return;
            }
        }
        throw new RejectedExecutionException(this.f76703d + " was terminated");
    }

    /* JADX INFO: renamed from: H0 */
    public final AbstractRunnableC13791h m73186H0(c cVar, AbstractRunnableC13791h abstractRunnableC13791h, boolean z10) {
        d dVar;
        if (cVar == null || (dVar = cVar.f76711c) == d.TERMINATED) {
            return abstractRunnableC13791h;
        }
        if (!abstractRunnableC13791h.f76734b && dVar == d.BLOCKING) {
            return abstractRunnableC13791h;
        }
        cVar.f76715g = true;
        return cVar.f76709a.m73230a(abstractRunnableC13791h, z10);
    }

    /* JADX INFO: renamed from: I0 */
    public final boolean m73187I0(long j10) {
        if (C18912h.m91892d(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0) < this.f76700a) {
            int iM73193m = m73193m();
            if (iM73193m == 1 && this.f76700a > 1) {
                m73193m();
            }
            if (iM73193m > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m73197x0(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        m73177P(this, runnable, false, false, 6, null);
    }

    /* JADX INFO: renamed from: f0 */
    public final int m73188f0(c cVar) {
        Object objM73205g = cVar.m73205g();
        while (objM73205g != f76699l) {
            if (objM73205g == null) {
                return 0;
            }
            c cVar2 = (c) objM73205g;
            int iM73204f = cVar2.m73204f();
            if (iM73204f != 0) {
                return iM73204f;
            }
            objM73205g = cVar2.m73205g();
        }
        return -1;
    }

    /* JADX INFO: renamed from: f1 */
    public final boolean m73189f1() {
        c cVarM73190h0;
        do {
            cVarM73190h0 = m73190h0();
            if (cVarM73190h0 == null) {
                return false;
            }
        } while (!c.f76708i.compareAndSet(cVarM73190h0, -1, 0));
        LockSupport.unpark(cVarM73190h0);
        return true;
    }

    /* JADX INFO: renamed from: h0 */
    public final c m73190h0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f76696i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c cVarM70978b = this.f76706g.m70978b((int) (2097151 & j10));
            if (cVarM70978b == null) {
                return null;
            }
            long j11 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j10) & (-2097152);
            int iM73188f0 = m73188f0(cVarM70978b);
            if (iM73188f0 >= 0 && f76696i.compareAndSet(this, j10, ((long) iM73188f0) | j11)) {
                cVarM70978b.m73212o(f76699l);
                return cVarM70978b;
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m73191i0(c cVar) {
        long j10;
        long j11;
        int iM73204f;
        if (cVar.m73205g() != f76699l) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f76696i;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            j11 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j10) & (-2097152);
            iM73204f = cVar.m73204f();
            cVar.m73212o(this.f76706g.m70978b((int) (2097151 & j10)));
        } while (!f76696i.compareAndSet(this, j10, j11 | ((long) iM73204f)));
        return true;
    }

    public final boolean isTerminated() {
        return f76698k.get(this) == 1;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m73192j(AbstractRunnableC13791h abstractRunnableC13791h) {
        return abstractRunnableC13791h.f76734b ? this.f76705f.m70938a(abstractRunnableC13791h) : this.f76704e.m70938a(abstractRunnableC13791h);
    }

    /* JADX INFO: renamed from: m */
    public final int m73193m() {
        synchronized (this.f76706g) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j10 = f76697j.get(this);
                int i10 = (int) (j10 & 2097151);
                int iM91892d = C18912h.m91892d(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iM91892d >= this.f76700a) {
                    return 0;
                }
                if (i10 >= this.f76701b) {
                    return 0;
                }
                int i11 = ((int) (m73178W().get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f76706g.m70978b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i11);
                this.f76706g.m70979c(i11, cVar);
                if (i11 != ((int) (2097151 & f76697j.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = iM91892d + 1;
                cVar.start();
                return i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final AbstractRunnableC13791h m73194n(Runnable runnable, boolean z10) {
        long jMo73220a = C13793j.f76741f.mo73220a();
        if (!(runnable instanceof AbstractRunnableC13791h)) {
            return C13793j.m73224b(runnable, jMo73220a, z10);
        }
        AbstractRunnableC13791h abstractRunnableC13791h = (AbstractRunnableC13791h) runnable;
        abstractRunnableC13791h.f76733a = jMo73220a;
        abstractRunnableC13791h.f76734b = z10;
        return abstractRunnableC13791h;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m73195o0(c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f76696i;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iM73188f0 = (int) (2097151 & j10);
            long j11 = (PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE + j10) & (-2097152);
            if (iM73188f0 == i10) {
                iM73188f0 = i11 == 0 ? m73188f0(cVar) : i11;
            }
            if (iM73188f0 >= 0) {
                if (f76696i.compareAndSet(this, j10, j11 | ((long) iM73188f0))) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m73196p0(AbstractRunnableC13791h abstractRunnableC13791h) {
        try {
            abstractRunnableC13791h.run();
            C20822c.m97783a();
        } catch (Throwable th2) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            } finally {
                C20822c.m97783a();
            }
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM70977a = this.f76706g.m70977a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iM70977a; i15++) {
            c cVarM70978b = this.f76706g.m70978b(i15);
            if (cVarM70978b != null) {
                int iM73234i = cVarM70978b.f76709a.m73234i();
                int i16 = b.f76707a[cVarM70978b.f76711c.ordinal()];
                if (i16 == 1) {
                    i12++;
                } else if (i16 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM73234i);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i16 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(iM73234i);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i16 == 4) {
                    i13++;
                    if (iM73234i > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(iM73234i);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i16 != 5) {
                        C16666h.m83504a();
                        return null;
                    }
                    i14++;
                }
            }
        }
        long j10 = f76697j.get(this);
        return this.f76703d + '@' + C20893r0.m98039b(this) + "[Pool Size {core = " + this.f76700a + ", max = " + this.f76701b + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f76704e.m70940c() + ", global blocking queue size = " + this.f76705f.m70940c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f76700a - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX INFO: renamed from: x0 */
    public final void m73197x0(long j10) throws InterruptedException {
        int i10;
        AbstractRunnableC13791h abstractRunnableC13791hM70941e;
        if (f76698k.compareAndSet(this, 0, 1)) {
            c cVarM73183D = m73183D();
            synchronized (this.f76706g) {
                i10 = (int) (m73178W().get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    c cVarM70978b = this.f76706g.m70978b(i11);
                    cVarM70978b.getClass();
                    c cVar = cVarM70978b;
                    if (cVar != cVarM73183D) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(j10);
                        }
                        cVar.f76709a.m73235j(this.f76705f);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f76705f.m70939b();
            this.f76704e.m70939b();
            while (true) {
                if (cVarM73183D == null) {
                    abstractRunnableC13791hM70941e = this.f76704e.m70941e();
                    if (abstractRunnableC13791hM70941e == null && (abstractRunnableC13791hM70941e = this.f76705f.m70941e()) == null) {
                        break;
                    }
                } else {
                    abstractRunnableC13791hM70941e = cVarM73183D.m73203e(true);
                    if (abstractRunnableC13791hM70941e == null) {
                        abstractRunnableC13791hM70941e = this.f76704e.m70941e();
                        if (abstractRunnableC13791hM70941e == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                m73196p0(abstractRunnableC13791hM70941e);
            }
            if (cVarM73183D != null) {
                cVarM73183D.m73215r(d.TERMINATED);
            }
            f76696i.set(this, 0L);
            f76697j.set(this, 0L);
        }
    }

    /* JADX INFO: renamed from: fp.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: fp.a$c */
    public final class c extends Thread {

        /* JADX INFO: renamed from: i */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f76708i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a */
        public final C13795l f76709a;

        /* JADX INFO: renamed from: b */
        public final C15510j0<AbstractRunnableC13791h> f76710b;

        /* JADX INFO: renamed from: c */
        public d f76711c;

        /* JADX INFO: renamed from: d */
        public long f76712d;

        /* JADX INFO: renamed from: e */
        public long f76713e;

        /* JADX INFO: renamed from: f */
        public int f76714f;

        /* JADX INFO: renamed from: g */
        public boolean f76715g;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        public c() {
            setDaemon(true);
            setContextClassLoader(ExecutorC13784a.this.getClass().getClassLoader());
            this.f76709a = new C13795l();
            this.f76710b = new C15510j0<>();
            this.f76711c = d.DORMANT;
            this.nextParkedWorker = ExecutorC13784a.f76699l;
            int iNanoTime = (int) System.nanoTime();
            this.f76714f = iNanoTime == 0 ? 42 : iNanoTime;
        }

        /* JADX INFO: renamed from: b */
        public final void m73200b(AbstractRunnableC13791h abstractRunnableC13791h) {
            this.f76712d = 0L;
            if (this.f76711c == d.PARKING) {
                this.f76711c = d.BLOCKING;
            }
            if (!abstractRunnableC13791h.f76734b) {
                ExecutorC13784a.this.m73196p0(abstractRunnableC13791h);
                return;
            }
            if (m73215r(d.BLOCKING)) {
                ExecutorC13784a.this.m73184E0();
            }
            ExecutorC13784a.this.m73196p0(abstractRunnableC13791h);
            ExecutorC13784a.m73178W().addAndGet(ExecutorC13784a.this, -2097152L);
            if (this.f76711c != d.TERMINATED) {
                this.f76711c = d.DORMANT;
            }
        }

        /* JADX INFO: renamed from: c */
        public final AbstractRunnableC13791h m73201c(boolean z10) {
            AbstractRunnableC13791h abstractRunnableC13791hM73209l;
            AbstractRunnableC13791h abstractRunnableC13791hM73209l2;
            if (z10) {
                boolean z11 = m73207j(ExecutorC13784a.this.f76700a * 2) == 0;
                if (z11 && (abstractRunnableC13791hM73209l2 = m73209l()) != null) {
                    return abstractRunnableC13791hM73209l2;
                }
                AbstractRunnableC13791h abstractRunnableC13791hM73236k = this.f76709a.m73236k();
                if (abstractRunnableC13791hM73236k != null) {
                    return abstractRunnableC13791hM73236k;
                }
                if (!z11 && (abstractRunnableC13791hM73209l = m73209l()) != null) {
                    return abstractRunnableC13791hM73209l;
                }
            } else {
                AbstractRunnableC13791h abstractRunnableC13791hM73209l3 = m73209l();
                if (abstractRunnableC13791hM73209l3 != null) {
                    return abstractRunnableC13791hM73209l3;
                }
            }
            return m73216s(3);
        }

        /* JADX INFO: renamed from: d */
        public final AbstractRunnableC13791h m73202d() {
            AbstractRunnableC13791h abstractRunnableC13791hM73237l = this.f76709a.m73237l();
            if (abstractRunnableC13791hM73237l != null) {
                return abstractRunnableC13791hM73237l;
            }
            AbstractRunnableC13791h abstractRunnableC13791hM70941e = ExecutorC13784a.this.f76705f.m70941e();
            return abstractRunnableC13791hM70941e == null ? m73216s(1) : abstractRunnableC13791hM70941e;
        }

        /* JADX INFO: renamed from: e */
        public final AbstractRunnableC13791h m73203e(boolean z10) {
            return m73213p() ? m73201c(z10) : m73202d();
        }

        /* JADX INFO: renamed from: f */
        public final int m73204f() {
            return this.indexInArray;
        }

        /* JADX INFO: renamed from: g */
        public final Object m73205g() {
            return this.nextParkedWorker;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m73206i() {
            return this.nextParkedWorker != ExecutorC13784a.f76699l;
        }

        /* JADX INFO: renamed from: j */
        public final int m73207j(int i10) {
            int i11 = this.f76714f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f76714f = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & Integer.MAX_VALUE) % i10;
        }

        /* JADX INFO: renamed from: k */
        public final void m73208k() {
            if (this.f76712d == 0) {
                this.f76712d = System.nanoTime() + ExecutorC13784a.this.f76702c;
            }
            LockSupport.parkNanos(ExecutorC13784a.this.f76702c);
            if (System.nanoTime() - this.f76712d >= 0) {
                this.f76712d = 0L;
                m73217t();
            }
        }

        /* JADX INFO: renamed from: l */
        public final AbstractRunnableC13791h m73209l() {
            int iM73207j = m73207j(2);
            ExecutorC13784a executorC13784a = ExecutorC13784a.this;
            if (iM73207j == 0) {
                AbstractRunnableC13791h abstractRunnableC13791hM70941e = executorC13784a.f76704e.m70941e();
                return abstractRunnableC13791hM70941e != null ? abstractRunnableC13791hM70941e : ExecutorC13784a.this.f76705f.m70941e();
            }
            AbstractRunnableC13791h abstractRunnableC13791hM70941e2 = executorC13784a.f76705f.m70941e();
            return abstractRunnableC13791hM70941e2 != null ? abstractRunnableC13791hM70941e2 : ExecutorC13784a.this.f76704e.m70941e();
        }

        /* JADX INFO: renamed from: m */
        public final void m73210m() {
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    if (ExecutorC13784a.this.isTerminated() || this.f76711c == d.TERMINATED) {
                        break loop0;
                    }
                    AbstractRunnableC13791h abstractRunnableC13791hM73203e = m73203e(this.f76715g);
                    if (abstractRunnableC13791hM73203e != null) {
                        this.f76713e = 0L;
                        m73200b(abstractRunnableC13791hM73203e);
                        break;
                    }
                    this.f76715g = false;
                    if (this.f76713e == 0) {
                        m73214q();
                    } else {
                        if (z10) {
                            m73215r(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f76713e);
                            this.f76713e = 0L;
                            break;
                        }
                        z10 = true;
                    }
                }
            }
            m73215r(d.TERMINATED);
        }

        /* JADX INFO: renamed from: n */
        public final void m73211n(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ExecutorC13784a.this.f76703d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        /* JADX INFO: renamed from: o */
        public final void m73212o(Object obj) {
            this.nextParkedWorker = obj;
        }

        /* JADX INFO: renamed from: p */
        public final boolean m73213p() {
            long j10;
            if (this.f76711c == d.CPU_ACQUIRED) {
                return true;
            }
            ExecutorC13784a executorC13784a = ExecutorC13784a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterM73178W = ExecutorC13784a.m73178W();
            do {
                j10 = atomicLongFieldUpdaterM73178W.get(executorC13784a);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!ExecutorC13784a.m73178W().compareAndSet(executorC13784a, j10, j10 - 4398046511104L));
            this.f76711c = d.CPU_ACQUIRED;
            return true;
        }

        /* JADX INFO: renamed from: q */
        public final void m73214q() {
            if (!m73206i()) {
                ExecutorC13784a.this.m73191i0(this);
                return;
            }
            f76708i.set(this, -1);
            while (m73206i() && f76708i.get(this) == -1 && !ExecutorC13784a.this.isTerminated() && this.f76711c != d.TERMINATED) {
                m73215r(d.PARKING);
                Thread.interrupted();
                m73208k();
            }
        }

        /* JADX INFO: renamed from: r */
        public final boolean m73215r(d dVar) {
            d dVar2 = this.f76711c;
            boolean z10 = dVar2 == d.CPU_ACQUIRED;
            if (z10) {
                ExecutorC13784a.m73178W().addAndGet(ExecutorC13784a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f76711c = dVar;
            }
            return z10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m73210m();
        }

        /* JADX INFO: renamed from: s */
        public final AbstractRunnableC13791h m73216s(int i10) {
            int i11 = (int) (ExecutorC13784a.m73178W().get(ExecutorC13784a.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iM73207j = m73207j(i11);
            ExecutorC13784a executorC13784a = ExecutorC13784a.this;
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iM73207j++;
                if (iM73207j > i11) {
                    iM73207j = 1;
                }
                c cVarM70978b = executorC13784a.f76706g.m70978b(iM73207j);
                if (cVarM70978b != null && cVarM70978b != this) {
                    long jM73243r = cVarM70978b.f76709a.m73243r(i10, this.f76710b);
                    if (jM73243r == -1) {
                        C15510j0<AbstractRunnableC13791h> c15510j0 = this.f76710b;
                        AbstractRunnableC13791h abstractRunnableC13791h = c15510j0.f83335a;
                        c15510j0.f83335a = null;
                        return abstractRunnableC13791h;
                    }
                    if (jM73243r > 0) {
                        jMin = Math.min(jMin, jM73243r);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f76713e = jMin;
            return null;
        }

        /* JADX INFO: renamed from: t */
        public final void m73217t() {
            ExecutorC13784a executorC13784a = ExecutorC13784a.this;
            synchronized (executorC13784a.f76706g) {
                try {
                    if (executorC13784a.isTerminated()) {
                        return;
                    }
                    if (((int) (ExecutorC13784a.m73178W().get(executorC13784a) & 2097151)) <= executorC13784a.f76700a) {
                        return;
                    }
                    if (f76708i.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        m73211n(0);
                        executorC13784a.m73195o0(this, i10, 0);
                        int andDecrement = (int) (ExecutorC13784a.m73178W().getAndDecrement(executorC13784a) & 2097151);
                        if (andDecrement != i10) {
                            c cVarM70978b = executorC13784a.f76706g.m70978b(andDecrement);
                            cVarM70978b.getClass();
                            c cVar = cVarM70978b;
                            executorC13784a.f76706g.m70979c(i10, cVar);
                            cVar.m73211n(i10);
                            executorC13784a.m73195o0(cVar, andDecrement, i10);
                        }
                        executorC13784a.f76706g.m70979c(andDecrement, null);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        this.f76711c = d.TERMINATED;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public c(ExecutorC13784a executorC13784a, int i10) {
            this();
            m73211n(i10);
        }
    }
}
