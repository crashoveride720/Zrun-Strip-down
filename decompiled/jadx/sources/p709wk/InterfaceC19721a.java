package p709wk;

import p009a8.C0154h;
import p009a8.C0162p;
import p614rp.C18237m;

/* JADX INFO: renamed from: wk.a */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC19721a {
    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m94231a(InterfaceC19721a interfaceC19721a, long j10, Integer num, String str, Throwable th2, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: onError");
            return;
        }
        if ((i10 & 8) != 0) {
            th2 = null;
        }
        interfaceC19721a.onError(j10, num, str, th2);
    }

    default void onCancel(long j10, int i10, String str) {
    }

    default void onError(long j10, Integer num, String str, Throwable th2) {
    }

    default void onFinish(long j10, int i10, String str) {
    }

    default void onLog(C0154h c0154h) {
        c0154h.getClass();
    }

    default void onStatistics(C0162p c0162p) {
        c0162p.getClass();
    }
}
