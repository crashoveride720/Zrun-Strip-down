package p631t2;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p567q2.C17578p;

/* JADX INFO: renamed from: t2.v */
/* JADX INFO: loaded from: classes.dex */
public final class C18640v<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18614i f94528a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18634s f94529b;

    /* JADX INFO: renamed from: c */
    public final b<T> f94530c;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArraySet<c<T>> f94531d;

    /* JADX INFO: renamed from: e */
    public final ArrayDeque<Runnable> f94532e;

    /* JADX INFO: renamed from: f */
    public final ArrayDeque<Runnable> f94533f;

    /* JADX INFO: renamed from: g */
    public final Object f94534g;

    /* JADX INFO: renamed from: h */
    public boolean f94535h;

    /* JADX INFO: renamed from: i */
    public boolean f94536i;

    /* JADX INFO: renamed from: t2.v$a */
    public interface a<T> {
        void invoke(T t10);
    }

    /* JADX INFO: renamed from: t2.v$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo90332a(T t10, C17578p c17578p);
    }

    /* JADX INFO: renamed from: t2.v$c */
    public static final class c<T> {

        /* JADX INFO: renamed from: a */
        public final T f94537a;

        /* JADX INFO: renamed from: b */
        public C17578p.b f94538b = new C17578p.b();

        /* JADX INFO: renamed from: c */
        public boolean f94539c;

        /* JADX INFO: renamed from: d */
        public boolean f94540d;

        public c(T t10) {
            this.f94537a = t10;
        }

        /* JADX INFO: renamed from: a */
        public void m90333a(int i10, a<T> aVar) {
            if (this.f94540d) {
                return;
            }
            if (i10 != -1) {
                this.f94538b.m85831a(i10);
            }
            this.f94539c = true;
            aVar.invoke(this.f94537a);
        }

        /* JADX INFO: renamed from: b */
        public void m90334b(b<T> bVar) {
            if (this.f94540d || !this.f94539c) {
                return;
            }
            C17578p c17578pM85835e = this.f94538b.m85835e();
            this.f94538b = new C17578p.b();
            this.f94539c = false;
            bVar.mo90332a(this.f94537a, c17578pM85835e);
        }

        /* JADX INFO: renamed from: c */
        public void m90335c(b<T> bVar) {
            this.f94540d = true;
            if (this.f94539c) {
                this.f94539c = false;
                bVar.mo90332a(this.f94537a, this.f94538b.m85835e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f94537a.equals(((c) obj).f94537a);
        }

        public int hashCode() {
            return this.f94537a.hashCode();
        }
    }

    public C18640v(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, InterfaceC18614i interfaceC18614i, b<T> bVar, boolean z10) {
        this.f94528a = interfaceC18614i;
        this.f94531d = copyOnWriteArraySet;
        this.f94530c = bVar;
        this.f94534g = new Object();
        this.f94532e = new ArrayDeque<>();
        this.f94533f = new ArrayDeque<>();
        this.f94529b = interfaceC18614i.mo90080d(looper, new Handler.Callback() { // from class: t2.t
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f94523a.m90327g(message);
            }
        });
        this.f94536i = z10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m90321a(CopyOnWriteArraySet copyOnWriteArraySet, int i10, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m90333a(i10, aVar);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m90323c(T t10) {
        C18598a.m90016e(t10);
        synchronized (this.f94534g) {
            try {
                if (this.f94535h) {
                    return;
                }
                this.f94531d.add(new c<>(t10));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public C18640v<T> m90324d(Looper looper, InterfaceC18614i interfaceC18614i, b<T> bVar) {
        return new C18640v<>(this.f94531d, looper, interfaceC18614i, bVar, this.f94536i);
    }

    /* JADX INFO: renamed from: e */
    public C18640v<T> m90325e(Looper looper, b<T> bVar) {
        return m90324d(looper, this.f94528a, bVar);
    }

    /* JADX INFO: renamed from: f */
    public void m90326f() {
        m90331k();
        if (this.f94533f.isEmpty()) {
            return;
        }
        if (!this.f94529b.mo90192b(1)) {
            InterfaceC18634s interfaceC18634s = this.f94529b;
            interfaceC18634s.mo90201k(interfaceC18634s.mo90191a(1));
        }
        boolean zIsEmpty = this.f94532e.isEmpty();
        this.f94532e.addAll(this.f94533f);
        this.f94533f.clear();
        if (zIsEmpty) {
            while (!this.f94532e.isEmpty()) {
                this.f94532e.peekFirst().run();
                this.f94532e.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m90327g(Message message) {
        Iterator<c<T>> it = this.f94531d.iterator();
        while (it.hasNext()) {
            it.next().m90334b(this.f94530c);
            if (this.f94529b.mo90192b(1)) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public void m90328h(final int i10, final a<T> aVar) {
        m90331k();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f94531d);
        this.f94533f.add(new Runnable() { // from class: t2.u
            @Override // java.lang.Runnable
            public final void run() {
                C18640v.m90321a(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public void m90329i() {
        m90331k();
        synchronized (this.f94534g) {
            this.f94535h = true;
        }
        Iterator<c<T>> it = this.f94531d.iterator();
        while (it.hasNext()) {
            it.next().m90335c(this.f94530c);
        }
        this.f94531d.clear();
    }

    /* JADX INFO: renamed from: j */
    public void m90330j(int i10, a<T> aVar) {
        m90328h(i10, aVar);
        m90326f();
    }

    /* JADX INFO: renamed from: k */
    public final void m90331k() {
        if (this.f94536i) {
            C18598a.m90018g(Thread.currentThread() == this.f94529b.mo90203m().getThread());
        }
    }

    public C18640v(Looper looper, InterfaceC18614i interfaceC18614i, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC18614i, bVar, true);
    }
}
