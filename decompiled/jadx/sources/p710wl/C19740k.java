package p710wl;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C15518n0;

/* JADX INFO: renamed from: wl.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C19740k {
    /* JADX INFO: renamed from: c */
    public static final String m94248c(double d10) {
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d10 / 1000.0d)}, 1));
    }

    /* JADX INFO: renamed from: d */
    public static final String m94249d(long j10) {
        C15518n0 c15518n0 = C15518n0.f83341a;
        long j11 = 3600;
        long j12 = 60;
        return String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j10 / j11), Long.valueOf((j10 % j11) / j12), Long.valueOf(j10 % j12)}, 3));
    }
}
