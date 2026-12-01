package p766yo;

import p290dp.C13185e0;

/* JADX INFO: renamed from: yo.o1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20882o1 {

    /* JADX INFO: renamed from: a */
    public static final C13185e0 f102106a = new C13185e0("REMOVED_TASK");

    /* JADX INFO: renamed from: b */
    public static final C13185e0 f102107b = new C13185e0("CLOSED_EMPTY");

    /* JADX INFO: renamed from: c */
    public static final long m98026c(long j10) {
        return j10 / 1000000;
    }

    /* JADX INFO: renamed from: d */
    public static final long m98027d(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        if (j10 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j10 * 1000000;
    }
}
