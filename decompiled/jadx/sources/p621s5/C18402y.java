package p621s5;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: s5.y */
/* JADX INFO: loaded from: classes.dex */
public class C18402y {

    /* JADX INFO: renamed from: a */
    public long[] f93935a;

    /* JADX INFO: renamed from: b */
    public float[] f93936b = new float[20];

    /* JADX INFO: renamed from: c */
    public int f93937c = 0;

    public C18402y() {
        long[] jArr = new long[20];
        this.f93935a = jArr;
        Arrays.fill(jArr, Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public void m89328a(long j10, float f10) {
        int i10 = (this.f93937c + 1) % 20;
        this.f93937c = i10;
        this.f93935a[i10] = j10;
        this.f93936b[i10] = f10;
    }

    /* JADX INFO: renamed from: b */
    public float m89329b() {
        int i10 = this.f93937c;
        if (i10 == 0 && this.f93935a[i10] == Long.MIN_VALUE) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        long j10 = this.f93935a[i10];
        int i11 = 0;
        long j11 = j10;
        while (true) {
            long j12 = this.f93935a[i10];
            if (j12 == Long.MIN_VALUE) {
                break;
            }
            float f10 = j10 - j12;
            float fAbs = Math.abs(j12 - j11);
            if (f10 > 100.0f || fAbs > 40.0f) {
                break;
            }
            if (i10 == 0) {
                i10 = 20;
            }
            i10--;
            i11++;
            if (i11 >= 20) {
                break;
            }
            j11 = j12;
        }
        if (i11 < 2) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        int i12 = this.f93937c;
        if (i11 == 2) {
            int i13 = i12 == 0 ? 19 : i12 - 1;
            long[] jArr = this.f93935a;
            float f11 = jArr[i12] - jArr[i13];
            if (f11 == LlmConfig.TEMPERATURE_MIN) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            float[] fArr = this.f93936b;
            return ((fArr[i12] - fArr[i13]) / f11) * 1000.0f;
        }
        int i14 = ((i12 - i11) + 21) % 20;
        int i15 = (i12 + 21) % 20;
        long j13 = this.f93935a[i14];
        float f12 = this.f93936b[i14];
        int i16 = i14 + 1;
        float fM89330c = 0.0f;
        for (int i17 = i16 % 20; i17 != i15; i17 = (i17 + 1) % 20) {
            long j14 = this.f93935a[i17];
            float f13 = j14 - j13;
            if (f13 != LlmConfig.TEMPERATURE_MIN) {
                float f14 = this.f93936b[i17];
                float f15 = (f14 - f12) / f13;
                fM89330c += (f15 - m89330c(fM89330c)) * Math.abs(f15);
                if (i17 == i16) {
                    fM89330c *= 0.5f;
                }
                f12 = f14;
                j13 = j14;
            }
        }
        return m89330c(fM89330c) * 1000.0f;
    }

    /* JADX INFO: renamed from: c */
    public final float m89330c(float f10) {
        return (float) (((double) Math.signum(f10)) * Math.sqrt(Math.abs(f10) * 2.0f));
    }
}
