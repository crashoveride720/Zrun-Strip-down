package mp;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import p739xn.C20242x;
import to.C18912h;

/* JADX INFO: renamed from: mp.h3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16286h3 extends AbstractC16305l2<C20242x> {

    /* JADX INFO: renamed from: a */
    public int[] f85483a;

    /* JADX INFO: renamed from: b */
    public int f85484b;

    public C16286h3(int[] iArr) {
        iArr.getClass();
        this.f85483a = iArr;
        this.f85484b = C20242x.m95665t(iArr);
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ C20242x mo82160a() {
        return C20242x.m95658e(m82297f());
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        if (C20242x.m95665t(this.f85483a) < i10) {
            int[] iArr = this.f85483a;
            this.f85483a = C20242x.m95660h(Arrays.copyOf(iArr, C18912h.m91892d(i10, C20242x.m95665t(iArr) * 2)));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85484b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82296e(int i10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        int[] iArr = this.f85483a;
        int iMo82162d = mo82162d();
        this.f85484b = iMo82162d + 1;
        C20242x.m95669x(iArr, iMo82162d, i10);
    }

    /* JADX INFO: renamed from: f */
    public int[] m82297f() {
        return C20242x.m95660h(Arrays.copyOf(this.f85483a, mo82162d()));
    }

    public /* synthetic */ C16286h3(int[] iArr, C15509j c15509j) {
        this(iArr);
    }
}
