package mp;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import p739xn.C20244z;
import to.C18912h;

/* JADX INFO: renamed from: mp.k3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16301k3 extends AbstractC16305l2<C20244z> {

    /* JADX INFO: renamed from: a */
    public long[] f85506a;

    /* JADX INFO: renamed from: b */
    public int f85507b;

    public C16301k3(long[] jArr) {
        jArr.getClass();
        this.f85506a = jArr;
        this.f85507b = C20244z.m95688t(jArr);
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ C20244z mo82160a() {
        return C20244z.m95681e(m82337f());
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        if (C20244z.m95688t(this.f85506a) < i10) {
            long[] jArr = this.f85506a;
            this.f85506a = C20244z.m95683h(Arrays.copyOf(jArr, C18912h.m91892d(i10, C20244z.m95688t(jArr) * 2)));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85507b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82336e(long j10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        long[] jArr = this.f85506a;
        int iMo82162d = mo82162d();
        this.f85507b = iMo82162d + 1;
        C20244z.m95692x(jArr, iMo82162d, j10);
    }

    /* JADX INFO: renamed from: f */
    public long[] m82337f() {
        return C20244z.m95683h(Arrays.copyOf(this.f85506a, mo82162d()));
    }

    public /* synthetic */ C16301k3(long[] jArr, C15509j c15509j) {
        this(jArr);
    }
}
