package p290dp;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15509j;
import p002a1.C0063b;
import p614rp.C18248r0;

/* JADX INFO: renamed from: dp.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C13210r<E> {

    /* JADX INFO: renamed from: e */
    public static final a f74321e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f74322f = AtomicReferenceFieldUpdater.newUpdater(C13210r.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicLongFieldUpdater f74323g = AtomicLongFieldUpdater.newUpdater(C13210r.class, "_state$volatile");

    /* JADX INFO: renamed from: h */
    public static final C13185e0 f74324h = new C13185e0("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a */
    public final int f74325a;

    /* JADX INFO: renamed from: b */
    public final boolean f74326b;

    /* JADX INFO: renamed from: c */
    public final int f74327c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f74328d;

    /* JADX INFO: renamed from: dp.r$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f74329a;

        public b(int i10) {
            this.f74329a = i10;
        }
    }

    public C13210r(int i10, boolean z10) {
        this.f74325a = i10;
        this.f74326b = z10;
        int i11 = i10 - 1;
        this.f74327c = i11;
        this.f74328d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            C18248r0.m88772a("Check failed.");
            throw null;
        }
        if ((i10 & i11) == 0) {
            return;
        }
        C18248r0.m88772a("Check failed.");
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m70946a(E e10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f74323g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return f74321e.m70958a(j10);
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f74327c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.f74326b && m70951f().get(i11 & i12) != null) {
                int i13 = this.f74325a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
            } else if (f74323g.compareAndSet(this, j10, f74321e.m70960c(j10, (i11 + 1) & 1073741823))) {
                m70951f().set(i11 & i12, e10);
                C13210r<E> c13210rM70950e = this;
                while ((f74323g.get(c13210rM70950e) & 1152921504606846976L) != 0 && (c13210rM70950e = c13210rM70950e.m70955l().m70950e(i11, e10)) != null) {
                }
                return 0;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final C13210r<E> m70947b(long j10) {
        C13210r<E> c13210r = new C13210r<>(this.f74325a * 2, this.f74326b);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f74327c;
            if ((i10 & i12) == (i12 & i11)) {
                f74323g.set(c13210r, f74321e.m70961d(j10, 1152921504606846976L));
                return c13210r;
            }
            Object bVar = m70951f().get(this.f74327c & i10);
            if (bVar == null) {
                bVar = new b(i10);
            }
            c13210r.m70951f().set(c13210r.f74327c & i10, bVar);
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C13210r<E> m70948c(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f74322f;
        while (true) {
            C13210r<E> c13210r = (C13210r) atomicReferenceFieldUpdater.get(this);
            if (c13210r != null) {
                return c13210r;
            }
            C0063b.m260a(f74322f, this, null, m70947b(j10));
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m70949d() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f74323g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, 2305843009213693952L | j10));
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final C13210r<E> m70950e(int i10, E e10) {
        Object obj = m70951f().get(this.f74327c & i10);
        if (!(obj instanceof b) || ((b) obj).f74329a != i10) {
            return null;
        }
        m70951f().set(i10 & this.f74327c, e10);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AtomicReferenceArray m70951f() {
        return this.f74328d;
    }

    /* JADX INFO: renamed from: g */
    public final int m70952g() {
        long j10 = f74323g.get(this);
        return (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10))) & 1073741823;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m70953j() {
        long j10 = f74323g.get(this);
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    /* JADX INFO: renamed from: k */
    public final long m70954k() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f74323g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = 1152921504606846976L | j10;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    /* JADX INFO: renamed from: l */
    public final C13210r<E> m70955l() {
        return m70948c(m70954k());
    }

    /* JADX INFO: renamed from: m */
    public final Object m70956m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f74323g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f74324h;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = this.f74327c;
            if ((((int) ((1152921503533105152L & j10) >> 30)) & i11) == (i11 & i10)) {
                return null;
            }
            Object obj = m70951f().get(this.f74327c & i10);
            if (obj == null) {
                if (this.f74326b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i12 = (i10 + 1) & 1073741823;
                if (f74323g.compareAndSet(this, j10, f74321e.m70959b(j10, i12))) {
                    m70951f().set(this.f74327c & i10, null);
                    return obj;
                }
                if (this.f74326b) {
                    C13210r<E> c13210rM70957n = this;
                    do {
                        c13210rM70957n = c13210rM70957n.m70957n(i10, i12);
                    } while (c13210rM70957n != null);
                    return obj;
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final C13210r<E> m70957n(int i10, int i11) {
        long j10;
        int i12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f74323g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i12 = (int) (1073741823 & j10);
            if ((1152921504606846976L & j10) != 0) {
                return m70955l();
            }
        } while (!f74323g.compareAndSet(this, j10, f74321e.m70959b(j10, i11)));
        m70951f().set(this.f74327c & i12, null);
        return null;
    }

    /* JADX INFO: renamed from: dp.r$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m70958a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        /* JADX INFO: renamed from: b */
        public final long m70959b(long j10, int i10) {
            return m70961d(j10, 1073741823L) | ((long) i10);
        }

        /* JADX INFO: renamed from: c */
        public final long m70960c(long j10, int i10) {
            return m70961d(j10, 1152921503533105152L) | (((long) i10) << 30);
        }

        /* JADX INFO: renamed from: d */
        public final long m70961d(long j10, long j11) {
            return j10 & (~j11);
        }

        public a() {
        }
    }
}
