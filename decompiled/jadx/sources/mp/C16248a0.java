package mp;

import java.util.Arrays;
import to.C18912h;

/* JADX INFO: renamed from: mp.a0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16248a0 extends AbstractC16305l2<double[]> {

    /* JADX INFO: renamed from: a */
    public double[] f85421a;

    /* JADX INFO: renamed from: b */
    public int f85422b;

    public C16248a0(double[] dArr) {
        dArr.getClass();
        this.f85421a = dArr;
        this.f85422b = dArr.length;
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        double[] dArr = this.f85421a;
        if (dArr.length < i10) {
            this.f85421a = Arrays.copyOf(dArr, C18912h.m91892d(i10, dArr.length * 2));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85422b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82163e(double d10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        double[] dArr = this.f85421a;
        int iMo82162d = mo82162d();
        this.f85422b = iMo82162d + 1;
        dArr[iMo82162d] = d10;
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public double[] mo82160a() {
        return Arrays.copyOf(this.f85421a, mo82162d());
    }
}
