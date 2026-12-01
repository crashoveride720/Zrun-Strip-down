package com.google.android.gms.internal.ads;

import android.util.Range;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.r3 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9401r3 {

    /* JADX INFO: renamed from: a */
    public long f55330a;

    /* JADX INFO: renamed from: b */
    public long f55331b;

    /* JADX INFO: renamed from: c */
    public double f55332c;

    /* JADX INFO: renamed from: d */
    public Range f55333d;

    public C9401r3(float f10) {
        Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d));
        this.f55333d = range;
        this.f55332c = ((Double) range.getUpper()).doubleValue();
        this.f55330a = -9223372036854775807L;
        this.f55331b = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX INFO: renamed from: a */
    public final void m54939a(long j10, long j11) {
        double dDoubleValue;
        g64.m49630a(j10 != -9223372036854775807L);
        g64.m49630a(j11 != -9223372036854775807L);
        long j12 = this.f55330a;
        if (j12 != -9223372036854775807L) {
            long j13 = this.f55331b;
            if (j13 == -9223372036854775807L || j10 == j12) {
                dDoubleValue = ((Double) this.f55333d.getUpper()).doubleValue();
            } else {
                dDoubleValue = (j11 - j13) / (j10 - j12);
            }
        } else {
            dDoubleValue = ((Double) this.f55333d.getUpper()).doubleValue();
        }
        this.f55332c = (this.f55332c * 0.800000011920929d) + (((Double) this.f55333d.clamp(Double.valueOf(dDoubleValue))).doubleValue() * 0.20000000298023224d);
        this.f55330a = j10;
        this.f55331b = j11;
    }

    /* JADX INFO: renamed from: b */
    public final long m54940b(long j10) {
        long j11 = this.f55330a;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (long) (this.f55331b + ((j10 - j11) * this.f55332c));
    }

    /* JADX INFO: renamed from: c */
    public final void m54941c(float f10) {
        g64.m49630a(f10 > LlmConfig.TEMPERATURE_MIN);
        this.f55333d = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        m54942d();
    }

    /* JADX INFO: renamed from: d */
    public final void m54942d() {
        this.f55332c = ((Double) this.f55333d.getUpper()).doubleValue();
        this.f55330a = -9223372036854775807L;
        this.f55331b = -9223372036854775807L;
    }
}
