package p766yo;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: yo.p1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20886p1 {
    /* JADX INFO: renamed from: a */
    public static final CancellationException m98034a(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }
}
