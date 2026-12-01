package p022b0;

import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p270d0.C12936a;
import p614rp.C18248r0;
import p630t1.C18595i;

/* JADX INFO: renamed from: b0.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1413r1<T> implements InterfaceC1437x1<T> {

    /* JADX INFO: renamed from: a */
    public final C1014a0<b<T>> f6506a = new C1014a0<>();

    /* JADX INFO: renamed from: b */
    public final Map<InterfaceC1437x1.a<? super T>, a<T>> f6507b = new HashMap();

    /* JADX INFO: renamed from: b0.r1$a */
    public static final class a<T> implements InterfaceC1017b0<b<T>> {

        /* JADX INFO: renamed from: a */
        public final AtomicBoolean f6508a = new AtomicBoolean(true);

        /* JADX INFO: renamed from: b */
        public final InterfaceC1437x1.a<? super T> f6509b;

        /* JADX INFO: renamed from: c */
        public final Executor f6510c;

        public a(Executor executor, InterfaceC1437x1.a<? super T> aVar) {
            this.f6510c = executor;
            this.f6509b = aVar;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m7557a(a aVar, b bVar) {
            if (aVar.f6508a.get()) {
                if (bVar.m7561a()) {
                    aVar.f6509b.mo3197a((Object) bVar.m7563d());
                } else {
                    C18595i.m90007g(bVar.m7562c());
                    aVar.f6509b.onError(bVar.m7562c());
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m7558b() {
            this.f6508a.set(false);
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onChanged(final b<T> bVar) {
            this.f6510c.execute(new Runnable() { // from class: b0.q1
                @Override // java.lang.Runnable
                public final void run() {
                    C1413r1.a.m7557a(this.f6478a, bVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b0.r1$b */
    public static final class b<T> {

        /* JADX INFO: renamed from: a */
        public final T f6511a;

        /* JADX INFO: renamed from: b */
        public final Throwable f6512b;

        public b(T t10, Throwable th2) {
            this.f6511a = t10;
            this.f6512b = th2;
        }

        /* JADX INFO: renamed from: b */
        public static <T> b<T> m7560b(T t10) {
            return new b<>(t10, null);
        }

        /* JADX INFO: renamed from: a */
        public boolean m7561a() {
            return this.f6512b == null;
        }

        /* JADX INFO: renamed from: c */
        public Throwable m7562c() {
            return this.f6512b;
        }

        /* JADX INFO: renamed from: d */
        public T m7563d() {
            if (m7561a()) {
                return this.f6511a;
            }
            C18248r0.m88772a("Result contains an error. Does not contain a value.");
            return null;
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("[Result: <");
            if (m7561a()) {
                str = "Value: " + this.f6511a;
            } else {
                str = "Error: " + this.f6512b;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m7553d(C1413r1 c1413r1, a aVar, a aVar2) {
        if (aVar != null) {
            c1413r1.f6506a.removeObserver(aVar);
        }
        c1413r1.f6506a.observeForever(aVar2);
    }

    @Override // p022b0.InterfaceC1437x1
    /* JADX INFO: renamed from: a */
    public void mo7554a(Executor executor, InterfaceC1437x1.a<? super T> aVar) {
        synchronized (this.f6507b) {
            try {
                final a<T> aVar2 = this.f6507b.get(aVar);
                if (aVar2 != null) {
                    aVar2.m7558b();
                }
                final a<T> aVar3 = new a<>(executor, aVar);
                this.f6507b.put(aVar, aVar3);
                C12936a.m69827d().execute(new Runnable() { // from class: b0.p1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1413r1.m7553d(this.f6468a, aVar2, aVar3);
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p022b0.InterfaceC1437x1
    /* JADX INFO: renamed from: b */
    public void mo7555b(InterfaceC1437x1.a<? super T> aVar) {
        synchronized (this.f6507b) {
            try {
                final a<T> aVarRemove = this.f6507b.remove(aVar);
                if (aVarRemove != null) {
                    aVarRemove.m7558b();
                    C12936a.m69827d().execute(new Runnable() { // from class: b0.o1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6455a.f6506a.removeObserver(aVarRemove);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m7556e(T t10) {
        this.f6506a.postValue(b.m7560b(t10));
    }
}
