package p614rp;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15523q;
import no.InterfaceC16556a;

/* JADX INFO: renamed from: rp.z0 */
/* JADX INFO: loaded from: classes5.dex */
public class C18264z0 {
    public static final b Companion = new b(null);
    public static final C18264z0 NONE = new a();
    private volatile Object cancelMark;
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    /* JADX INFO: renamed from: rp.z0$a */
    public static final class a extends C18264z0 {
        @Override // p614rp.C18264z0
        public C18264z0 deadlineNanoTime(long j10) {
            return this;
        }

        @Override // p614rp.C18264z0
        public void throwIfReached() {
        }

        @Override // p614rp.C18264z0
        public C18264z0 timeout(long j10, TimeUnit timeUnit) {
            timeUnit.getClass();
            return this;
        }
    }

    public void awaitSignal(Condition condition) throws InterruptedIOException {
        condition.getClass();
        try {
            boolean zHasDeadline = hasDeadline();
            long jTimeoutNanos = timeoutNanos();
            if (!zHasDeadline && jTimeoutNanos == 0) {
                condition.await();
                return;
            }
            if (zHasDeadline && jTimeoutNanos != 0) {
                jTimeoutNanos = Math.min(jTimeoutNanos, deadlineNanoTime() - System.nanoTime());
            } else if (zHasDeadline) {
                jTimeoutNanos = deadlineNanoTime() - System.nanoTime();
            }
            if (jTimeoutNanos <= 0) {
                throw new InterruptedIOException("timeout");
            }
            Object obj = this.cancelMark;
            if (condition.awaitNanos(jTimeoutNanos) <= 0 && this.cancelMark == obj) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public void cancel() {
        this.cancelMark = new Object();
    }

    public C18264z0 clearDeadline() {
        this.hasDeadline = false;
        return this;
    }

    public C18264z0 clearTimeout() {
        this.timeoutNanos = 0L;
        return this;
    }

    public final C18264z0 deadline(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (j10 > 0) {
            return deadlineNanoTime(System.nanoTime() + timeUnit.toNanos(j10));
        }
        C18224g.m88587a("duration <= 0: ", j10);
        return null;
    }

    public long deadlineNanoTime() {
        if (this.hasDeadline) {
            return this.deadlineNanoTime;
        }
        C18248r0.m88772a("No deadline");
        return 0L;
    }

    public boolean hasDeadline() {
        return this.hasDeadline;
    }

    public final <T> T intersectWith(C18264z0 c18264z0, InterfaceC16556a<? extends T> interfaceC16556a) {
        c18264z0.getClass();
        interfaceC16556a.getClass();
        long jTimeoutNanos = timeoutNanos();
        long jM88806a = Companion.m88806a(c18264z0.timeoutNanos(), timeoutNanos());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout(jM88806a, timeUnit);
        if (!hasDeadline()) {
            if (c18264z0.hasDeadline()) {
                deadlineNanoTime(c18264z0.deadlineNanoTime());
            }
            try {
                return interfaceC16556a.invoke();
            } finally {
                C15523q.m79929b(1);
                timeout(jTimeoutNanos, timeUnit);
                if (c18264z0.hasDeadline()) {
                    clearDeadline();
                }
                C15523q.m79928a(1);
            }
        }
        long jDeadlineNanoTime = deadlineNanoTime();
        if (c18264z0.hasDeadline()) {
            deadlineNanoTime(Math.min(deadlineNanoTime(), c18264z0.deadlineNanoTime()));
        }
        try {
            return interfaceC16556a.invoke();
        } finally {
            C15523q.m79929b(1);
            timeout(jTimeoutNanos, timeUnit);
            if (c18264z0.hasDeadline()) {
                deadlineNanoTime(jDeadlineNanoTime);
            }
            C15523q.m79928a(1);
        }
    }

    public void throwIfReached() throws IOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public C18264z0 timeout(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (j10 >= 0) {
            this.timeoutNanos = timeUnit.toNanos(j10);
            return this;
        }
        C18224g.m88587a("timeout < 0: ", j10);
        return null;
    }

    public long timeoutNanos() {
        return this.timeoutNanos;
    }

    public void waitUntilNotified(Object obj) throws InterruptedIOException {
        obj.getClass();
        try {
            boolean zHasDeadline = hasDeadline();
            long jTimeoutNanos = timeoutNanos();
            if (!zHasDeadline && jTimeoutNanos == 0) {
                obj.wait();
                return;
            }
            long jNanoTime = System.nanoTime();
            if (zHasDeadline && jTimeoutNanos != 0) {
                jTimeoutNanos = Math.min(jTimeoutNanos, deadlineNanoTime() - jNanoTime);
            } else if (zHasDeadline) {
                jTimeoutNanos = deadlineNanoTime() - jNanoTime;
            }
            if (jTimeoutNanos <= 0) {
                throw new InterruptedIOException("timeout");
            }
            Object obj2 = this.cancelMark;
            long j10 = jTimeoutNanos / 1000000;
            obj.wait(j10, (int) (jTimeoutNanos - (1000000 * j10)));
            if (System.nanoTime() - jNanoTime >= jTimeoutNanos && this.cancelMark == obj2) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    /* JADX INFO: renamed from: rp.z0$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m88806a(long j10, long j11) {
            return (j10 != 0 && (j11 == 0 || j10 < j11)) ? j10 : j11;
        }

        public b() {
        }
    }

    public C18264z0 deadlineNanoTime(long j10) {
        this.hasDeadline = true;
        this.deadlineNanoTime = j10;
        return this;
    }
}
