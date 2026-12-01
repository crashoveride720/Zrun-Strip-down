package mp;

import java.util.Arrays;
import to.C18912h;

/* JADX INFO: renamed from: mp.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C16322p extends AbstractC16305l2<char[]> {

    /* JADX INFO: renamed from: a */
    public char[] f85532a;

    /* JADX INFO: renamed from: b */
    public int f85533b;

    public C16322p(char[] cArr) {
        cArr.getClass();
        this.f85532a = cArr;
        this.f85533b = cArr.length;
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        char[] cArr = this.f85532a;
        if (cArr.length < i10) {
            this.f85532a = Arrays.copyOf(cArr, C18912h.m91892d(i10, cArr.length * 2));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85533b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82380e(char c10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        char[] cArr = this.f85532a;
        int iMo82162d = mo82162d();
        this.f85533b = iMo82162d + 1;
        cArr[iMo82162d] = c10;
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public char[] mo82160a() {
        return Arrays.copyOf(this.f85532a, mo82162d());
    }
}
