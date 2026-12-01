package p267cp;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: cp.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C12878a extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient Object f73061a;

    public C12878a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f73061a = obj;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
