package p368hc;

import java.util.Arrays;
import p456ld.C15678a;

/* JADX INFO: renamed from: hc.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C14235u {

    /* JADX INFO: renamed from: a */
    public final int f78674a;

    /* JADX INFO: renamed from: b */
    public boolean f78675b;

    /* JADX INFO: renamed from: c */
    public boolean f78676c;

    /* JADX INFO: renamed from: d */
    public byte[] f78677d;

    /* JADX INFO: renamed from: e */
    public int f78678e;

    public C14235u(int i10, int i11) {
        this.f78674a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f78677d = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m74856a(byte[] bArr, int i10, int i11) {
        if (this.f78675b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f78677d;
            int length = bArr2.length;
            int i13 = this.f78678e;
            if (length < i13 + i12) {
                this.f78677d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f78677d, this.f78678e, i12);
            this.f78678e += i12;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m74857b(int i10) {
        if (!this.f78675b) {
            return false;
        }
        this.f78678e -= i10;
        this.f78675b = false;
        this.f78676c = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m74858c() {
        return this.f78676c;
    }

    /* JADX INFO: renamed from: d */
    public void m74859d() {
        this.f78675b = false;
        this.f78676c = false;
    }

    /* JADX INFO: renamed from: e */
    public void m74860e(int i10) {
        C15678a.m80394f(!this.f78675b);
        boolean z10 = i10 == this.f78674a;
        this.f78675b = z10;
        if (z10) {
            this.f78678e = 3;
            this.f78676c = false;
        }
    }
}
