package p267cp;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: cp.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C12891k extends CancellationException {
    public C12891k() {
        super("Child of the scoped flow was cancelled");
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
