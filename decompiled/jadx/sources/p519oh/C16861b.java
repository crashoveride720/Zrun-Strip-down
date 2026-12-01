package p519oh;

/* JADX INFO: renamed from: oh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C16861b {

    /* JADX INFO: renamed from: a */
    public final byte[] f87266a;

    /* JADX INFO: renamed from: b */
    public int f87267b = 0;

    public C16861b(int i10) {
        this.f87266a = new byte[i10];
    }

    /* JADX INFO: renamed from: a */
    public void m84223a(boolean z10, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = this.f87267b;
            this.f87267b = i12 + 1;
            m84225c(i12, z10);
        }
    }

    /* JADX INFO: renamed from: b */
    public byte[] m84224b(int i10) {
        int length = this.f87266a.length * i10;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            bArr[i11] = this.f87266a[i11 / i10];
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public final void m84225c(int i10, boolean z10) {
        this.f87266a[i10] = z10 ? (byte) 1 : (byte) 0;
    }
}
