package p039c1;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: renamed from: c1.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2088e {

    /* JADX INFO: renamed from: a */
    public AbstractC2085b f9591a;

    /* JADX INFO: renamed from: b */
    public b f9592b;

    /* JADX INFO: renamed from: c */
    public String f9593c;

    /* JADX INFO: renamed from: d */
    public int f9594d = 0;

    /* JADX INFO: renamed from: e */
    public String f9595e = null;

    /* JADX INFO: renamed from: f */
    public int f9596f = 0;

    /* JADX INFO: renamed from: g */
    public ArrayList<c> f9597g = new ArrayList<>();

    /* JADX INFO: renamed from: c1.e$a */
    public class a implements Comparator<c> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            return Integer.compare(cVar.f9615a, cVar2.f9615a);
        }
    }

    /* JADX INFO: renamed from: c1.e$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final int f9599a;

        /* JADX INFO: renamed from: b */
        public C2091h f9600b;

        /* JADX INFO: renamed from: c */
        public final int f9601c;

        /* JADX INFO: renamed from: d */
        public final int f9602d;

        /* JADX INFO: renamed from: e */
        public final int f9603e;

        /* JADX INFO: renamed from: f */
        public float[] f9604f;

        /* JADX INFO: renamed from: g */
        public double[] f9605g;

        /* JADX INFO: renamed from: h */
        public float[] f9606h;

        /* JADX INFO: renamed from: i */
        public float[] f9607i;

        /* JADX INFO: renamed from: j */
        public float[] f9608j;

        /* JADX INFO: renamed from: k */
        public float[] f9609k;

        /* JADX INFO: renamed from: l */
        public int f9610l;

        /* JADX INFO: renamed from: m */
        public AbstractC2085b f9611m;

        /* JADX INFO: renamed from: n */
        public double[] f9612n;

        /* JADX INFO: renamed from: o */
        public double[] f9613o;

        /* JADX INFO: renamed from: p */
        public float f9614p;

        public b(int i10, String str, int i11, int i12) {
            C2091h c2091h = new C2091h();
            this.f9600b = c2091h;
            this.f9601c = 0;
            this.f9602d = 1;
            this.f9603e = 2;
            this.f9610l = i10;
            this.f9599a = i11;
            c2091h.m9004e(i10, str);
            this.f9604f = new float[i12];
            this.f9605g = new double[i12];
            this.f9606h = new float[i12];
            this.f9607i = new float[i12];
            this.f9608j = new float[i12];
            this.f9609k = new float[i12];
        }

        /* JADX INFO: renamed from: a */
        public double m8991a(float f10) {
            AbstractC2085b abstractC2085b = this.f9611m;
            double[] dArr = this.f9612n;
            if (abstractC2085b != null) {
                abstractC2085b.mo8959d(f10, dArr);
            } else {
                dArr[0] = this.f9607i[0];
                dArr[1] = this.f9608j[0];
                dArr[2] = this.f9604f[0];
            }
            double[] dArr2 = this.f9612n;
            return dArr2[0] + (this.f9600b.m9002c(f10, dArr2[1]) * this.f9612n[2]);
        }

        /* JADX INFO: renamed from: b */
        public void m8992b(int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f9605g[i10] = ((double) i11) / 100.0d;
            this.f9606h[i10] = f10;
            this.f9607i[i10] = f11;
            this.f9608j[i10] = f12;
            this.f9604f[i10] = f13;
        }

        /* JADX INFO: renamed from: c */
        public void m8993c(float f10) {
            this.f9614p = f10;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f9605g.length, 3);
            float[] fArr = this.f9604f;
            this.f9612n = new double[fArr.length + 2];
            this.f9613o = new double[fArr.length + 2];
            if (this.f9605g[0] > 0.0d) {
                this.f9600b.m9000a(0.0d, this.f9606h[0]);
            }
            double[] dArr2 = this.f9605g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f9600b.m9000a(1.0d, this.f9606h[length]);
            }
            for (int i10 = 0; i10 < dArr.length; i10++) {
                double[] dArr3 = dArr[i10];
                dArr3[0] = this.f9607i[i10];
                dArr3[1] = this.f9608j[i10];
                dArr3[2] = this.f9604f[i10];
                this.f9600b.m9000a(this.f9605g[i10], this.f9606h[i10]);
            }
            this.f9600b.m9003d();
            double[] dArr4 = this.f9605g;
            if (dArr4.length > 1) {
                this.f9611m = AbstractC2085b.m8974a(0, dArr4, dArr);
            } else {
                this.f9611m = null;
            }
        }
    }

    /* JADX INFO: renamed from: c1.e$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public int f9615a;

        /* JADX INFO: renamed from: b */
        public float f9616b;

        /* JADX INFO: renamed from: c */
        public float f9617c;

        /* JADX INFO: renamed from: d */
        public float f9618d;

        /* JADX INFO: renamed from: e */
        public float f9619e;

        public c(int i10, float f10, float f11, float f12, float f13) {
            this.f9615a = i10;
            this.f9616b = f13;
            this.f9617c = f11;
            this.f9618d = f10;
            this.f9619e = f12;
        }
    }

    /* JADX INFO: renamed from: a */
    public float m8983a(float f10) {
        return (float) this.f9592b.m8991a(f10);
    }

    /* JADX INFO: renamed from: b */
    public void mo8984b(Object obj) {
    }

    /* JADX INFO: renamed from: c */
    public void m8985c(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13) {
        this.f9597g.add(new c(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.f9596f = i12;
        }
        this.f9594d = i11;
        this.f9595e = str;
    }

    /* JADX INFO: renamed from: d */
    public void m8986d(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13, Object obj) {
        this.f9597g.add(new c(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.f9596f = i12;
        }
        this.f9594d = i11;
        mo8984b(obj);
        this.f9595e = str;
    }

    /* JADX INFO: renamed from: e */
    public void m8987e(String str) {
        this.f9593c = str;
    }

    /* JADX INFO: renamed from: f */
    public void m8988f(float f10) {
        int size = this.f9597g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f9597g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f9592b = new b(this.f9594d, this.f9595e, this.f9596f, size);
        int i10 = 0;
        for (c cVar : this.f9597g) {
            float f11 = cVar.f9618d;
            dArr[i10] = ((double) f11) * 0.01d;
            double[] dArr3 = dArr2[i10];
            float f12 = cVar.f9616b;
            dArr3[0] = f12;
            float f13 = cVar.f9617c;
            dArr3[1] = f13;
            float f14 = cVar.f9619e;
            dArr3[2] = f14;
            this.f9592b.m8992b(i10, cVar.f9615a, f11, f13, f14, f12);
            i10++;
        }
        this.f9592b.m8993c(f10);
        this.f9591a = AbstractC2085b.m8974a(0, dArr, dArr2);
    }

    /* JADX INFO: renamed from: g */
    public boolean m8989g() {
        return this.f9596f == 1;
    }

    public String toString() {
        String str = this.f9593c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (c cVar : this.f9597g) {
            str = str + "[" + cVar.f9615a + " , " + decimalFormat.format(cVar.f9616b) + "] ";
        }
        return str;
    }
}
