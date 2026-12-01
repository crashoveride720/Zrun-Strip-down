package p039c1;

/* JADX INFO: renamed from: c1.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2085b {

    /* JADX INFO: renamed from: c1.b$a */
    public static class a extends AbstractC2085b {

        /* JADX INFO: renamed from: a */
        public double f9579a;

        /* JADX INFO: renamed from: b */
        public double[] f9580b;

        public a(double d10, double[] dArr) {
            this.f9579a = d10;
            this.f9580b = dArr;
        }

        @Override // p039c1.AbstractC2085b
        /* JADX INFO: renamed from: c */
        public double mo8958c(double d10, int i10) {
            return this.f9580b[i10];
        }

        @Override // p039c1.AbstractC2085b
        /* JADX INFO: renamed from: d */
        public void mo8959d(double d10, double[] dArr) {
            double[] dArr2 = this.f9580b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // p039c1.AbstractC2085b
        /* JADX INFO: renamed from: e */
        public void mo8960e(double d10, float[] fArr) {
            int i10 = 0;
            while (true) {
                double[] dArr = this.f9580b;
                if (i10 >= dArr.length) {
                    return;
                }
                fArr[i10] = (float) dArr[i10];
                i10++;
            }
        }

        @Override // p039c1.AbstractC2085b
        /* JADX INFO: renamed from: f */
        public void mo8961f(double d10, double[] dArr) {
            for (int i10 = 0; i10 < this.f9580b.length; i10++) {
                dArr[i10] = 0.0d;
            }
        }

        @Override // p039c1.AbstractC2085b
        /* JADX INFO: renamed from: g */
        public double[] mo8962g() {
            return new double[]{this.f9579a};
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC2085b m8974a(int i10, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i10 = 2;
        }
        if (i10 != 0) {
            return i10 != 2 ? new C2089f(dArr, dArr2) : new a(dArr[0], dArr2[0]);
        }
        return new C2090g(dArr, dArr2);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC2085b m8975b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new C2084a(iArr, dArr, dArr2);
    }

    /* JADX INFO: renamed from: c */
    public abstract double mo8958c(double d10, int i10);

    /* JADX INFO: renamed from: d */
    public abstract void mo8959d(double d10, double[] dArr);

    /* JADX INFO: renamed from: e */
    public abstract void mo8960e(double d10, float[] fArr);

    /* JADX INFO: renamed from: f */
    public abstract void mo8961f(double d10, double[] dArr);

    /* JADX INFO: renamed from: g */
    public abstract double[] mo8962g();
}
