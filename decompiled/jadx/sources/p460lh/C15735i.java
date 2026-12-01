package p460lh;

import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Array;
import kh.C15409a;
import p758yg.C20666a;

/* JADX INFO: renamed from: lh.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C15735i {

    /* JADX INFO: renamed from: a */
    public static final float[][] f83970a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, C15409a.f83133b.length, 8);

    static {
        int i10;
        int i11 = 0;
        while (true) {
            int[] iArr = C15409a.f83133b;
            if (i11 >= iArr.length) {
                return;
            }
            int i12 = iArr[i11];
            int i13 = i12 & 1;
            int i14 = 0;
            while (i14 < 8) {
                float f10 = LlmConfig.TEMPERATURE_MIN;
                while (true) {
                    i10 = i12 & 1;
                    if (i10 == i13) {
                        f10 += 1.0f;
                        i12 >>= 1;
                    }
                }
                f83970a[i11][7 - i14] = f10 / 17.0f;
                i14++;
                i13 = i10;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m80847a(int[] iArr) {
        long j10 = 0;
        for (int i10 = 0; i10 < iArr.length; i10++) {
            for (int i11 = 0; i11 < iArr[i10]; i11++) {
                int i12 = 1;
                long j11 = j10 << 1;
                if (i10 % 2 != 0) {
                    i12 = 0;
                }
                j10 = j11 | ((long) i12);
            }
        }
        return (int) j10;
    }

    /* JADX INFO: renamed from: b */
    public static int m80848b(int[] iArr) {
        int iM97274d = C20666a.m97274d(iArr);
        float[] fArr = new float[8];
        if (iM97274d > 1) {
            for (int i10 = 0; i10 < 8; i10++) {
                fArr[i10] = iArr[i10] / iM97274d;
            }
        }
        float f10 = Float.MAX_VALUE;
        int i11 = -1;
        int i12 = 0;
        while (true) {
            float[][] fArr2 = f83970a;
            if (i12 >= fArr2.length) {
                return i11;
            }
            float[] fArr3 = fArr2[i12];
            float f11 = LlmConfig.TEMPERATURE_MIN;
            for (int i13 = 0; i13 < 8; i13++) {
                float f12 = fArr3[i13] - fArr[i13];
                f11 += f12 * f12;
                if (f11 >= f10) {
                    break;
                }
            }
            if (f11 < f10) {
                i11 = C15409a.f83133b[i12];
                f10 = f11;
            }
            i12++;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m80849c(int[] iArr) {
        int iM80847a = m80847a(iArr);
        if (C15409a.m79759a(iM80847a) == -1) {
            return -1;
        }
        return iM80847a;
    }

    /* JADX INFO: renamed from: d */
    public static int m80850d(int[] iArr) {
        int iM80849c = m80849c(m80851e(iArr));
        return iM80849c != -1 ? iM80849c : m80848b(iArr);
    }

    /* JADX INFO: renamed from: e */
    public static int[] m80851e(int[] iArr) {
        float fM97274d = C20666a.m97274d(iArr);
        int[] iArr2 = new int[8];
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 17; i12++) {
            float f10 = (fM97274d / 34.0f) + ((i12 * fM97274d) / 17.0f);
            int i13 = iArr[i11];
            if (i10 + i13 <= f10) {
                i10 += i13;
                i11++;
            }
            iArr2[i11] = iArr2[i11] + 1;
        }
        return iArr2;
    }
}
