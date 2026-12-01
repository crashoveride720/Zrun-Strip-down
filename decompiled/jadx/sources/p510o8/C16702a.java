package p510o8;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p365h9.C14196k;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: o8.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C16702a {

    /* JADX INFO: renamed from: a */
    public final boolean f86680a;

    /* JADX INFO: renamed from: b */
    public final Executor f86681b;

    /* JADX INFO: renamed from: c */
    public final Map<InterfaceC15924f, c> f86682c;

    /* JADX INFO: renamed from: d */
    public final ReferenceQueue<C16717p<?>> f86683d;

    /* JADX INFO: renamed from: e */
    public C16717p.a f86684e;

    /* JADX INFO: renamed from: f */
    public volatile boolean f86685f;

    /* JADX INFO: renamed from: o8.a$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: o8.a$a$a, reason: collision with other inner class name */
        public class RunnableC21750a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Runnable f86686a;

            public RunnableC21750a(Runnable runnable) {
                this.f86686a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f86686a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC21750a(runnable), "glide-active-resources");
        }
    }

    /* JADX INFO: renamed from: o8.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C16702a.this.m83577b();
        }
    }

    /* JADX INFO: renamed from: o8.a$c */
    public static final class c extends WeakReference<C16717p<?>> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15924f f86689a;

        /* JADX INFO: renamed from: b */
        public final boolean f86690b;

        /* JADX INFO: renamed from: c */
        public InterfaceC16723v<?> f86691c;

        public c(InterfaceC15924f interfaceC15924f, C16717p<?> c16717p, ReferenceQueue<? super C16717p<?>> referenceQueue, boolean z10) {
            super(c16717p, referenceQueue);
            this.f86689a = (InterfaceC15924f) C14196k.m74656d(interfaceC15924f);
            this.f86691c = (c16717p.m83706e() && z10) ? (InterfaceC16723v) C14196k.m74656d(c16717p.m83705d()) : null;
            this.f86690b = c16717p.m83706e();
        }

        /* JADX INFO: renamed from: a */
        public void m83582a() {
            this.f86691c = null;
            clear();
        }
    }

    public C16702a(boolean z10, Executor executor) {
        this.f86682c = new HashMap();
        this.f86683d = new ReferenceQueue<>();
        this.f86680a = z10;
        this.f86681b = executor;
        executor.execute(new b());
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m83576a(InterfaceC15924f interfaceC15924f, C16717p<?> c16717p) {
        c cVarPut = this.f86682c.put(interfaceC15924f, new c(interfaceC15924f, c16717p, this.f86683d, this.f86680a));
        if (cVarPut != null) {
            cVarPut.m83582a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m83577b() {
        while (!this.f86685f) {
            try {
                m83578c((c) this.f86683d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m83578c(c cVar) {
        InterfaceC16723v<?> interfaceC16723v;
        synchronized (this) {
            this.f86682c.remove(cVar.f86689a);
            if (cVar.f86690b && (interfaceC16723v = cVar.f86691c) != null) {
                this.f86684e.mo83665c(cVar.f86689a, new C16717p<>(interfaceC16723v, true, false, cVar.f86689a, this.f86684e));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m83579d(InterfaceC15924f interfaceC15924f) {
        c cVarRemove = this.f86682c.remove(interfaceC15924f);
        if (cVarRemove != null) {
            cVarRemove.m83582a();
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized C16717p<?> m83580e(InterfaceC15924f interfaceC15924f) {
        c cVar = this.f86682c.get(interfaceC15924f);
        if (cVar == null) {
            return null;
        }
        C16717p<?> c16717p = cVar.get();
        if (c16717p == null) {
            m83578c(cVar);
        }
        return c16717p;
    }

    /* JADX INFO: renamed from: f */
    public void m83581f(C16717p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f86684e = aVar;
            }
        }
    }

    public C16702a(boolean z10) {
        this(z10, Executors.newSingleThreadExecutor(new a()));
    }
}
