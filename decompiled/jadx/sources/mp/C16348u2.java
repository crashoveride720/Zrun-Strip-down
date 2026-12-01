package mp;

import java.util.Arrays;
import to.C18912h;

/* JADX INFO: renamed from: mp.u2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16348u2 extends AbstractC16305l2<short[]> {

    /* JADX INFO: renamed from: a */
    public short[] f85573a;

    /* JADX INFO: renamed from: b */
    public int f85574b;

    public C16348u2(short[] sArr) {
        sArr.getClass();
        this.f85573a = sArr;
        this.f85574b = sArr.length;
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        short[] sArr = this.f85573a;
        if (sArr.length < i10) {
            this.f85573a = Arrays.copyOf(sArr, C18912h.m91892d(i10, sArr.length * 2));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85574b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82429e(short s10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        short[] sArr = this.f85573a;
        int iMo82162d = mo82162d();
        this.f85574b = iMo82162d + 1;
        sArr[iMo82162d] = s10;
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public short[] mo82160a() {
        return Arrays.copyOf(this.f85573a, mo82162d());
    }
}
