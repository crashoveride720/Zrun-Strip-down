package p039c1;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: renamed from: c1.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2093j {

    /* JADX INFO: renamed from: a */
    public AbstractC2085b f9640a;

    /* JADX INFO: renamed from: b */
    public int[] f9641b = new int[10];

    /* JADX INFO: renamed from: c */
    public float[] f9642c = new float[10];

    /* JADX INFO: renamed from: d */
    public int f9643d;

    /* JADX INFO: renamed from: e */
    public String f9644e;

    /* JADX INFO: renamed from: c1.j$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m9011a(int[] iArr, float[] fArr, int i10, int i11) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i11;
            iArr2[1] = i10;
            int i12 = 2;
            while (i12 > 0) {
                int i13 = iArr2[i12 - 1];
                int i14 = i12 - 2;
                int i15 = iArr2[i14];
                if (i13 < i15) {
                    int iM9012b = m9012b(iArr, fArr, i13, i15);
                    iArr2[i14] = iM9012b - 1;
                    iArr2[i12 - 1] = i13;
                    int i16 = i12 + 1;
                    iArr2[i12] = i15;
                    i12 += 2;
                    iArr2[i16] = iM9012b + 1;
                } else {
                    i12 = i14;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static int m9012b(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i11];
            int i13 = i10;
            while (i10 < i11) {
                if (iArr[i10] <= i12) {
                    m9013c(iArr, fArr, i13, i10);
                    i13++;
                }
                i10++;
            }
            m9013c(iArr, fArr, i13, i11);
            return i13;
        }

        /* JADX INFO: renamed from: c */
        public static void m9013c(int[] iArr, float[] fArr, int i10, int i11) {
            int i12 = iArr[i10];
            iArr[i10] = iArr[i11];
            iArr[i11] = i12;
            float f10 = fArr[i10];
            fArr[i10] = fArr[i11];
            fArr[i11] = f10;
        }
    }

    /* JADX INFO: renamed from: a */
    public float m9007a(float f10) {
        return (float) this.f9640a.mo8958c(f10, 0);
    }

    /* JADX INFO: renamed from: b */
    public void mo9008b(int i10, float f10) {
        int[] iArr = this.f9641b;
        if (iArr.length < this.f9643d + 1) {
            this.f9641b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f9642c;
            this.f9642c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f9641b;
        int i11 = this.f9643d;
        iArr2[i11] = i10;
        this.f9642c[i11] = f10;
        this.f9643d = i11 + 1;
    }

    /* JADX INFO: renamed from: c */
    public void m9009c(String str) {
        this.f9644e = str;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX INFO: renamed from: d */
    public void mo9010d(int i10) {
        int i11 = this.f9643d;
        if (i11 == 0) {
            return;
        }
        a.m9011a(this.f9641b, this.f9642c, 0, i11 - 1);
        int i12 = 1;
        for (int i13 = 1; i13 < this.f9643d; i13++) {
            int[] iArr = this.f9641b;
            if (iArr[i13 - 1] != iArr[i13]) {
                i12++;
            }
        }
        double[] dArr = new double[i12];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i12, 1);
        int i14 = 0;
        for (int i15 = 0; i15 < this.f9643d; i15++) {
            if (i15 > 0) {
                int[] iArr2 = this.f9641b;
                if (iArr2[i15] != iArr2[i15 - 1]) {
                    dArr[i14] = ((double) this.f9641b[i15]) * 0.01d;
                    dArr2[i14][0] = this.f9642c[i15];
                    i14++;
                }
            } else {
                dArr[i14] = ((double) this.f9641b[i15]) * 0.01d;
                dArr2[i14][0] = this.f9642c[i15];
                i14++;
            }
        }
        this.f9640a = AbstractC2085b.m8974a(i10, dArr, dArr2);
    }

    public String toString() {
        String str = this.f9644e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f9643d; i10++) {
            str = str + "[" + this.f9641b[i10] + " , " + decimalFormat.format(this.f9642c[i10]) + "] ";
        }
        return str;
    }
}
