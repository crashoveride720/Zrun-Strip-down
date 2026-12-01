package p518og;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: og.s */
/* JADX INFO: loaded from: classes4.dex */
public final class C16855s {
    /* JADX INFO: renamed from: a */
    public static void m84214a(Object obj, long j10) {
        LockSupport.parkNanos(obj, Math.min(j10, 2147483647999999999L));
    }
}
