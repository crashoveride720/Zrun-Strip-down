package p039c1;

/* JADX INFO: renamed from: c1.f */
/* JADX INFO: loaded from: classes.dex */
public class C2089f extends AbstractC2085b {

    /* JADX INFO: renamed from: a */
    public double[] f9620a;

    /* JADX INFO: renamed from: b */
    public double[][] f9621b;

    /* JADX INFO: renamed from: c */
    public double f9622c;

    /* JADX INFO: renamed from: d */
    public boolean f9623d = true;

    /* JADX INFO: renamed from: e */
    public double[] f9624e;

    public C2089f(double[] dArr, double[][] dArr2) {
        this.f9622c = Double.NaN;
        int length = dArr2[0].length;
        this.f9624e = new double[length];
        this.f9620a = dArr;
        this.f9621b = dArr2;
        if (length <= 2) {
            return;
        }
        int i10 = 0;
        double d10 = 0.0d;
        while (true) {
            double d11 = d10;
            if (i10 >= dArr.length) {
                this.f9622c = 0.0d;
                return;
            }
            double d12 = dArr2[i10][0];
            if (i10 > 0) {
                Math.hypot(d12 - d10, d12 - d11);
            }
            i10++;
            d10 = d12;
        }
    }

    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: c */
    public double mo8958c(double d10, int i10) {
        double d11;
        double d12;
        double dM8994h;
        double[] dArr = this.f9620a;
        int length = dArr.length;
        int i11 = 0;
        if (this.f9623d) {
            double d13 = dArr[0];
            if (d10 <= d13) {
                d11 = this.f9621b[0][i10];
                d12 = d10 - d13;
                dM8994h = m8994h(d13, i10);
            } else {
                int i12 = length - 1;
                double d14 = dArr[i12];
                if (d10 >= d14) {
                    d11 = this.f9621b[i12][i10];
                    d12 = d10 - d14;
                    dM8994h = m8994h(d14, i10);
                }
            }
            return d11 + (d12 * dM8994h);
        }
        if (d10 <= dArr[0]) {
            return this.f9621b[0][i10];
        }
        int i13 = length - 1;
        if (d10 >= dArr[i13]) {
            return this.f9621b[i13][i10];
        }
        while (i11 < length - 1) {
            double[] dArr2 = this.f9620a;
            double d15 = dArr2[i11];
            if (d10 == d15) {
                return this.f9621b[i11][i10];
            }
            int i14 = i11 + 1;
            double d16 = dArr2[i14];
            if (d10 < d16) {
                double d17 = (d10 - d15) / (d16 - d15);
                double[][] dArr3 = this.f9621b;
                return (dArr3[i11][i10] * (1.0d - d17)) + (dArr3[i14][i10] * d17);
            }
            i11 = i14;
        }
        return 0.0d;
    }

    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: d */
    public void mo8959d(double d10, double[] dArr) {
        double[] dArr2 = this.f9620a;
        int length = dArr2.length;
        int i10 = 0;
        int length2 = this.f9621b[0].length;
        if (this.f9623d) {
            double d11 = dArr2[0];
            if (d10 <= d11) {
                mo8961f(d11, this.f9624e);
                for (int i11 = 0; i11 < length2; i11++) {
                    dArr[i11] = this.f9621b[0][i11] + ((d10 - this.f9620a[0]) * this.f9624e[i11]);
                }
                return;
            }
            int i12 = length - 1;
            double d12 = dArr2[i12];
            if (d10 >= d12) {
                mo8961f(d12, this.f9624e);
                while (i10 < length2) {
                    dArr[i10] = this.f9621b[i12][i10] + ((d10 - this.f9620a[i12]) * this.f9624e[i10]);
                    i10++;
                }
                return;
            }
        } else {
            if (d10 <= dArr2[0]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    dArr[i13] = this.f9621b[0][i13];
                }
                return;
            }
            int i14 = length - 1;
            if (d10 >= dArr2[i14]) {
                while (i10 < length2) {
                    dArr[i10] = this.f9621b[i14][i10];
                    i10++;
                }
                return;
            }
        }
        int i15 = 0;
        while (i15 < length - 1) {
            if (d10 == this.f9620a[i15]) {
                for (int i16 = 0; i16 < length2; i16++) {
                    dArr[i16] = this.f9621b[i15][i16];
                }
            }
            double[] dArr3 = this.f9620a;
            int i17 = i15 + 1;
            double d13 = dArr3[i17];
            if (d10 < d13) {
                double d14 = dArr3[i15];
                double d15 = (d10 - d14) / (d13 - d14);
                while (i10 < length2) {
                    double[][] dArr4 = this.f9621b;
                    dArr[i10] = (dArr4[i15][i10] * (1.0d - d15)) + (dArr4[i17][i10] * d15);
                    i10++;
                }
                return;
            }
            i15 = i17;
        }
    }

    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: e */
    public void mo8960e(double d10, float[] fArr) {
        double[] dArr = this.f9620a;
        int length = dArr.length;
        int i10 = 0;
        int length2 = this.f9621b[0].length;
        if (this.f9623d) {
            double d11 = dArr[0];
            if (d10 <= d11) {
                mo8961f(d11, this.f9624e);
                for (int i11 = 0; i11 < length2; i11++) {
                    fArr[i11] = (float) (this.f9621b[0][i11] + ((d10 - this.f9620a[0]) * this.f9624e[i11]));
                }
                return;
            }
            int i12 = length - 1;
            double d12 = dArr[i12];
            if (d10 >= d12) {
                mo8961f(d12, this.f9624e);
                while (i10 < length2) {
                    fArr[i10] = (float) (this.f9621b[i12][i10] + ((d10 - this.f9620a[i12]) * this.f9624e[i10]));
                    i10++;
                }
                return;
            }
        } else {
            if (d10 <= dArr[0]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    fArr[i13] = (float) this.f9621b[0][i13];
                }
                return;
            }
            int i14 = length - 1;
            if (d10 >= dArr[i14]) {
                while (i10 < length2) {
                    fArr[i10] = (float) this.f9621b[i14][i10];
                    i10++;
                }
                return;
            }
        }
        int i15 = 0;
        while (i15 < length - 1) {
            if (d10 == this.f9620a[i15]) {
                for (int i16 = 0; i16 < length2; i16++) {
                    fArr[i16] = (float) this.f9621b[i15][i16];
                }
            }
            double[] dArr2 = this.f9620a;
            int i17 = i15 + 1;
            double d13 = dArr2[i17];
            if (d10 < d13) {
                double d14 = dArr2[i15];
                double d15 = (d10 - d14) / (d13 - d14);
                while (i10 < length2) {
                    double[][] dArr3 = this.f9621b;
                    fArr[i10] = (float) ((dArr3[i15][i10] * (1.0d - d15)) + (dArr3[i17][i10] * d15));
                    i10++;
                }
                return;
            }
            i15 = i17;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
      0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: f */
    public void mo8961f(double d10, double[] dArr) {
        double[] dArr2 = this.f9620a;
        int length = dArr2.length;
        int length2 = this.f9621b[0].length;
        double d11 = dArr2[0];
        if (d10 <= d11) {
            d10 = d11;
        } else {
            d11 = dArr2[length - 1];
            if (d10 >= d11) {
                d10 = d11;
            }
        }
        int i10 = 0;
        while (i10 < length - 1) {
            double[] dArr3 = this.f9620a;
            int i11 = i10 + 1;
            double d12 = dArr3[i11];
            if (d10 <= d12) {
                double d13 = d12 - dArr3[i10];
                for (int i12 = 0; i12 < length2; i12++) {
                    double[][] dArr4 = this.f9621b;
                    dArr[i12] = (dArr4[i11][i12] - dArr4[i10][i12]) / d13;
                }
                return;
            }
            i10 = i11;
        }
    }

    @Override // p039c1.AbstractC2085b
    /* JADX INFO: renamed from: g */
    public double[] mo8962g() {
        return this.f9620a;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: h */
    public double m8994h(double d10, int i10) {
        double[] dArr = this.f9620a;
        int length = dArr.length;
        int i11 = 0;
        double d11 = dArr[0];
        if (d10 < d11) {
            d10 = d11;
        } else {
            d11 = dArr[length - 1];
            if (d10 >= d11) {
                d10 = d11;
            }
        }
        while (i11 < length - 1) {
            double[] dArr2 = this.f9620a;
            int i12 = i11 + 1;
            double d12 = dArr2[i12];
            if (d10 <= d12) {
                double d13 = d12 - dArr2[i11];
                double[][] dArr3 = this.f9621b;
                return (dArr3[i12][i10] - dArr3[i11][i10]) / d13;
            }
            i11 = i12;
        }
        return 0.0d;
    }
}
