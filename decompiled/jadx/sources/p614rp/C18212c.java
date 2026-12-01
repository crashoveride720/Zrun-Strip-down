package p614rp;

import android.support.v4.media.session.PlaybackStateCompat;
import com.baidu.p057b.p058a.C3531m;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15523q;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: rp.c */
/* JADX INFO: loaded from: classes5.dex */
public class C18212c extends C18264z0 {
    private static final a Companion = new a(null);
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int STATE_CANCELED = 3;
    private static final int STATE_IDLE = 0;
    private static final int STATE_IN_QUEUE = 1;
    private static final int STATE_TIMED_OUT = 2;
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    private static final Condition condition;
    private static C18212c head;
    private static final ReentrantLock lock;
    private C18212c next;
    private int state;
    private long timeoutAt;

    /* JADX INFO: renamed from: rp.c$b */
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockM88536e = C18212c.Companion.m88536e();
                    reentrantLockM88536e.lock();
                    try {
                        C18212c c18212cM88534c = C18212c.Companion.m88534c();
                        if (c18212cM88534c == C18212c.head) {
                            a unused = C18212c.Companion;
                            C18212c.head = null;
                            reentrantLockM88536e.unlock();
                            return;
                        } else {
                            C20221e0 c20221e0 = C20221e0.f100007a;
                            reentrantLockM88536e.unlock();
                            if (c18212cM88534c != null) {
                                c18212cM88534c.timedOut();
                            }
                        }
                    } catch (Throwable th2) {
                        reentrantLockM88536e.unlock();
                        throw th2;
                    }
                } catch (InterruptedException unused2) {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: rp.c$c */
    public static final class c implements InterfaceC18258w0 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC18258w0 f93323b;

        public c(InterfaceC18258w0 interfaceC18258w0) {
            this.f93323b = interfaceC18258w0;
        }

        @Override // p614rp.InterfaceC18258w0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C18212c c18212c = C18212c.this;
            InterfaceC18258w0 interfaceC18258w0 = this.f93323b;
            c18212c.enter();
            try {
                try {
                    interfaceC18258w0.close();
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    if (c18212c.exit()) {
                        throw c18212c.access$newTimeoutException(null);
                    }
                } catch (IOException e10) {
                    if (!c18212c.exit()) {
                        throw e10;
                    }
                    throw c18212c.access$newTimeoutException(e10);
                }
            } catch (Throwable th2) {
                c18212c.exit();
                throw th2;
            }
        }

        @Override // p614rp.InterfaceC18258w0, java.io.Flushable
        public void flush() throws IOException {
            C18212c c18212c = C18212c.this;
            InterfaceC18258w0 interfaceC18258w0 = this.f93323b;
            c18212c.enter();
            try {
                try {
                    interfaceC18258w0.flush();
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    if (c18212c.exit()) {
                        throw c18212c.access$newTimeoutException(null);
                    }
                } catch (IOException e10) {
                    if (!c18212c.exit()) {
                        throw e10;
                    }
                    throw c18212c.access$newTimeoutException(e10);
                }
            } catch (Throwable th2) {
                c18212c.exit();
                throw th2;
            }
        }

        @Override // p614rp.InterfaceC18258w0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C18212c timeout() {
            return C18212c.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f93323b + ')';
        }

        @Override // p614rp.InterfaceC18258w0
        public void write(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            C18209b.m88519b(c18231j.size(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                C18250s0 c18250s0 = c18231j.f93333a;
                c18250s0.getClass();
                while (j11 < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    j11 += (long) (c18250s0.f93395c - c18250s0.f93394b);
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        c18250s0 = c18250s0.f93398f;
                        c18250s0.getClass();
                    }
                }
                C18212c c18212c = C18212c.this;
                InterfaceC18258w0 interfaceC18258w0 = this.f93323b;
                c18212c.enter();
                try {
                    try {
                        interfaceC18258w0.write(c18231j, j11);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                        if (c18212c.exit()) {
                            throw c18212c.access$newTimeoutException(null);
                        }
                        j10 -= j11;
                    } catch (IOException e10) {
                        if (!c18212c.exit()) {
                            throw e10;
                        }
                        throw c18212c.access$newTimeoutException(e10);
                    }
                } catch (Throwable th2) {
                    c18212c.exit();
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: rp.c$d */
    public static final class d implements InterfaceC18262y0 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC18262y0 f93325b;

        public d(InterfaceC18262y0 interfaceC18262y0) {
            this.f93325b = interfaceC18262y0;
        }

        @Override // p614rp.InterfaceC18262y0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C18212c c18212c = C18212c.this;
            InterfaceC18262y0 interfaceC18262y0 = this.f93325b;
            c18212c.enter();
            try {
                try {
                    interfaceC18262y0.close();
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    if (c18212c.exit()) {
                        throw c18212c.access$newTimeoutException(null);
                    }
                } catch (IOException e10) {
                    if (!c18212c.exit()) {
                        throw e10;
                    }
                    throw c18212c.access$newTimeoutException(e10);
                }
            } catch (Throwable th2) {
                c18212c.exit();
                throw th2;
            }
        }

        @Override // p614rp.InterfaceC18262y0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C18212c timeout() {
            return C18212c.this;
        }

        @Override // p614rp.InterfaceC18262y0
        public long read(C18231j c18231j, long j10) throws IOException {
            c18231j.getClass();
            C18212c c18212c = C18212c.this;
            InterfaceC18262y0 interfaceC18262y0 = this.f93325b;
            c18212c.enter();
            try {
                try {
                    long j11 = interfaceC18262y0.read(c18231j, j10);
                    if (c18212c.exit()) {
                        throw c18212c.access$newTimeoutException(null);
                    }
                    return j11;
                } catch (IOException e10) {
                    if (c18212c.exit()) {
                        throw c18212c.access$newTimeoutException(e10);
                    }
                    throw e10;
                }
            } catch (Throwable th2) {
                c18212c.exit();
                throw th2;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f93325b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        lock = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        conditionNewCondition.getClass();
        condition = conditionNewCondition;
        IDLE_TIMEOUT_MILLIS = 60000L;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(60000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long remainingNanos(long j10) {
        return this.timeoutAt - j10;
    }

    public final IOException access$newTimeoutException(IOException iOException) {
        return newTimeoutException(iOException);
    }

    @Override // p614rp.C18264z0
    public void cancel() {
        super.cancel();
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            if (this.state == 1) {
                Companion.m88538g(this);
                this.state = 3;
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void enter() {
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            ReentrantLock reentrantLock = lock;
            reentrantLock.lock();
            try {
                if (this.state != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.state = 1;
                Companion.m88537f(this, jTimeoutNanos, zHasDeadline);
                C20221e0 c20221e0 = C20221e0.f100007a;
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
    }

    public final boolean exit() {
        ReentrantLock reentrantLock = lock;
        reentrantLock.lock();
        try {
            int i10 = this.state;
            this.state = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            Companion.m88538g(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    public IOException newTimeoutException(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final InterfaceC18258w0 sink(InterfaceC18258w0 interfaceC18258w0) {
        interfaceC18258w0.getClass();
        return new c(interfaceC18258w0);
    }

    public final InterfaceC18262y0 source(InterfaceC18262y0 interfaceC18262y0) {
        interfaceC18262y0.getClass();
        return new d(interfaceC18262y0);
    }

    public void timedOut() {
    }

    public final <T> T withTimeout(InterfaceC16556a<? extends T> interfaceC16556a) throws IOException {
        interfaceC16556a.getClass();
        enter();
        try {
            try {
                T tInvoke = interfaceC16556a.invoke();
                C15523q.m79929b(1);
                if (exit()) {
                    throw access$newTimeoutException(null);
                }
                C15523q.m79928a(1);
                return tInvoke;
            } catch (IOException e10) {
                if (exit()) {
                    throw access$newTimeoutException(e10);
                }
                throw e10;
            }
        } catch (Throwable th2) {
            C15523q.m79929b(1);
            exit();
            C15523q.m79928a(1);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: rp.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final C18212c m88534c() throws InterruptedException {
            C18212c c18212c = C18212c.head;
            c18212c.getClass();
            C18212c c18212c2 = c18212c.next;
            if (c18212c2 == null) {
                long jNanoTime = System.nanoTime();
                m88535d().await(C18212c.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
                C18212c c18212c3 = C18212c.head;
                c18212c3.getClass();
                if (c18212c3.next != null || System.nanoTime() - jNanoTime < C18212c.IDLE_TIMEOUT_NANOS) {
                    return null;
                }
                return C18212c.head;
            }
            long jRemainingNanos = c18212c2.remainingNanos(System.nanoTime());
            if (jRemainingNanos > 0) {
                m88535d().await(jRemainingNanos, TimeUnit.NANOSECONDS);
                return null;
            }
            C18212c c18212c4 = C18212c.head;
            c18212c4.getClass();
            c18212c4.next = c18212c2.next;
            c18212c2.next = null;
            c18212c2.state = 2;
            return c18212c2;
        }

        /* JADX INFO: renamed from: d */
        public final Condition m88535d() {
            return C18212c.condition;
        }

        /* JADX INFO: renamed from: e */
        public final ReentrantLock m88536e() {
            return C18212c.lock;
        }

        /* JADX INFO: renamed from: f */
        public final void m88537f(C18212c c18212c, long j10, boolean z10) {
            if (C18212c.head == null) {
                C18212c.head = new C18212c();
                new b().start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                c18212c.timeoutAt = Math.min(j10, c18212c.deadlineNanoTime() - jNanoTime) + jNanoTime;
            } else if (j10 != 0) {
                c18212c.timeoutAt = j10 + jNanoTime;
            } else {
                if (!z10) {
                    C3531m.m15300a();
                    return;
                }
                c18212c.timeoutAt = c18212c.deadlineNanoTime();
            }
            long jRemainingNanos = c18212c.remainingNanos(jNanoTime);
            C18212c c18212c2 = C18212c.head;
            c18212c2.getClass();
            while (c18212c2.next != null) {
                C18212c c18212c3 = c18212c2.next;
                c18212c3.getClass();
                if (jRemainingNanos < c18212c3.remainingNanos(jNanoTime)) {
                    break;
                }
                c18212c2 = c18212c2.next;
                c18212c2.getClass();
            }
            c18212c.next = c18212c2.next;
            c18212c2.next = c18212c;
            if (c18212c2 == C18212c.head) {
                m88535d().signal();
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m88538g(C18212c c18212c) {
            for (C18212c c18212c2 = C18212c.head; c18212c2 != null; c18212c2 = c18212c2.next) {
                if (c18212c2.next == c18212c) {
                    c18212c2.next = c18212c.next;
                    c18212c.next = null;
                    return;
                }
            }
            C18248r0.m88772a("node was not found in the queue");
        }

        public a() {
        }
    }
}
