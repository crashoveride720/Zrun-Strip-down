package mp;

import java.util.Arrays;
import to.C18912h;

/* JADX INFO: renamed from: mp.f1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16274f1 extends AbstractC16305l2<long[]> {

    /* JADX INFO: renamed from: a */
    public long[] f85454a;

    /* JADX INFO: renamed from: b */
    public int f85455b;

    public C16274f1(long[] jArr) {
        jArr.getClass();
        this.f85454a = jArr;
        this.f85455b = jArr.length;
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        long[] jArr = this.f85454a;
        if (jArr.length < i10) {
            this.f85454a = Arrays.copyOf(jArr, C18912h.m91892d(i10, jArr.length * 2));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85455b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82261e(long j10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        long[] jArr = this.f85454a;
        int iMo82162d = mo82162d();
        this.f85455b = iMo82162d + 1;
        jArr[iMo82162d] = j10;
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public long[] mo82160a() {
        return Arrays.copyOf(this.f85454a, mo82162d());
    }
}
