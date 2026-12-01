package p039c1;

import java.util.Arrays;

/* JADX INFO: renamed from: c1.h */
/* JADX INFO: loaded from: classes.dex */
public class C2091h {

    /* JADX INFO: renamed from: c */
    public double[] f9632c;

    /* JADX INFO: renamed from: d */
    public String f9633d;

    /* JADX INFO: renamed from: e */
    public C2090g f9634e;

    /* JADX INFO: renamed from: f */
    public int f9635f;

    /* JADX INFO: renamed from: a */
    public float[] f9630a = new float[0];

    /* JADX INFO: renamed from: b */
    public double[] f9631b = new double[0];

    /* JADX INFO: renamed from: g */
    public double f9636g = 6.283185307179586d;

    /* JADX INFO: renamed from: h */
    public boolean f9637h = false;

    /* JADX INFO: renamed from: a */
    public void m9000a(double d10, float f10) {
        int length = this.f9630a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f9631b, d10);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f9631b = Arrays.copyOf(this.f9631b, length);
        this.f9630a = Arrays.copyOf(this.f9630a, length);
        this.f9632c = new double[length];
        double[] dArr = this.f9631b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f9631b[iBinarySearch] = d10;
        this.f9630a[iBinarySearch] = f10;
        this.f9637h = false;
    }

    /* JADX INFO: renamed from: b */
    public double m9001b(double d10) {
        if (d10 <= 0.0d) {
            return 0.0d;
        }
        if (d10 >= 1.0d) {
            return 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f9631b, d10);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        float[] fArr = this.f9630a;
        float f10 = fArr[iBinarySearch];
        int i10 = iBinarySearch - 1;
        float f11 = fArr[i10];
        double d11 = f10 - f11;
        double[] dArr = this.f9631b;
        double d12 = dArr[iBinarySearch];
        double d13 = dArr[i10];
        double d14 = d11 / (d12 - d13);
        return this.f9632c[i10] + ((((double) f11) - (d14 * d13)) * (d10 - d13)) + ((d14 * ((d10 * d10) - (d13 * d13))) / 2.0d);
    }

    /* JADX INFO: renamed from: c */
    public double m9002c(double d10, double d11) {
        double dAbs;
        double dM9001b = m9001b(d10) + d11;
        switch (this.f9635f) {
            case 1:
                return Math.signum(0.5d - (dM9001b % 1.0d));
            case 2:
                dAbs = Math.abs((((dM9001b * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((dM9001b * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((dM9001b * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f9636g * (d11 + dM9001b));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((dM9001b * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.f9634e.mo8958c(dM9001b % 1.0d, 0);
            default:
                return Math.sin(this.f9636g * dM9001b);
        }
        return 1.0d - dAbs;
    }

    /* JADX INFO: renamed from: d */
    public void m9003d() {
        double d10 = 0.0d;
        int i10 = 0;
        while (true) {
            float[] fArr = this.f9630a;
            if (i10 >= fArr.length) {
                break;
            }
            d10 += (double) fArr[i10];
            i10++;
        }
        double d11 = 0.0d;
        int i11 = 1;
        while (true) {
            float[] fArr2 = this.f9630a;
            if (i11 >= fArr2.length) {
                break;
            }
            int i12 = i11 - 1;
            float f10 = (fArr2[i12] + fArr2[i11]) / 2.0f;
            double[] dArr = this.f9631b;
            d11 += (dArr[i11] - dArr[i12]) * ((double) f10);
            i11++;
        }
        int i13 = 0;
        while (true) {
            float[] fArr3 = this.f9630a;
            if (i13 >= fArr3.length) {
                break;
            }
            fArr3[i13] = fArr3[i13] * ((float) (d10 / d11));
            i13++;
        }
        this.f9632c[0] = 0.0d;
        int i14 = 1;
        while (true) {
            float[] fArr4 = this.f9630a;
            if (i14 >= fArr4.length) {
                this.f9637h = true;
                return;
            }
            int i15 = i14 - 1;
            float f11 = (fArr4[i15] + fArr4[i14]) / 2.0f;
            double[] dArr2 = this.f9631b;
            double d12 = dArr2[i14] - dArr2[i15];
            double[] dArr3 = this.f9632c;
            dArr3[i14] = dArr3[i15] + (d12 * ((double) f11));
            i14++;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m9004e(int i10, String str) {
        this.f9635f = i10;
        this.f9633d = str;
        if (str != null) {
            this.f9634e = C2090g.m8995h(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f9631b) + " period=" + Arrays.toString(this.f9630a);
    }
}
