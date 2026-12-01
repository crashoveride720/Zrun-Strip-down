package p781zd;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: zd.g0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21158g0 {

    /* JADX INFO: renamed from: a */
    public final String[] f102807a;

    /* JADX INFO: renamed from: b */
    public final double[] f102808b;

    /* JADX INFO: renamed from: c */
    public final double[] f102809c;

    /* JADX INFO: renamed from: d */
    public final int[] f102810d;

    /* JADX INFO: renamed from: e */
    public int f102811e;

    public /* synthetic */ C21158g0(C21154f0 c21154f0, byte[] bArr) {
        int size = c21154f0.m98865d().size();
        this.f102807a = (String[]) c21154f0.m98864c().toArray(new String[size]);
        this.f102808b = m98867c(c21154f0.m98865d());
        this.f102809c = m98867c(c21154f0.m98866e());
        this.f102810d = new int[size];
        this.f102811e = 0;
    }

    /* JADX INFO: renamed from: c */
    public static final double[] m98867c(List list) {
        int size = list.size();
        double[] dArr = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            dArr[i10] = ((Double) list.get(i10)).doubleValue();
        }
        return dArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m98868a(double d10) {
        this.f102811e++;
        int i10 = 0;
        while (true) {
            double[] dArr = this.f102809c;
            if (i10 >= dArr.length) {
                return;
            }
            double d11 = dArr[i10];
            if (d11 <= d10 && d10 < this.f102808b[i10]) {
                int[] iArr = this.f102810d;
                iArr[i10] = iArr[i10] + 1;
            }
            if (d10 < d11) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final List m98869b() {
        String[] strArr = this.f102807a;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str = strArr[i10];
            double[] dArr = this.f102809c;
            double[] dArr2 = this.f102808b;
            int[] iArr = this.f102810d;
            double d10 = dArr[i10];
            double d11 = dArr2[i10];
            int i11 = iArr[i10];
            arrayList.add(new C21150e0(str, d10, d11, ((double) i11) / ((double) this.f102811e), i11));
        }
        return arrayList;
    }
}
