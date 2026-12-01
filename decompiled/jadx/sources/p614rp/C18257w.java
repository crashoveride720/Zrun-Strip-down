package p614rp;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;

/* JADX INFO: renamed from: rp.w */
/* JADX INFO: loaded from: classes5.dex */
public class C18257w extends C18264z0 {

    /* JADX INFO: renamed from: a */
    public C18264z0 f93408a;

    public C18257w(C18264z0 c18264z0) {
        c18264z0.getClass();
        this.f93408a = c18264z0;
    }

    /* JADX INFO: renamed from: a */
    public final C18264z0 m88797a() {
        return this.f93408a;
    }

    @Override // p614rp.C18264z0
    public void awaitSignal(Condition condition) throws InterruptedIOException {
        condition.getClass();
        this.f93408a.awaitSignal(condition);
    }

    /* JADX INFO: renamed from: b */
    public final C18257w m88798b(C18264z0 c18264z0) {
        c18264z0.getClass();
        this.f93408a = c18264z0;
        return this;
    }

    @Override // p614rp.C18264z0
    public void cancel() {
        this.f93408a.cancel();
    }

    @Override // p614rp.C18264z0
    public C18264z0 clearDeadline() {
        return this.f93408a.clearDeadline();
    }

    @Override // p614rp.C18264z0
    public C18264z0 clearTimeout() {
        return this.f93408a.clearTimeout();
    }

    @Override // p614rp.C18264z0
    public long deadlineNanoTime() {
        return this.f93408a.deadlineNanoTime();
    }

    @Override // p614rp.C18264z0
    public boolean hasDeadline() {
        return this.f93408a.hasDeadline();
    }

    @Override // p614rp.C18264z0
    public void throwIfReached() throws IOException {
        this.f93408a.throwIfReached();
    }

    @Override // p614rp.C18264z0
    public C18264z0 timeout(long j10, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.f93408a.timeout(j10, timeUnit);
    }

    @Override // p614rp.C18264z0
    public long timeoutNanos() {
        return this.f93408a.timeoutNanos();
    }

    @Override // p614rp.C18264z0
    public void waitUntilNotified(Object obj) throws InterruptedIOException {
        obj.getClass();
        this.f93408a.waitUntilNotified(obj);
    }

    @Override // p614rp.C18264z0
    public C18264z0 deadlineNanoTime(long j10) {
        return this.f93408a.deadlineNanoTime(j10);
    }
}
