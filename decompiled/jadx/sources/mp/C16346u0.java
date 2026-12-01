package mp;

import java.util.Arrays;
import to.C18912h;

/* JADX INFO: renamed from: mp.u0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16346u0 extends AbstractC16305l2<int[]> {

    /* JADX INFO: renamed from: a */
    public int[] f85569a;

    /* JADX INFO: renamed from: b */
    public int f85570b;

    public C16346u0(int[] iArr) {
        iArr.getClass();
        this.f85569a = iArr;
        this.f85570b = iArr.length;
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        int[] iArr = this.f85569a;
        if (iArr.length < i10) {
            this.f85569a = Arrays.copyOf(iArr, C18912h.m91892d(i10, iArr.length * 2));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85570b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82427e(int i10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        int[] iArr = this.f85569a;
        int iMo82162d = mo82162d();
        this.f85570b = iMo82162d + 1;
        iArr[iMo82162d] = i10;
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int[] mo82160a() {
        return Arrays.copyOf(this.f85569a, mo82162d());
    }
}
