package mp;

import java.util.Arrays;
import to.C18912h;

/* JADX INFO: renamed from: mp.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C16277g extends AbstractC16305l2<boolean[]> {

    /* JADX INFO: renamed from: a */
    public boolean[] f85458a;

    /* JADX INFO: renamed from: b */
    public int f85459b;

    public C16277g(boolean[] zArr) {
        zArr.getClass();
        this.f85458a = zArr;
        this.f85459b = zArr.length;
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        boolean[] zArr = this.f85458a;
        if (zArr.length < i10) {
            this.f85458a = Arrays.copyOf(zArr, C18912h.m91892d(i10, zArr.length * 2));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85459b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82268e(boolean z10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        boolean[] zArr = this.f85458a;
        int iMo82162d = mo82162d();
        this.f85459b = iMo82162d + 1;
        zArr[iMo82162d] = z10;
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean[] mo82160a() {
        return Arrays.copyOf(this.f85458a, mo82162d());
    }
}
