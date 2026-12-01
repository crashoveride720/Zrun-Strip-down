package p465lo;

import p272d2.C12946b;
import p739xn.C20220e;

/* JADX INFO: renamed from: lo.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15829a {
    /* JADX INFO: renamed from: a */
    public static final void m80880a(AutoCloseable autoCloseable, Throwable th2) throws Exception {
        if (autoCloseable != null) {
            if (th2 == null) {
                C12946b.m69853a(autoCloseable);
                return;
            }
            try {
                C12946b.m69853a(autoCloseable);
            } catch (Throwable th3) {
                C20220e.m95598a(th2, th3);
            }
        }
    }
}
