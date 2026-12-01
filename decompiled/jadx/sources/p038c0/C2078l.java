package p038c0;

import android.os.Handler;
import android.os.Looper;
import p566q1.C17540j;

/* JADX INFO: renamed from: c0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C2078l {

    /* JADX INFO: renamed from: a */
    public static volatile Handler f9554a;

    /* JADX INFO: renamed from: a */
    public static Handler m8926a() {
        if (f9554a != null) {
            return f9554a;
        }
        synchronized (C2078l.class) {
            try {
                if (f9554a == null) {
                    f9554a = C17540j.m85579a(Looper.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f9554a;
    }
}
