package p270d0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: renamed from: d0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C12942g {

    /* JADX INFO: renamed from: a */
    public static volatile ScheduledExecutorService f73250a;

    /* JADX INFO: renamed from: a */
    public static ScheduledExecutorService m69838a() {
        if (f73250a != null) {
            return f73250a;
        }
        synchronized (C12942g.class) {
            try {
                if (f73250a == null) {
                    f73250a = new ScheduledExecutorServiceC12939d(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f73250a;
    }
}
