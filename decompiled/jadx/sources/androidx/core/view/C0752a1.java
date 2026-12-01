package androidx.core.view;

import android.view.MotionEvent;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: androidx.core.view.a1 */
/* JADX INFO: loaded from: classes.dex */
public class C0752a1 {

    /* JADX INFO: renamed from: a */
    public final float[] f3704a = new float[20];

    /* JADX INFO: renamed from: b */
    public final long[] f3705b = new long[20];

    /* JADX INFO: renamed from: c */
    public float f3706c = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: d */
    public int f3707d = 0;

    /* JADX INFO: renamed from: e */
    public int f3708e = 0;

    /* JADX INFO: renamed from: f */
    public static float m3827f(float f10) {
        return (f10 < LlmConfig.TEMPERATURE_MIN ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f10) * 2.0f));
    }

    /* JADX INFO: renamed from: a */
    public void m3828a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f3707d != 0 && eventTime - this.f3705b[this.f3708e] > 40) {
            m3829b();
        }
        int i10 = (this.f3708e + 1) % 20;
        this.f3708e = i10;
        int i11 = this.f3707d;
        if (i11 != 20) {
            this.f3707d = i11 + 1;
        }
        this.f3704a[i10] = motionEvent.getAxisValue(26);
        this.f3705b[this.f3708e] = eventTime;
    }

    /* JADX INFO: renamed from: b */
    public final void m3829b() {
        this.f3707d = 0;
        this.f3706c = LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: c */
    public void m3830c(int i10, float f10) {
        float fM3832e = m3832e() * i10;
        this.f3706c = fM3832e;
        if (fM3832e < (-Math.abs(f10))) {
            this.f3706c = -Math.abs(f10);
        } else if (this.f3706c > Math.abs(f10)) {
            this.f3706c = Math.abs(f10);
        }
    }

    /* JADX INFO: renamed from: d */
    public float m3831d(int i10) {
        return i10 != 26 ? LlmConfig.TEMPERATURE_MIN : this.f3706c;
    }

    /* JADX INFO: renamed from: e */
    public final float m3832e() {
        long[] jArr;
        long j10;
        int i10;
        int i11 = this.f3707d;
        if (i11 < 2) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        int i12 = this.f3708e;
        int i13 = ((i12 + 20) - (i11 - 1)) % 20;
        long j11 = this.f3705b[i12];
        while (true) {
            jArr = this.f3705b;
            j10 = jArr[i13];
            long j12 = j11 - j10;
            i10 = this.f3707d;
            if (j12 <= 100) {
                break;
            }
            this.f3707d = i10 - 1;
            i13 = (i13 + 1) % 20;
        }
        if (i10 < 2) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (i10 == 2) {
            int i14 = (i13 + 1) % 20;
            long j13 = jArr[i14];
            return j10 == j13 ? LlmConfig.TEMPERATURE_MIN : this.f3704a[i14] / (j13 - j10);
        }
        float fAbs = 0.0f;
        int i15 = 0;
        for (int i16 = 0; i16 < this.f3707d - 1; i16++) {
            int i17 = i16 + i13;
            long[] jArr2 = this.f3705b;
            long j14 = jArr2[i17 % 20];
            int i18 = (i17 + 1) % 20;
            if (jArr2[i18] != j14) {
                i15++;
                float fM3827f = m3827f(fAbs);
                float f10 = this.f3704a[i18] / (this.f3705b[i18] - j14);
                fAbs += (f10 - fM3827f) * Math.abs(f10);
                if (i15 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return m3827f(fAbs);
    }
}
