package p022b0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;

/* JADX INFO: renamed from: b0.r2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1414r2<T> implements InterfaceC1437x1<T> {

    /* JADX INFO: renamed from: b */
    public final AtomicReference<Object> f6514b;

    /* JADX INFO: renamed from: a */
    public final Object f6513a = new Object();

    /* JADX INFO: renamed from: c */
    public int f6515c = 0;

    /* JADX INFO: renamed from: d */
    public boolean f6516d = false;

    /* JADX INFO: renamed from: e */
    public final Map<InterfaceC1437x1.a<? super T>, b<T>> f6517e = new HashMap();

    /* JADX INFO: renamed from: f */
    public final CopyOnWriteArraySet<b<T>> f6518f = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: b0.r2$a */
    public static abstract class a {
        /* JADX INFO: renamed from: b */
        public static a m7568b(Throwable th2) {
            return new C1375i(th2);
        }

        /* JADX INFO: renamed from: a */
        public abstract Throwable mo7336a();
    }

    /* JADX INFO: renamed from: b0.r2$b */
    public static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: h */
        public static final Object f6519h = new Object();

        /* JADX INFO: renamed from: a */
        public final Executor f6520a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC1437x1.a<? super T> f6521b;

        /* JADX INFO: renamed from: d */
        public final AtomicReference<Object> f6523d;

        /* JADX INFO: renamed from: c */
        public final AtomicBoolean f6522c = new AtomicBoolean(true);

        /* JADX INFO: renamed from: e */
        public Object f6524e = f6519h;

        /* JADX INFO: renamed from: f */
        public int f6525f = -1;

        /* JADX INFO: renamed from: g */
        public boolean f6526g = false;

        public b(AtomicReference<Object> atomicReference, Executor executor, InterfaceC1437x1.a<? super T> aVar) {
            this.f6523d = atomicReference;
            this.f6520a = executor;
            this.f6521b = aVar;
        }

        /* JADX INFO: renamed from: a */
        public void m7569a() {
            this.f6522c.set(false);
        }

        /* JADX INFO: renamed from: b */
        public void m7570b(int i10) {
            synchronized (this) {
                try {
                    if (this.f6522c.get()) {
                        if (i10 <= this.f6525f) {
                            return;
                        }
                        this.f6525f = i10;
                        if (this.f6526g) {
                            return;
                        }
                        this.f6526g = true;
                        try {
                            this.f6520a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f6526g = false;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.f6522c.get()) {
                        this.f6526g = false;
                        return;
                    }
                    Object obj = this.f6523d.get();
                    int i10 = this.f6525f;
                    while (true) {
                        if (!Objects.equals(this.f6524e, obj)) {
                            this.f6524e = obj;
                            boolean z10 = obj instanceof a;
                            InterfaceC1437x1.a<? super T> aVar = this.f6521b;
                            if (z10) {
                                aVar.onError(((a) obj).mo7336a());
                            } else {
                                aVar.mo3197a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i10 == this.f6525f || !this.f6522c.get()) {
                                    break;
                                    break;
                                } else {
                                    obj = this.f6523d.get();
                                    i10 = this.f6525f;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    this.f6526g = false;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public AbstractC1414r2(Object obj, boolean z10) {
        if (!z10) {
            this.f6514b = new AtomicReference<>(obj);
        } else {
            C18595i.m90002b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f6514b = new AtomicReference<>(a.m7568b((Throwable) obj));
        }
    }

    @Override // p022b0.InterfaceC1437x1
    /* JADX INFO: renamed from: a */
    public void mo7554a(Executor executor, InterfaceC1437x1.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f6513a) {
            m7565d(aVar);
            bVar = new b<>(this.f6514b, executor, aVar);
            this.f6517e.put(aVar, bVar);
            this.f6518f.add(bVar);
        }
        bVar.m7570b(0);
    }

    @Override // p022b0.InterfaceC1437x1
    /* JADX INFO: renamed from: b */
    public void mo7555b(InterfaceC1437x1.a<? super T> aVar) {
        synchronized (this.f6513a) {
            m7565d(aVar);
        }
    }

    /* JADX INFO: renamed from: c */
    public InterfaceFutureC16850n<T> m7564c() {
        Object obj = this.f6514b.get();
        return obj instanceof a ? C13238n.m71007n(((a) obj).mo7336a()) : C13238n.m71009p(obj);
    }

    /* JADX INFO: renamed from: d */
    public final void m7565d(InterfaceC1437x1.a<? super T> aVar) {
        b<T> bVarRemove = this.f6517e.remove(aVar);
        if (bVarRemove != null) {
            bVarRemove.m7569a();
            this.f6518f.remove(bVarRemove);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m7566e(T t10) {
        m7567f(t10);
    }

    /* JADX INFO: renamed from: f */
    public final void m7567f(Object obj) {
        Iterator<b<T>> it;
        int i10;
        synchronized (this.f6513a) {
            try {
                if (Objects.equals(this.f6514b.getAndSet(obj), obj)) {
                    return;
                }
                int i11 = this.f6515c + 1;
                this.f6515c = i11;
                if (this.f6516d) {
                    return;
                }
                this.f6516d = true;
                Iterator<b<T>> it2 = this.f6518f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        it2.next().m7570b(i11);
                    } else {
                        synchronized (this.f6513a) {
                            try {
                                if (this.f6515c == i11) {
                                    this.f6516d = false;
                                    return;
                                } else {
                                    it = this.f6518f.iterator();
                                    i10 = this.f6515c;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        it2 = it;
                        i11 = i10;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
