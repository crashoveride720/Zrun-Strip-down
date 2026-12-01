package p365h9;

import android.annotation.TargetApi;
import android.os.SystemClock;

/* JADX INFO: renamed from: h9.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C14192g {

    /* JADX INFO: renamed from: a */
    public static final double f78309a = 1.0d / Math.pow(10.0d, 6.0d);

    /* JADX INFO: renamed from: a */
    public static double m74639a(long j10) {
        return (m74640b() - j10) * f78309a;
    }

    @TargetApi(17)
    /* JADX INFO: renamed from: b */
    public static long m74640b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
