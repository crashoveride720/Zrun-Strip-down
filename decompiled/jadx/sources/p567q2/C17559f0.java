package p567q2;

import com.zijun.voicelib.llm.LlmConfig;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17559f0 {

    /* JADX INFO: renamed from: d */
    public static final C17559f0 f89441d = new C17559f0(1.0f);

    /* JADX INFO: renamed from: e */
    public static final String f89442e = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: f */
    public static final String f89443f = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: a */
    public final float f89444a;

    /* JADX INFO: renamed from: b */
    public final float f89445b;

    /* JADX INFO: renamed from: c */
    public final int f89446c;

    public C17559f0(float f10, float f11) {
        C18598a.m90012a(f10 > LlmConfig.TEMPERATURE_MIN);
        C18598a.m90012a(f11 > LlmConfig.TEMPERATURE_MIN);
        this.f89444a = f10;
        this.f89445b = f11;
        this.f89446c = Math.round(f10 * 1000.0f);
    }

    /* JADX INFO: renamed from: a */
    public long m85650a(long j10) {
        return j10 * ((long) this.f89446c);
    }

    /* JADX INFO: renamed from: b */
    public C17559f0 m85651b(float f10) {
        return new C17559f0(f10, this.f89445b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C17559f0.class == obj.getClass()) {
            C17559f0 c17559f0 = (C17559f0) obj;
            if (this.f89444a == c17559f0.f89444a && this.f89445b == c17559f0.f89445b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f89444a)) * 31) + Float.floatToRawIntBits(this.f89445b);
    }

    public String toString() {
        return C18643w0.m90358E("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f89444a), Float.valueOf(this.f89445b));
    }

    public C17559f0(float f10) {
        this(f10, 1.0f);
    }
}
