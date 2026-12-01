package com.efs.sdk.memleaksdk.monitor.internal;

import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C15518n0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cx */
/* JADX INFO: loaded from: classes3.dex */
public final class C8426cx {

    /* JADX INFO: renamed from: a */
    public static final C8426cx f41081a = new C8426cx();

    private C8426cx() {
    }

    /* JADX INFO: renamed from: a */
    public final int m44571a(int i10, double d10) {
        long jCeil = (long) Math.ceil(((double) i10) / d10);
        if (jCeil == i10) {
            jCeil++;
        }
        long jMax = Math.max(4, m44575b(jCeil));
        if (jMax <= MemoryConstants.f12967GB) {
            return (int) jMax;
        }
        C15518n0 c15518n0 = C15518n0.f83341a;
        C3552j.m15396a(String.format(Locale.ROOT, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Double.valueOf(d10)}, 2)));
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final long m44575b(long j10) {
        long j11 = j10 - 1;
        long j12 = j11 | (j11 >> 1);
        long j13 = j12 | (j12 >> 2);
        long j14 = j13 | (j13 >> 4);
        long j15 = j14 | (j14 >> 8);
        long j16 = j15 | (j15 >> 16);
        return (j16 | (j16 >> 32)) + 1;
    }

    /* JADX INFO: renamed from: b */
    public final int m44574b(int i10, double d10) {
        return Math.min(i10 - 1, (int) Math.ceil(((double) i10) * d10));
    }

    /* JADX INFO: renamed from: a */
    public final int m44573a(long j10) {
        long j11 = j10 * (-7046029254386353131L);
        return (int) (j11 ^ (j11 >>> 32));
    }

    /* JADX INFO: renamed from: a */
    public final int m44572a(int i10, int i11, double d10) {
        if (i10 != 1073741824) {
            return i10 << 1;
        }
        C15518n0 c15518n0 = C15518n0.f83341a;
        C3552j.m15396a(String.format(Locale.ROOT, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", Arrays.copyOf(new Object[]{Integer.valueOf(i11), Double.valueOf(d10)}, 2)));
        return 0;
    }
}
