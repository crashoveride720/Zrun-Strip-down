package p039c1;

import java.lang.reflect.Array;
import java.text.DecimalFormat;

/* JADX INFO: renamed from: c1.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2098o {

    /* JADX INFO: renamed from: k */
    public static float f9673k = 6.2831855f;

    /* JADX INFO: renamed from: a */
    public AbstractC2085b f9674a;

    /* JADX INFO: renamed from: e */
    public int f9678e;

    /* JADX INFO: renamed from: f */
    public String f9679f;

    /* JADX INFO: renamed from: i */
    public long f9682i;

    /* JADX INFO: renamed from: b */
    public int f9675b = 0;

    /* JADX INFO: renamed from: c */
    public int[] f9676c = new int[10];

    /* JADX INFO: renamed from: d */
    public float[][] f9677d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* JADX INFO: renamed from: g */
    public float[] f9680g = new float[3];

    /* JADX INFO: renamed from: h */
    public boolean f9681h = false;

    /* JADX INFO: renamed from: j */
    public float f9683j = Float.NaN;

    /* JADX INFO: renamed from: c1.o$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m9028a(int[] iArr, float[][] fArr, int i10, int i11) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i11;
            iArr2[1] = i10;
            int i12 = 2;
            while (i12 > 0) {
                int i13 = iArr2[i12 - 1];
                int i14 = i12 - 2;
                int i15 = iArr2[i14];
                if (i13 < i15) {
                    int iM9029b = m9029b(iArr, fArr, i13, i15);
                    iArr2[i14] = iM9029b - 1;
                    iArr2[i12 - 1] = i13;
                    int i16 = i12 + 1;
                    iArr2[i12] = i15;
                    i12 += 2;
                    iArr2[i16] = iM9029b + 1;
                } else {
                    i12 = i14;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static int m9029b(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i11];
            int i13 = i10;
            while (i10 < i11) {
                if (iArr[i10] <= i12) {
                    m9030c(iArr, fArr, i13, i10);
                    i13++;
                }
                i10++;
            }
            m9030c(iArr, fArr, i13, i11);
            return i13;
        }

        /* JADX INFO: renamed from: c */
        public static void m9030c(int[] iArr, float[][] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float[] fArr2 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = fArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public float m9023a(float f10) {
        float fAbs;
        switch (this.f9675b) {
            case 1:
                return Math.signum(f10 * f9673k);
            case 2:
                fAbs = Math.abs(f10);
                break;
            case 3:
                return (((f10 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f10 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f10 * f9673k);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f10 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f10 * f9673k);
        }
        return 1.0f - fAbs;
    }

    /* JADX INFO: renamed from: b */
    public void mo9024b(int i10, float f10, float f11, int i11, float f12) {
        int[] iArr = this.f9676c;
        int i12 = this.f9678e;
        iArr[i12] = i10;
        float[] fArr = this.f9677d[i12];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        this.f9675b = Math.max(this.f9675b, i11);
        this.f9678e++;
    }

    /* JADX INFO: renamed from: c */
    public void m9025c(long j10) {
        this.f9682i = j10;
    }

    /* JADX INFO: renamed from: d */
    public void m9026d(String str) {
        this.f9679f = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX INFO: renamed from: e */
    public void mo9027e(int i10) {
        int i11 = this.f9678e;
        if (i11 == 0) {
            System.err.println("Error no points added to " + this.f9679f);
            return;
        }
        a.m9028a(this.f9676c, this.f9677d, 0, i11 - 1);
        int i12 = 1;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f9676c;
            if (i12 >= iArr.length) {
                break;
            }
            if (iArr[i12] != iArr[i12 - 1]) {
                i13++;
            }
            i12++;
        }
        if (i13 == 0) {
            i13 = 1;
        }
        double[] dArr = new double[i13];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i13, 3);
        int i14 = 0;
        for (int i15 = 0; i15 < this.f9678e; i15++) {
            if (i15 > 0) {
                int[] iArr2 = this.f9676c;
                if (iArr2[i15] != iArr2[i15 - 1]) {
                    dArr[i14] = ((double) this.f9676c[i15]) * 0.01d;
                    double[] dArr3 = dArr2[i14];
                    float[] fArr = this.f9677d[i15];
                    dArr3[0] = fArr[0];
                    dArr3[1] = fArr[1];
                    dArr3[2] = fArr[2];
                    i14++;
                }
            } else {
                dArr[i14] = ((double) this.f9676c[i15]) * 0.01d;
                double[] dArr4 = dArr2[i14];
                float[] fArr2 = this.f9677d[i15];
                dArr4[0] = fArr2[0];
                dArr4[1] = fArr2[1];
                dArr4[2] = fArr2[2];
                i14++;
            }
        }
        this.f9674a = AbstractC2085b.m8974a(i10, dArr, dArr2);
    }

    public String toString() {
        String str = this.f9679f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f9678e; i10++) {
            str = str + "[" + this.f9676c[i10] + " , " + decimalFormat.format(this.f9677d[i10]) + "] ";
        }
        return str;
    }
}
