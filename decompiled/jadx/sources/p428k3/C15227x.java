package p428k3;

import android.util.Range;
import com.zijun.voicelib.llm.LlmConfig;
import p631t2.C18598a;

/* JADX INFO: renamed from: k3.x */
/* JADX INFO: loaded from: classes.dex */
public class C15227x {

    /* JADX INFO: renamed from: a */
    public long f82240a;

    /* JADX INFO: renamed from: b */
    public long f82241b;

    /* JADX INFO: renamed from: c */
    public double f82242c;

    /* JADX INFO: renamed from: d */
    public Range<Double> f82243d;

    public C15227x(float f10) {
        C18598a.m90012a(f10 > LlmConfig.TEMPERATURE_MIN);
        Range<Double> range = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        this.f82243d = range;
        this.f82242c = ((Double) range.getUpper()).doubleValue();
        this.f82240a = -9223372036854775807L;
        this.f82241b = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: a */
    public final double m78739a(long j10, long j11) {
        long j12 = this.f82240a;
        if (j12 != -9223372036854775807L) {
            long j13 = this.f82241b;
            if (j13 != -9223372036854775807L && j10 != j12) {
                return (j11 - j13) / (j10 - j12);
            }
        }
        return ((Double) this.f82243d.getUpper()).doubleValue();
    }

    /* JADX INFO: renamed from: b */
    public void m78740b(long j10, long j11) {
        C18598a.m90012a(j10 != -9223372036854775807L);
        C18598a.m90012a(j11 != -9223372036854775807L);
        m78744f(((Double) this.f82243d.clamp(Double.valueOf(m78739a(j10, j11)))).doubleValue());
        this.f82240a = j10;
        this.f82241b = j11;
    }

    /* JADX INFO: renamed from: c */
    public long m78741c(long j10) {
        long j11 = this.f82240a;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (long) (this.f82241b + ((j10 - j11) * this.f82242c));
    }

    /* JADX INFO: renamed from: d */
    public void m78742d() {
        this.f82242c = ((Double) this.f82243d.getUpper()).doubleValue();
        this.f82240a = -9223372036854775807L;
        this.f82241b = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: e */
    public void m78743e(float f10) {
        C18598a.m90012a(f10 > LlmConfig.TEMPERATURE_MIN);
        this.f82243d = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        m78742d();
    }

    /* JADX INFO: renamed from: f */
    public final void m78744f(double d10) {
        this.f82242c = (this.f82242c * 0.800000011920929d) + (d10 * 0.20000000298023224d);
    }
}
