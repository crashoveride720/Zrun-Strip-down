package p373hh;

import gh.AbstractC13982r;
import p580qg.C17678m;

/* JADX INFO: renamed from: hh.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC14367a extends AbstractC13982r {

    /* JADX INFO: renamed from: b */
    public final int[] f79048b;

    /* JADX INFO: renamed from: e */
    public final int[] f79051e;

    /* JADX INFO: renamed from: f */
    public final int[] f79052f;

    /* JADX INFO: renamed from: a */
    public final int[] f79047a = new int[4];

    /* JADX INFO: renamed from: c */
    public final float[] f79049c = new float[4];

    /* JADX INFO: renamed from: d */
    public final float[] f79050d = new float[4];

    public AbstractC14367a() {
        int[] iArr = new int[8];
        this.f79048b = iArr;
        this.f79051e = new int[iArr.length / 2];
        this.f79052f = new int[iArr.length / 2];
    }

    /* JADX INFO: renamed from: h */
    public static void m75125h(int[] iArr, float[] fArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 < f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] - 1;
    }

    /* JADX INFO: renamed from: o */
    public static void m75126o(int[] iArr, float[] fArr) {
        int i10 = 0;
        float f10 = fArr[0];
        for (int i11 = 1; i11 < iArr.length; i11++) {
            float f11 = fArr[i11];
            if (f11 > f10) {
                i10 = i11;
                f10 = f11;
            }
        }
        iArr[i10] = iArr[i10] + 1;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m75127p(int[] iArr) {
        int i10 = iArr[0] + iArr[1];
        float f10 = i10 / ((iArr[2] + i10) + iArr[3]);
        if (f10 >= 0.7916667f && f10 <= 0.89285713f) {
            int i11 = Integer.MAX_VALUE;
            int i12 = Integer.MIN_VALUE;
            for (int i13 : iArr) {
                if (i13 > i12) {
                    i12 = i13;
                }
                if (i13 < i11) {
                    i11 = i13;
                }
            }
            if (i12 < i11 * 10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static int m75128q(int[] iArr, int[][] iArr2) throws C17678m {
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            if (AbstractC13982r.m73836e(iArr, iArr2[i10], 0.45f) < 0.2f) {
                return i10;
            }
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: i */
    public final int[] m75129i() {
        return this.f79048b;
    }

    /* JADX INFO: renamed from: j */
    public final int[] m75130j() {
        return this.f79047a;
    }

    /* JADX INFO: renamed from: k */
    public final int[] m75131k() {
        return this.f79052f;
    }

    /* JADX INFO: renamed from: l */
    public final float[] m75132l() {
        return this.f79050d;
    }

    /* JADX INFO: renamed from: m */
    public final int[] m75133m() {
        return this.f79051e;
    }

    /* JADX INFO: renamed from: n */
    public final float[] m75134n() {
        return this.f79049c;
    }
}
