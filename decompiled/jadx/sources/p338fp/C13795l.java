package p338fp;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15510j0;
import p002a1.C0063b;
import p020ap.C1316l;

/* JADX INFO: renamed from: fp.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C13795l {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f76743b = AtomicReferenceFieldUpdater.newUpdater(C13795l.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f76744c = AtomicIntegerFieldUpdater.newUpdater(C13795l.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f76745d = AtomicIntegerFieldUpdater.newUpdater(C13795l.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f76746e = AtomicIntegerFieldUpdater.newUpdater(C13795l.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a */
    public final AtomicReferenceArray<AbstractRunnableC13791h> f76747a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: a */
    public final AbstractRunnableC13791h m73230a(AbstractRunnableC13791h abstractRunnableC13791h, boolean z10) {
        if (z10) {
            return m73231b(abstractRunnableC13791h);
        }
        AbstractRunnableC13791h abstractRunnableC13791h2 = (AbstractRunnableC13791h) f76743b.getAndSet(this, abstractRunnableC13791h);
        if (abstractRunnableC13791h2 == null) {
            return null;
        }
        return m73231b(abstractRunnableC13791h2);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractRunnableC13791h m73231b(AbstractRunnableC13791h abstractRunnableC13791h) {
        if (m73233e() == 127) {
            return abstractRunnableC13791h;
        }
        if (abstractRunnableC13791h.f76734b) {
            f76746e.incrementAndGet(this);
        }
        int i10 = f76744c.get(this) & 127;
        while (this.f76747a.get(i10) != null) {
            Thread.yield();
        }
        this.f76747a.lazySet(i10, abstractRunnableC13791h);
        f76744c.incrementAndGet(this);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m73232c(AbstractRunnableC13791h abstractRunnableC13791h) {
        if (abstractRunnableC13791h == null || !abstractRunnableC13791h.f76734b) {
            return;
        }
        f76746e.decrementAndGet(this);
    }

    /* JADX INFO: renamed from: e */
    public final int m73233e() {
        return f76744c.get(this) - f76745d.get(this);
    }

    /* JADX INFO: renamed from: i */
    public final int m73234i() {
        return f76743b.get(this) != null ? m73233e() + 1 : m73233e();
    }

    /* JADX INFO: renamed from: j */
    public final void m73235j(C13787d c13787d) {
        AbstractRunnableC13791h abstractRunnableC13791h = (AbstractRunnableC13791h) f76743b.getAndSet(this, null);
        if (abstractRunnableC13791h != null) {
            c13787d.m70938a(abstractRunnableC13791h);
        }
        while (m73239n(c13787d)) {
        }
    }

    /* JADX INFO: renamed from: k */
    public final AbstractRunnableC13791h m73236k() {
        AbstractRunnableC13791h abstractRunnableC13791h = (AbstractRunnableC13791h) f76743b.getAndSet(this, null);
        return abstractRunnableC13791h == null ? m73238m() : abstractRunnableC13791h;
    }

    /* JADX INFO: renamed from: l */
    public final AbstractRunnableC13791h m73237l() {
        return m73240o(true);
    }

    /* JADX INFO: renamed from: m */
    public final AbstractRunnableC13791h m73238m() {
        AbstractRunnableC13791h andSet;
        while (true) {
            int i10 = f76745d.get(this);
            if (i10 - f76744c.get(this) == 0) {
                return null;
            }
            int i11 = i10 & 127;
            if (f76745d.compareAndSet(this, i10, i10 + 1) && (andSet = this.f76747a.getAndSet(i11, null)) != null) {
                m73232c(andSet);
                return andSet;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m73239n(C13787d c13787d) {
        AbstractRunnableC13791h abstractRunnableC13791hM73238m = m73238m();
        if (abstractRunnableC13791hM73238m == null) {
            return false;
        }
        c13787d.m70938a(abstractRunnableC13791hM73238m);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final AbstractRunnableC13791h m73240o(boolean z10) {
        AbstractRunnableC13791h abstractRunnableC13791h;
        do {
            abstractRunnableC13791h = (AbstractRunnableC13791h) f76743b.get(this);
            if (abstractRunnableC13791h == null || abstractRunnableC13791h.f76734b != z10) {
                int i10 = f76745d.get(this);
                int i11 = f76744c.get(this);
                while (i10 != i11) {
                    if (z10 && f76746e.get(this) == 0) {
                        return null;
                    }
                    i11--;
                    AbstractRunnableC13791h abstractRunnableC13791hM73242q = m73242q(i11, z10);
                    if (abstractRunnableC13791hM73242q != null) {
                        return abstractRunnableC13791hM73242q;
                    }
                }
                return null;
            }
        } while (!C0063b.m260a(f76743b, this, abstractRunnableC13791h, null));
        return abstractRunnableC13791h;
    }

    /* JADX INFO: renamed from: p */
    public final AbstractRunnableC13791h m73241p(int i10) {
        int i11 = f76745d.get(this);
        int i12 = f76744c.get(this);
        boolean z10 = i10 == 1;
        while (i11 != i12) {
            if (z10 && f76746e.get(this) == 0) {
                return null;
            }
            int i13 = i11 + 1;
            AbstractRunnableC13791h abstractRunnableC13791hM73242q = m73242q(i11, z10);
            if (abstractRunnableC13791hM73242q != null) {
                return abstractRunnableC13791hM73242q;
            }
            i11 = i13;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractRunnableC13791h m73242q(int i10, boolean z10) {
        int i11 = i10 & 127;
        AbstractRunnableC13791h abstractRunnableC13791h = this.f76747a.get(i11);
        if (abstractRunnableC13791h == null || abstractRunnableC13791h.f76734b != z10 || !C1316l.m7120a(this.f76747a, i11, abstractRunnableC13791h, null)) {
            return null;
        }
        if (z10) {
            f76746e.decrementAndGet(this);
        }
        return abstractRunnableC13791h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    public final long m73243r(int i10, C15510j0<AbstractRunnableC13791h> c15510j0) {
        T tM73238m = i10 == 3 ? m73238m() : m73241p(i10);
        if (tM73238m == 0) {
            return m73244s(i10, c15510j0);
        }
        c15510j0.f83335a = tM73238m;
        return -1L;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, fp.h, java.lang.Object] */
    /* JADX INFO: renamed from: s */
    public final long m73244s(int i10, C15510j0<AbstractRunnableC13791h> c15510j0) {
        ?? r10;
        do {
            r10 = (AbstractRunnableC13791h) f76743b.get(this);
            if (r10 == 0) {
                return -2L;
            }
            if (((r10.f76734b ? 1 : 2) & i10) == 0) {
                return -2L;
            }
            long jMo73220a = C13793j.f76741f.mo73220a() - r10.f76733a;
            long j10 = C13793j.f76737b;
            if (jMo73220a < j10) {
                return j10 - jMo73220a;
            }
        } while (!C0063b.m260a(f76743b, this, r10, null));
        c15510j0.f83335a = r10;
        return -1L;
    }
}
