package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.n1 */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"HandlerLeak"})
public final class HandlerC9249n1 extends Handler implements Runnable {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9287o1 f53063a;

    /* JADX INFO: renamed from: b */
    public final long f53064b;

    /* JADX INFO: renamed from: c */
    public InterfaceC9137k1 f53065c;

    /* JADX INFO: renamed from: d */
    public IOException f53066d;

    /* JADX INFO: renamed from: e */
    public int f53067e;

    /* JADX INFO: renamed from: f */
    public Thread f53068f;

    /* JADX INFO: renamed from: g */
    public boolean f53069g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f53070h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C9436s1 f53071i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC9249n1(C9436s1 c9436s1, Looper looper, InterfaceC9287o1 interfaceC9287o1, InterfaceC9137k1 interfaceC9137k1, int i10, long j10) {
        super(looper);
        Objects.requireNonNull(c9436s1);
        this.f53071i = c9436s1;
        this.f53063a = interfaceC9287o1;
        this.f53065c = interfaceC9137k1;
        this.f53064b = j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m53228a(int i10) throws IOException {
        IOException iOException = this.f53066d;
        if (iOException != null && this.f53067e > i10) {
            throw iOException;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m53229b(long j10) {
        C9436s1 c9436s1 = this.f53071i;
        g64.m49637h(c9436s1.m55395i() == null);
        c9436s1.m55396j(this);
        if (j10 > 0) {
            sendEmptyMessageDelayed(1, j10);
        } else {
            m53231d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m53230c(boolean z10) {
        this.f53070h = z10;
        this.f53066d = null;
        if (hasMessages(1)) {
            this.f53069g = true;
            removeMessages(1);
            if (!z10) {
                sendEmptyMessage(2);
            }
        } else {
            synchronized (this) {
                try {
                    this.f53069g = true;
                    this.f53063a.mo50128p();
                    Thread thread = this.f53068f;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (z10) {
            this.f53071i.m55396j(null);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            InterfaceC9137k1 interfaceC9137k1 = this.f53065c;
            interfaceC9137k1.getClass();
            interfaceC9137k1.mo51581o(this.f53063a, jElapsedRealtime, jElapsedRealtime - this.f53064b, true);
            this.f53065c = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m53231d() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j10 = jElapsedRealtime - this.f53064b;
        InterfaceC9137k1 interfaceC9137k1 = this.f53065c;
        interfaceC9137k1.getClass();
        interfaceC9137k1.mo51580n(this.f53063a, jElapsedRealtime, j10, this.f53067e);
        this.f53066d = null;
        C9436s1 c9436s1 = this.f53071i;
        HandlerC9249n1 handlerC9249n1M55395i = c9436s1.m55395i();
        handlerC9249n1M55395i.getClass();
        c9436s1.m55394h().execute(handlerC9249n1M55395i);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f53070h) {
            return;
        }
        int i10 = message.what;
        if (i10 == 1) {
            m53231d();
            return;
        }
        if (i10 == 4) {
            throw ((Error) message.obj);
        }
        C9436s1 c9436s1 = this.f53071i;
        c9436s1.m55396j(null);
        long j10 = this.f53064b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = jElapsedRealtime - j10;
        InterfaceC9137k1 interfaceC9137k1 = this.f53065c;
        interfaceC9137k1.getClass();
        if (this.f53069g) {
            interfaceC9137k1.mo51581o(this.f53063a, jElapsedRealtime, j11, false);
            return;
        }
        int i11 = message.what;
        if (i11 == 2) {
            try {
                interfaceC9137k1.mo51578g(this.f53063a, jElapsedRealtime, j11);
                return;
            } catch (RuntimeException e10) {
                t82.m56038f("LoadTask", "Unexpected exception handling load completed", e10);
                this.f53071i.m55397k(new C9399r1(e10));
                return;
            }
        }
        if (i11 != 3) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f53066d = iOException;
        int i12 = this.f53067e + 1;
        this.f53067e = i12;
        C9212m1 c9212m1Mo51579k = interfaceC9137k1.mo51579k(this.f53063a, jElapsedRealtime, j11, iOException, i12);
        if (c9212m1Mo51579k.m52565b() == 3) {
            c9436s1.m55397k(this.f53066d);
        } else if (c9212m1Mo51579k.m52565b() != 2) {
            if (c9212m1Mo51579k.m52565b() == 1) {
                this.f53067e = 1;
            }
            m53229b(c9212m1Mo51579k.m52566c() != -9223372036854775807L ? c9212m1Mo51579k.m52566c() : Math.min((this.f53067e - 1) * 1000, 5000));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        try {
            synchronized (this) {
                z10 = this.f53069g;
                this.f53068f = Thread.currentThread();
            }
            if (!z10) {
                InterfaceC9287o1 interfaceC9287o1 = this.f53063a;
                String simpleName = interfaceC9287o1.getClass().getSimpleName();
                StringBuilder sb2 = new StringBuilder(simpleName.length() + 5);
                sb2.append("load:");
                sb2.append(simpleName);
                Trace.beginSection(sb2.toString());
                try {
                    interfaceC9287o1.zzc();
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
            synchronized (this) {
                this.f53068f = null;
                Thread.interrupted();
            }
            if (this.f53070h) {
                return;
            }
            sendEmptyMessage(2);
        } catch (IOException e10) {
            if (this.f53070h) {
                return;
            }
            obtainMessage(3, e10).sendToTarget();
        } catch (Exception e11) {
            if (this.f53070h) {
                return;
            }
            t82.m56038f("LoadTask", "Unexpected exception loading stream", e11);
            obtainMessage(3, new C9399r1(e11)).sendToTarget();
        } catch (OutOfMemoryError e12) {
            if (this.f53070h) {
                return;
            }
            t82.m56038f("LoadTask", "OutOfMemory error loading stream", e12);
            obtainMessage(3, new C9399r1(e12)).sendToTarget();
        } catch (Error e13) {
            if (!this.f53070h) {
                t82.m56038f("LoadTask", "Unexpected error loading stream", e13);
                obtainMessage(4, e13).sendToTarget();
            }
            throw e13;
        }
    }
}
