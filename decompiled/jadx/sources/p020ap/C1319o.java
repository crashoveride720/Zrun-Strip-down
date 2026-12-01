package p020ap;

import java.util.concurrent.CancellationException;
import p766yo.C20886p1;

/* JADX INFO: renamed from: ap.o */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C1319o {
    /* JADX INFO: renamed from: a */
    public static final void m7136a(InterfaceC1327w<?> interfaceC1327w, Throwable th2) {
        CancellationException cancellationExceptionM98034a = null;
        if (th2 != null) {
            cancellationExceptionM98034a = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            if (cancellationExceptionM98034a == null) {
                cancellationExceptionM98034a = C20886p1.m98034a("Channel was consumed, consumer had failed", th2);
            }
        }
        interfaceC1327w.mo7028e(cancellationExceptionM98034a);
    }
}
