package mp;

import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import p739xn.C20240v;
import to.C18912h;

/* JADX INFO: renamed from: mp.e3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16271e3 extends AbstractC16305l2<C20240v> {

    /* JADX INFO: renamed from: a */
    public byte[] f85448a;

    /* JADX INFO: renamed from: b */
    public int f85449b;

    public C16271e3(byte[] bArr) {
        bArr.getClass();
        this.f85448a = bArr;
        this.f85449b = C20240v.m95642t(bArr);
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ C20240v mo82160a() {
        return C20240v.m95635e(m82254f());
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        if (C20240v.m95642t(this.f85448a) < i10) {
            byte[] bArr = this.f85448a;
            this.f85448a = C20240v.m95637h(Arrays.copyOf(bArr, C18912h.m91892d(i10, C20240v.m95642t(bArr) * 2)));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85449b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82253e(byte b10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        byte[] bArr = this.f85448a;
        int iMo82162d = mo82162d();
        this.f85449b = iMo82162d + 1;
        C20240v.m95646x(bArr, iMo82162d, b10);
    }

    /* JADX INFO: renamed from: f */
    public byte[] m82254f() {
        return C20240v.m95637h(Arrays.copyOf(this.f85448a, mo82162d()));
    }

    public /* synthetic */ C16271e3(byte[] bArr, C15509j c15509j) {
        this(bArr);
    }
}
