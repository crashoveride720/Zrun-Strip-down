package p456ld;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: ld.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C15709r<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15684d f83858a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15706o f83859b;

    /* JADX INFO: renamed from: c */
    public final b<T> f83860c;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArraySet<c<T>> f83861d;

    /* JADX INFO: renamed from: e */
    public final ArrayDeque<Runnable> f83862e;

    /* JADX INFO: renamed from: f */
    public final ArrayDeque<Runnable> f83863f;

    /* JADX INFO: renamed from: g */
    public boolean f83864g;

    /* JADX INFO: renamed from: ld.r$a */
    public interface a<T> {
        void invoke(T t10);
    }

    /* JADX INFO: renamed from: ld.r$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo80705a(T t10, C15702m c15702m);
    }

    /* JADX INFO: renamed from: ld.r$c */
    public static final class c<T> {

        /* JADX INFO: renamed from: a */
        public final T f83865a;

        /* JADX INFO: renamed from: b */
        public C15702m.b f83866b = new C15702m.b();

        /* JADX INFO: renamed from: c */
        public boolean f83867c;

        /* JADX INFO: renamed from: d */
        public boolean f83868d;

        public c(T t10) {
            this.f83865a = t10;
        }

        /* JADX INFO: renamed from: a */
        public void m80706a(int i10, a<T> aVar) {
            if (this.f83868d) {
                return;
            }
            if (i10 != -1) {
                this.f83866b.m80570a(i10);
            }
            this.f83867c = true;
            aVar.invoke(this.f83865a);
        }

        /* JADX INFO: renamed from: b */
        public void m80707b(b<T> bVar) {
            if (this.f83868d || !this.f83867c) {
                return;
            }
            C15702m c15702mM80574e = this.f83866b.m80574e();
            this.f83866b = new C15702m.b();
            this.f83867c = false;
            bVar.mo80705a(this.f83865a, c15702mM80574e);
        }

        /* JADX INFO: renamed from: c */
        public void m80708c(b<T> bVar) {
            this.f83868d = true;
            if (this.f83867c) {
                bVar.mo80705a(this.f83865a, this.f83866b.m80574e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f83865a.equals(((c) obj).f83865a);
        }

        public int hashCode() {
            return this.f83865a.hashCode();
        }
    }

    public C15709r(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, InterfaceC15684d interfaceC15684d, b<T> bVar) {
        this.f83858a = interfaceC15684d;
        this.f83861d = copyOnWriteArraySet;
        this.f83860c = bVar;
        this.f83862e = new ArrayDeque<>();
        this.f83863f = new ArrayDeque<>();
        this.f83859b = interfaceC15684d.mo80482d(looper, new Handler.Callback() { // from class: ld.q
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f83857a.m80700g(message);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m80694a(CopyOnWriteArraySet copyOnWriteArraySet, int i10, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).m80706a(i10, aVar);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m80696c(T t10) {
        if (this.f83864g) {
            return;
        }
        C15678a.m80393e(t10);
        this.f83861d.add(new c<>(t10));
    }

    /* JADX INFO: renamed from: d */
    public C15709r<T> m80697d(Looper looper, InterfaceC15684d interfaceC15684d, b<T> bVar) {
        return new C15709r<>(this.f83861d, looper, interfaceC15684d, bVar);
    }

    /* JADX INFO: renamed from: e */
    public C15709r<T> m80698e(Looper looper, b<T> bVar) {
        return m80697d(looper, this.f83858a, bVar);
    }

    /* JADX INFO: renamed from: f */
    public void m80699f() {
        if (this.f83863f.isEmpty()) {
            return;
        }
        if (!this.f83859b.mo80512b(0)) {
            InterfaceC15706o interfaceC15706o = this.f83859b;
            interfaceC15706o.mo80521k(interfaceC15706o.mo80511a(0));
        }
        boolean zIsEmpty = this.f83862e.isEmpty();
        this.f83862e.addAll(this.f83863f);
        this.f83863f.clear();
        if (zIsEmpty) {
            while (!this.f83862e.isEmpty()) {
                this.f83862e.peekFirst().run();
                this.f83862e.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m80700g(Message message) {
        Iterator<c<T>> it = this.f83861d.iterator();
        while (it.hasNext()) {
            it.next().m80707b(this.f83860c);
            if (this.f83859b.mo80512b(0)) {
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public void m80701h(final int i10, final a<T> aVar) {
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f83861d);
        this.f83863f.add(new Runnable() { // from class: ld.p
            @Override // java.lang.Runnable
            public final void run() {
                C15709r.m80694a(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public void m80702i() {
        Iterator<c<T>> it = this.f83861d.iterator();
        while (it.hasNext()) {
            it.next().m80708c(this.f83860c);
        }
        this.f83861d.clear();
        this.f83864g = true;
    }

    /* JADX INFO: renamed from: j */
    public void m80703j(T t10) {
        for (c<T> cVar : this.f83861d) {
            if (cVar.f83865a.equals(t10)) {
                cVar.m80708c(this.f83860c);
                this.f83861d.remove(cVar);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m80704k(int i10, a<T> aVar) {
        m80701h(i10, aVar);
        m80699f();
    }

    public C15709r(Looper looper, InterfaceC15684d interfaceC15684d, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC15684d, bVar);
    }
}
