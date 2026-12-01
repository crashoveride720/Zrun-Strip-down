package mp;

import java.util.Arrays;
import to.C18912h;

/* JADX INFO: renamed from: mp.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C16292j extends AbstractC16305l2<byte[]> {

    /* JADX INFO: renamed from: a */
    public byte[] f85494a;

    /* JADX INFO: renamed from: b */
    public int f85495b;

    public C16292j(byte[] bArr) {
        bArr.getClass();
        this.f85494a = bArr;
        this.f85495b = bArr.length;
        mo82161b(10);
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: b */
    public void mo82161b(int i10) {
        byte[] bArr = this.f85494a;
        if (bArr.length < i10) {
            this.f85494a = Arrays.copyOf(bArr, C18912h.m91892d(i10, bArr.length * 2));
        }
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: d */
    public int mo82162d() {
        return this.f85495b;
    }

    /* JADX INFO: renamed from: e */
    public final void m82309e(byte b10) {
        AbstractC16305l2.m82342c(this, 0, 1, null);
        byte[] bArr = this.f85494a;
        int iMo82162d = mo82162d();
        this.f85495b = iMo82162d + 1;
        bArr[iMo82162d] = b10;
    }

    @Override // mp.AbstractC16305l2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public byte[] mo82160a() {
        return Arrays.copyOf(this.f85494a, mo82162d());
    }
}
