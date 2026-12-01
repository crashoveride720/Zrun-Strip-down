package mp;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import p739xn.C20217c0;
import to.C18912h;

/* JADX INFO: renamed from: mp.n3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16316n3 extends AbstractC16305l2<C20217c0> {

    /* JADX INFO: renamed from: a */
    public short[] f85525a;

    /* JADX INFO: renamed from: b */
    public int f85526b;

    public C16316n3(short[] sArr) {
        sArr.getClass();
        this.f85525a = sArr;
        this.f85526b = C20217c0.m95587t(sArr);
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ C20217c0 mo82160a() {
        return C20217c0.m95580e(m82363f());
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        if (C20217c0.m95587t(this.f85525a) < i10) {
            short[] sArr = this.f85525a;
            this.f85525a = C20217c0.m95582h(Arrays.copyOf(sArr, C18912h.m91892d(i10, C20217c0.m95587t(sArr) * 2)));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85526b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82362e(short s10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        short[] sArr = this.f85525a;
        int iMo82162d = mo82162d();
        this.f85526b = iMo82162d + 1;
        C20217c0.m95591x(sArr, iMo82162d, s10);
    }

    /* JADX INFO: renamed from: f */
    public short[] m82363f() {
        return C20217c0.m95582h(Arrays.copyOf(this.f85525a, mo82162d()));
    }

    public /* synthetic */ C16316n3(short[] sArr, C15509j c15509j) {
        this(sArr);
    }
}
