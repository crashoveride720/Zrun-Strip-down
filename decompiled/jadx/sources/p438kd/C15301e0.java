package p438kd;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import p456ld.C15678a;
import p456ld.C15699k0;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: kd.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15301e0 {

    /* JADX INFO: renamed from: d */
    public static final c f82722d = m79173g(false, -9223372036854775807L);

    /* JADX INFO: renamed from: e */
    public static final c f82723e = m79173g(true, -9223372036854775807L);

    /* JADX INFO: renamed from: f */
    public static final c f82724f;

    /* JADX INFO: renamed from: g */
    public static final c f82725g;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f82726a;

    /* JADX INFO: renamed from: b */
    public d<? extends e> f82727b;

    /* JADX INFO: renamed from: c */
    public IOException f82728c;

    /* JADX INFO: renamed from: kd.e0$b */
    public interface b<T extends e> {
        /* JADX INFO: renamed from: f */
        c mo79181f(T t10, long j10, long j11, IOException iOException, int i10);

        /* JADX INFO: renamed from: n */
        void mo79182n(T t10, long j10, long j11, boolean z10);

        /* JADX INFO: renamed from: r */
        void mo79183r(T t10, long j10, long j11);
    }

    /* JADX INFO: renamed from: kd.e0$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final int f82729a;

        /* JADX INFO: renamed from: b */
        public final long f82730b;

        public c(int i10, long j10) {
            this.f82729a = i10;
            this.f82730b = j10;
        }

        /* JADX INFO: renamed from: c */
        public boolean m79186c() {
            int i10 = this.f82729a;
            return i10 == 0 || i10 == 1;
        }
    }

    /* JADX INFO: renamed from: kd.e0$d */
    @SuppressLint({"HandlerLeak"})
    public final class d<T extends e> extends Handler implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f82731a;

        /* JADX INFO: renamed from: b */
        public final T f82732b;

        /* JADX INFO: renamed from: c */
        public final long f82733c;

        /* JADX INFO: renamed from: d */
        public b<T> f82734d;

        /* JADX INFO: renamed from: e */
        public IOException f82735e;

        /* JADX INFO: renamed from: f */
        public int f82736f;

        /* JADX INFO: renamed from: g */
        public Thread f82737g;

        /* JADX INFO: renamed from: h */
        public boolean f82738h;

        /* JADX INFO: renamed from: i */
        public volatile boolean f82739i;

        public d(Looper looper, T t10, b<T> bVar, int i10, long j10) {
            super(looper);
            this.f82732b = t10;
            this.f82734d = bVar;
            this.f82731a = i10;
            this.f82733c = j10;
        }

        /* JADX INFO: renamed from: a */
        public void m79187a(boolean z10) {
            this.f82739i = z10;
            this.f82735e = null;
            if (hasMessages(0)) {
                this.f82738h = true;
                removeMessages(0);
                if (!z10) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.f82738h = true;
                        this.f82732b.mo79194b();
                        Thread thread = this.f82737g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z10) {
                m79189c();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ((b) C15678a.m80393e(this.f82734d)).mo79182n(this.f82732b, jElapsedRealtime, jElapsedRealtime - this.f82733c, true);
                this.f82734d = null;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m79188b() {
            this.f82735e = null;
            C15301e0.this.f82726a.execute((Runnable) C15678a.m80393e(C15301e0.this.f82727b));
        }

        /* JADX INFO: renamed from: c */
        public final void m79189c() {
            C15301e0.this.f82727b = null;
        }

        /* JADX INFO: renamed from: d */
        public final long m79190d() {
            return Math.min((this.f82736f - 1) * 1000, 5000);
        }

        /* JADX INFO: renamed from: e */
        public void m79191e(int i10) throws IOException {
            IOException iOException = this.f82735e;
            if (iOException != null && this.f82736f > i10) {
                throw iOException;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m79192f(long j10) {
            C15678a.m80394f(C15301e0.this.f82727b == null);
            C15301e0.this.f82727b = this;
            if (j10 > 0) {
                sendEmptyMessageDelayed(0, j10);
            } else {
                m79188b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.f82739i) {
                return;
            }
            int i10 = message.what;
            if (i10 == 0) {
                m79188b();
                return;
            }
            if (i10 == 3) {
                throw ((Error) message.obj);
            }
            m79189c();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = jElapsedRealtime - this.f82733c;
            b bVar = (b) C15678a.m80393e(this.f82734d);
            if (this.f82738h) {
                bVar.mo79182n(this.f82732b, jElapsedRealtime, j10, false);
                return;
            }
            int i11 = message.what;
            if (i11 == 1) {
                try {
                    bVar.mo79183r(this.f82732b, jElapsedRealtime, j10);
                    return;
                } catch (RuntimeException e10) {
                    C15710s.m80712d("LoadTask", "Unexpected exception handling load completed", e10);
                    C15301e0.this.f82728c = new h(e10);
                    return;
                }
            }
            if (i11 != 2) {
                return;
            }
            IOException iOException = (IOException) message.obj;
            this.f82735e = iOException;
            int i12 = this.f82736f + 1;
            this.f82736f = i12;
            c cVarMo79181f = bVar.mo79181f(this.f82732b, jElapsedRealtime, j10, iOException, i12);
            if (cVarMo79181f.f82729a == 3) {
                C15301e0.this.f82728c = this.f82735e;
            } else if (cVarMo79181f.f82729a != 2) {
                if (cVarMo79181f.f82729a == 1) {
                    this.f82736f = 1;
                }
                m79192f(cVarMo79181f.f82730b != -9223372036854775807L ? cVarMo79181f.f82730b : m79190d());
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z10;
            try {
                synchronized (this) {
                    z10 = this.f82738h;
                    this.f82737g = Thread.currentThread();
                }
                if (!z10) {
                    String simpleName = this.f82732b.getClass().getSimpleName();
                    C15699k0.m80559a(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                    try {
                        this.f82732b.mo79193a();
                        C15699k0.m80561c();
                    } catch (Throwable th2) {
                        C15699k0.m80561c();
                        throw th2;
                    }
                }
                synchronized (this) {
                    this.f82737g = null;
                    Thread.interrupted();
                }
                if (this.f82739i) {
                    return;
                }
                sendEmptyMessage(1);
            } catch (IOException e10) {
                if (this.f82739i) {
                    return;
                }
                obtainMessage(2, e10).sendToTarget();
            } catch (Error e11) {
                if (!this.f82739i) {
                    C15710s.m80712d("LoadTask", "Unexpected error loading stream", e11);
                    obtainMessage(3, e11).sendToTarget();
                }
                throw e11;
            } catch (Exception e12) {
                if (this.f82739i) {
                    return;
                }
                C15710s.m80712d("LoadTask", "Unexpected exception loading stream", e12);
                obtainMessage(2, new h(e12)).sendToTarget();
            } catch (OutOfMemoryError e13) {
                if (this.f82739i) {
                    return;
                }
                C15710s.m80712d("LoadTask", "OutOfMemory error loading stream", e13);
                obtainMessage(2, new h(e13)).sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: kd.e0$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo79193a() throws IOException;

        /* JADX INFO: renamed from: b */
        void mo79194b();
    }

    /* JADX INFO: renamed from: kd.e0$f */
    public interface f {
        /* JADX INFO: renamed from: h */
        void mo79195h();
    }

    /* JADX INFO: renamed from: kd.e0$g */
    public static final class g implements Runnable {

        /* JADX INFO: renamed from: a */
        public final f f82741a;

        public g(f fVar) {
            this.f82741a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f82741a.mo79195h();
        }
    }

    /* JADX INFO: renamed from: kd.e0$h */
    public static final class h extends IOException {
        public h(Throwable th2) {
            String simpleName = th2.getClass().getSimpleName();
            String message = th2.getMessage();
            StringBuilder sb2 = new StringBuilder(simpleName.length() + 13 + String.valueOf(message).length());
            sb2.append("Unexpected ");
            sb2.append(simpleName);
            sb2.append(": ");
            sb2.append(message);
            super(sb2.toString(), th2);
        }
    }

    static {
        long j10 = -9223372036854775807L;
        f82724f = new c(2, j10);
        f82725g = new c(3, j10);
    }

    public C15301e0(String str) {
        String strValueOf = String.valueOf(str);
        this.f82726a = C15703m0.m80661w0(strValueOf.length() != 0 ? "ExoPlayer:Loader:".concat(strValueOf) : new String("ExoPlayer:Loader:"));
    }

    /* JADX INFO: renamed from: g */
    public static c m79173g(boolean z10, long j10) {
        return new c(z10 ? 1 : 0, j10);
    }

    /* JADX INFO: renamed from: e */
    public void m79174e() {
        ((d) C15678a.m80396h(this.f82727b)).m79187a(false);
    }

    /* JADX INFO: renamed from: f */
    public void m79175f() {
        this.f82728c = null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m79176h() {
        return this.f82728c != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m79177i() {
        return this.f82727b != null;
    }

    /* JADX INFO: renamed from: j */
    public void m79178j(int i10) throws IOException {
        IOException iOException = this.f82728c;
        if (iOException != null) {
            throw iOException;
        }
        d<? extends e> dVar = this.f82727b;
        if (dVar != null) {
            if (i10 == Integer.MIN_VALUE) {
                i10 = dVar.f82731a;
            }
            dVar.m79191e(i10);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m79179k(f fVar) {
        d<? extends e> dVar = this.f82727b;
        if (dVar != null) {
            dVar.m79187a(true);
        }
        if (fVar != null) {
            this.f82726a.execute(new g(fVar));
        }
        this.f82726a.shutdown();
    }

    /* JADX INFO: renamed from: l */
    public <T extends e> long m79180l(T t10, b<T> bVar, int i10) {
        Looper looper = (Looper) C15678a.m80396h(Looper.myLooper());
        this.f82728c = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        new d(looper, t10, bVar, i10, jElapsedRealtime).m79192f(0L);
        return jElapsedRealtime;
    }
}
