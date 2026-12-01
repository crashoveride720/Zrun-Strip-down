package p580qg;

import com.zijun.voicelib.llm.LlmConfig;
import p758yg.C20666a;

/* JADX INFO: renamed from: qg.t */
/* JADX INFO: loaded from: classes4.dex */
public class C17685t {

    /* JADX INFO: renamed from: a */
    public final float f90357a;

    /* JADX INFO: renamed from: b */
    public final float f90358b;

    public C17685t(float f10, float f11) {
        this.f90357a = f10;
        this.f90358b = f11;
    }

    /* JADX INFO: renamed from: a */
    public static float m86262a(C17685t c17685t, C17685t c17685t2, C17685t c17685t3) {
        float f10 = c17685t2.f90357a;
        float f11 = c17685t2.f90358b;
        return ((c17685t3.f90357a - f10) * (c17685t.f90358b - f11)) - ((c17685t3.f90358b - f11) * (c17685t.f90357a - f10));
    }

    /* JADX INFO: renamed from: b */
    public static float m86263b(C17685t c17685t, C17685t c17685t2) {
        return C20666a.m97271a(c17685t.f90357a, c17685t.f90358b, c17685t2.f90357a, c17685t2.f90358b);
    }

    /* JADX INFO: renamed from: e */
    public static void m86264e(C17685t[] c17685tArr) {
        C17685t c17685t;
        C17685t c17685t2;
        C17685t c17685t3;
        float fM86263b = m86263b(c17685tArr[0], c17685tArr[1]);
        float fM86263b2 = m86263b(c17685tArr[1], c17685tArr[2]);
        float fM86263b3 = m86263b(c17685tArr[0], c17685tArr[2]);
        if (fM86263b2 >= fM86263b && fM86263b2 >= fM86263b3) {
            c17685t = c17685tArr[0];
            c17685t2 = c17685tArr[1];
            c17685t3 = c17685tArr[2];
        } else if (fM86263b3 < fM86263b2 || fM86263b3 < fM86263b) {
            c17685t = c17685tArr[2];
            c17685t2 = c17685tArr[0];
            c17685t3 = c17685tArr[1];
        } else {
            c17685t = c17685tArr[1];
            c17685t2 = c17685tArr[0];
            c17685t3 = c17685tArr[2];
        }
        if (m86262a(c17685t2, c17685t, c17685t3) < LlmConfig.TEMPERATURE_MIN) {
            C17685t c17685t4 = c17685t3;
            c17685t3 = c17685t2;
            c17685t2 = c17685t4;
        }
        c17685tArr[0] = c17685t2;
        c17685tArr[1] = c17685t;
        c17685tArr[2] = c17685t3;
    }

    /* JADX INFO: renamed from: c */
    public final float m86265c() {
        return this.f90357a;
    }

    /* JADX INFO: renamed from: d */
    public final float m86266d() {
        return this.f90358b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C17685t) {
            C17685t c17685t = (C17685t) obj;
            if (this.f90357a == c17685t.f90357a && this.f90358b == c17685t.f90358b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f90357a) * 31) + Float.floatToIntBits(this.f90358b);
    }

    public final String toString() {
        return "(" + this.f90357a + ',' + this.f90358b + ')';
    }
}
