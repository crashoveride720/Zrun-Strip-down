package p384i3;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import p404j3.InterfaceExecutorC14734a;
import p631t2.C18598a;
import p631t2.C18633r0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: i3.l */
/* JADX INFO: loaded from: classes.dex */
public final class C14474l {

    /* JADX INFO: renamed from: d */
    public static final c f79554d = m75740g(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e */
    public static final c f79555e = m75740g(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f */
    public static final c f79556f;

    /* JADX INFO: renamed from: g */
    public static final c f79557g;

    /* JADX INFO: renamed from: a */
    public final InterfaceExecutorC14734a f79558a;

    /* JADX INFO: renamed from: b */
    public d<? extends e> f79559b;

    /* JADX INFO: renamed from: c */
    public IOException f79560c;

    /* JADX INFO: renamed from: i3.l$b */
    public interface b<T extends e> {
        /* JADX INFO: renamed from: q */
        c mo72319q(T t10, long j10, long j11, IOException iOException, int i10);

        /* JADX INFO: renamed from: r */
        void mo72320r(T t10, long j10, long j11);

        /* JADX INFO: renamed from: s */
        void mo72321s(T t10, long j10, long j11, boolean z10);

        /* JADX INFO: renamed from: t */
        default void mo72322t(T t10, long j10, long j11, int i10) {
        }
    }

    /* JADX INFO: renamed from: i3.l$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f79561a;

        /* JADX INFO: renamed from: b */
        public final long f79562b;

        public c(int i10, long j10) {
            this.f79561a = i10;
            this.f79562b = j10;
        }

        /* JADX INFO: renamed from: c */
        public boolean m75752c() {
            int i10 = this.f79561a;
            return i10 == 0 || i10 == 1;
        }
    }

    /* JADX INFO: renamed from: i3.l$d */
    @SuppressLint({"HandlerLeak"})
    public final class d<T extends e> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f79563a;

        /* JADX INFO: renamed from: b */
        public final T f79564b;

        /* JADX INFO: renamed from: c */
        public final long f79565c;

        /* JADX INFO: renamed from: d */
        public b<T> f79566d;

        /* JADX INFO: renamed from: e */
        public IOException f79567e;

        /* JADX INFO: renamed from: f */
        public int f79568f;

        /* JADX INFO: renamed from: g */
        public Thread f79569g;

        /* JADX INFO: renamed from: h */
        public boolean f79570h;

        /* JADX INFO: renamed from: i */
        public volatile boolean f79571i;

        public d(Looper looper, T t10, b<T> bVar, int i10, long j10) {
            super(looper);
            this.f79564b = t10;
            this.f79566d = bVar;
            this.f79563a = i10;
            this.f79565c = j10;
        }

        /* JADX INFO: renamed from: a */
        public void m75753a(boolean z10) {
            this.f79571i = z10;
            this.f79567e = null;
            if (hasMessages(1)) {
                this.f79570h = true;
                removeMessages(1);
                if (!z10) {
                    sendEmptyMessage(2);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f79570h = true;
                        this.f79564b.mo72330b();
                        Thread thread = this.f79569g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z10) {
                m75755c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) C18598a.m90016e(this.f79566d)).mo72321s(this.f79564b, jElapsedRealtime, jElapsedRealtime - this.f79565c, true);
                this.f79566d = null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m75754b() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            ((b) C18598a.m90016e(this.f79566d)).mo72322t(this.f79564b, jElapsedRealtime, jElapsedRealtime - this.f79565c, this.f79568f);
            this.f79567e = null;
            C14474l.this.f79558a.execute((Runnable) C18598a.m90016e(C14474l.this.f79559b));
        }

        /* JADX INFO: renamed from: c */
        public final void m75755c() {
            C14474l.this.f79559b = null;
        }

        /* JADX INFO: renamed from: d */
        public final long m75756d() {
            return Math.min((this.f79568f - 1) * 1000, 5000);
        }

        /* JADX INFO: renamed from: e */
        public void m75757e(int i10) throws IOException {
            IOException iOException = this.f79567e;
            if (iOException != null && this.f79568f > i10) {
                throw iOException;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m75758f(long j10) {
            C18598a.m90018g(C14474l.this.f79559b == null);
            C14474l.this.f79559b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(1, j10);
            } else {
                m75754b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f79571i) {
                return;
            }
            int i10 = message.what;
            if (i10 == 1) {
                m75754b();
                return;
            }
            if (i10 == 4) {
                throw ((Error) message.obj);
            }
            m75755c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f79565c;
            b bVar = (b) C18598a.m90016e(this.f79566d);
            if (this.f79570h) {
                bVar.mo72321s(this.f79564b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 2) {
                try {
                    bVar.mo72320r(this.f79564b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    C18642w.m90340e("LoadTask", "Unexpected exception handling load completed", e10);
                    C14474l.this.f79560c = new h(e10);
                    return;
                }
            }
            if (i11 != 3) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f79567e = iOException;
            int i12 = this.f79568f + 1;
            this.f79568f = i12;
            c cVarMo72319q = bVar.mo72319q(this.f79564b, jElapsedRealtime, j10, iOException, i12);
            if (cVarMo72319q.f79561a == 3) {
                C14474l.this.f79560c = this.f79567e;
            } else if (cVarMo72319q.f79561a != 2) {
                if (cVarMo72319q.f79561a == 1) {
                    this.f79568f = 1;
                }
                m75758f(cVarMo72319q.f79562b != -9223372036854775807L ? cVarMo72319q.f79562b : m75756d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f79570h;
                    this.f79569g = Thread.currentThread();
                }
                if (!z10) {
                    C18633r0.m90317a("load:".concat(this.f79564b.getClass().getSimpleName()));
                    try {
                        this.f79564b.mo72329a();
                        C18633r0.m90318b();
                    } catch (Throwable th2) {
                        C18633r0.m90318b();
                        throw th2;
                    }
                }
                synchronized (this) {
                    this.f79569g = null;
                    Thread.interrupted();
                }
                if (this.f79571i) {
                    return;
                }
                sendEmptyMessage(2);
            } catch (IOException e10) {
                if (this.f79571i) {
                    return;
                }
                obtainMessage(3, e10).sendToTarget();
            } catch (Exception e11) {
                if (this.f79571i) {
                    return;
                }
                C18642w.m90340e("LoadTask", "Unexpected exception loading stream", e11);
                obtainMessage(3, new h(e11)).sendToTarget();
            } catch (OutOfMemoryError e12) {
                if (this.f79571i) {
                    return;
                }
                C18642w.m90340e("LoadTask", "OutOfMemory error loading stream", e12);
                obtainMessage(3, new h(e12)).sendToTarget();
            } catch (Error e13) {
                if (!this.f79571i) {
                    C18642w.m90340e("LoadTask", "Unexpected error loading stream", e13);
                    obtainMessage(4, e13).sendToTarget();
                }
                throw e13;
            }
        }
    }

    /* JADX INFO: renamed from: i3.l$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo72329a() throws IOException;

        /* JADX INFO: renamed from: b */
        void mo72330b();
    }

    /* JADX INFO: renamed from: i3.l$f */
    public interface f {
        /* JADX INFO: renamed from: h */
        void mo72497h();
    }

    /* JADX INFO: renamed from: i3.l$g */
    public static final class g implements Runnable {

        /* JADX INFO: renamed from: a */
        public final f f79573a;

        public g(f fVar) {
            this.f79573a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f79573a.mo72497h();
        }
    }

    /* JADX INFO: renamed from: i3.l$h */
    public static final class h extends IOException {
        public h(Throwable th2) {
            String str;
            StringBuilder sb2 = new StringBuilder("Unexpected ");
            sb2.append(th2.getClass().getSimpleName());
            if (th2.getMessage() != null) {
                str = ": " + th2.getMessage();
            } else {
                str = "";
            }
            sb2.append(str);
            super(sb2.toString(), th2);
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f79556f = new c(2, j10);
        f79557g = new c(3, j10);
    }

    public C14474l(String str) {
        this(InterfaceExecutorC14734a.m76459q0(C18643w0.m90373L0("ExoPlayer:Loader:" + str), new InterfaceC18624n() { // from class: i3.k
            @Override // p631t2.InterfaceC18624n
            public final void accept(Object obj) {
                ((ExecutorService) obj).shutdown();
            }
        }));
    }

    /* JADX INFO: renamed from: g */
    public static c m75740g(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    /* JADX INFO: renamed from: e */
    public void m75741e() {
        ((d) C18598a.m90020i(this.f79559b)).m75753a(false);
    }

    /* JADX INFO: renamed from: f */
    public void m75742f() {
        this.f79560c = null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m75743h() {
        return this.f79560c != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m75744i() {
        return this.f79559b != null;
    }

    /* JADX INFO: renamed from: j */
    public void m75745j() throws IOException {
        m75746k(Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: k */
    public void m75746k(int i10) throws IOException {
        IOException iOException = this.f79560c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f79559b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f79563a;
            }
            dVar.m75757e(i10);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m75747l() {
        m75748m(null);
    }

    /* JADX INFO: renamed from: m */
    public void m75748m(f fVar) {
        d<? extends e> dVar = this.f79559b;
        if (dVar != null) {
            dVar.m75753a(true);
        }
        if (fVar != null) {
            this.f79558a.execute(new g(fVar));
        }
        this.f79558a.release();
    }

    /* JADX INFO: renamed from: n */
    public <T extends e> long m75749n(T t10, b<T> bVar, int i10) {
        Looper looper = (Looper) C18598a.m90020i(Looper.myLooper());
        this.f79560c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t10, bVar, i10, jElapsedRealtime).m75758f(0L);
        return jElapsedRealtime;
    }

    public C14474l(InterfaceExecutorC14734a interfaceExecutorC14734a) {
        this.f79558a = interfaceExecutorC14734a;
    }
}
