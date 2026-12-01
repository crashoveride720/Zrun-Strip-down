package mp;

import java.util.Arrays;
import to.C18912h;

/* JADX INFO: renamed from: mp.j0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16293j0 extends AbstractC16305l2<float[]> {

    /* JADX INFO: renamed from: a */
    public float[] f85496a;

    /* JADX INFO: renamed from: b */
    public int f85497b;

    public C16293j0(float[] fArr) {
        fArr.getClass();
        this.f85496a = fArr;
        this.f85497b = fArr.length;
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        float[] fArr = this.f85496a;
        if (fArr.length < i10) {
            this.f85496a = Arrays.copyOf(fArr, C18912h.m91892d(i10, fArr.length * 2));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85497b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82311e(float f10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        float[] fArr = this.f85496a;
        int iMo82162d = mo82162d();
        this.f85497b = iMo82162d + 1;
        fArr[iMo82162d] = f10;
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public float[] mo82160a() {
        return Arrays.copyOf(this.f85496a, mo82162d());
    }
}
