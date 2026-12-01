package p732xg;

import java.util.Arrays;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p490n6.C16412h0;
import p614rp.C18246q0;

/* JADX INFO: renamed from: xg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C20164a implements Cloneable {

    /* JADX INFO: renamed from: a */
    public int[] f99800a;

    /* JADX INFO: renamed from: b */
    public int f99801b;

    public C20164a() {
        this.f99801b = 0;
        this.f99800a = new int[1];
    }

    /* JADX INFO: renamed from: o */
    public static int[] m95394o(int i10) {
        return new int[(i10 + 31) / 32];
    }

    /* JADX INFO: renamed from: a */
    public void m95395a(boolean z10) {
        m95400g(this.f99801b + 1);
        if (z10) {
            int[] iArr = this.f99800a;
            int i10 = this.f99801b;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.f99801b++;
    }

    /* JADX INFO: renamed from: b */
    public void m95396b(C20164a c20164a) {
        int i10 = c20164a.f99801b;
        m95400g(this.f99801b + i10);
        for (int i11 = 0; i11 < i10; i11++) {
            m95395a(c20164a.m95401h(i11));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m95397c(int i10, int i11) {
        if (i11 < 0 || i11 > 32) {
            C16412h0.m82600a("Num bits must be between 0 and 32");
            return;
        }
        m95400g(this.f99801b + i11);
        while (i11 > 0) {
            boolean z10 = true;
            if (((i10 >> (i11 - 1)) & 1) != 1) {
                z10 = false;
            }
            m95395a(z10);
            i11--;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m95398d() {
        int length = this.f99800a.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f99800a[i10] = 0;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20164a)) {
            return false;
        }
        C20164a c20164a = (C20164a) obj;
        return this.f99801b == c20164a.f99801b && Arrays.equals(this.f99800a, c20164a.f99800a);
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C20164a clone() {
        return new C20164a((int[]) this.f99800a.clone(), this.f99801b);
    }

    /* JADX INFO: renamed from: g */
    public final void m95400g(int i10) {
        if (i10 > (this.f99800a.length << 5)) {
            int[] iArrM95394o = m95394o(i10);
            int[] iArr = this.f99800a;
            System.arraycopy(iArr, 0, iArrM95394o, 0, iArr.length);
            this.f99800a = iArrM95394o;
        }
    }

    /* JADX INFO: renamed from: h */
    public boolean m95401h(int i10) {
        return ((1 << (i10 & 31)) & this.f99800a[i10 / 32]) != 0;
    }

    public int hashCode() {
        return (this.f99801b * 31) + Arrays.hashCode(this.f99800a);
    }

    /* JADX INFO: renamed from: i */
    public int[] m95402i() {
        return this.f99800a;
    }

    /* JADX INFO: renamed from: j */
    public int m95403j(int i10) {
        int i11 = this.f99801b;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (-(1 << (i10 & 31))) & this.f99800a[i12];
        while (i13 == 0) {
            i12++;
            int[] iArr = this.f99800a;
            if (i12 == iArr.length) {
                return this.f99801b;
            }
            i13 = iArr[i12];
        }
        return Math.min((i12 << 5) + Integer.numberOfTrailingZeros(i13), this.f99801b);
    }

    /* JADX INFO: renamed from: k */
    public int m95404k(int i10) {
        int i11 = this.f99801b;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (-(1 << (i10 & 31))) & (~this.f99800a[i12]);
        while (i13 == 0) {
            i12++;
            int[] iArr = this.f99800a;
            if (i12 == iArr.length) {
                return this.f99801b;
            }
            i13 = ~iArr[i12];
        }
        return Math.min((i12 << 5) + Integer.numberOfTrailingZeros(i13), this.f99801b);
    }

    /* JADX INFO: renamed from: l */
    public int m95405l() {
        return this.f99801b;
    }

    /* JADX INFO: renamed from: m */
    public int m95406m() {
        return (this.f99801b + 7) / 8;
    }

    /* JADX INFO: renamed from: n */
    public boolean m95407n(int i10, int i11, boolean z10) {
        if (i11 < i10 || i10 < 0 || i11 > this.f99801b) {
            C18246q0.m88765a();
            return false;
        }
        if (i11 == i10) {
            return true;
        }
        int i12 = i11 - 1;
        int i13 = i10 / 32;
        int i14 = i12 / 32;
        int i15 = i13;
        while (i15 <= i14) {
            int i16 = (2 << (i15 >= i14 ? 31 & i12 : 31)) - (1 << (i15 > i13 ? 0 : i10 & 31));
            int i17 = this.f99800a[i15] & i16;
            if (!z10) {
                i16 = 0;
            }
            if (i17 != i16) {
                return false;
            }
            i15++;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m95408p() {
        int[] iArr = new int[this.f99800a.length];
        int i10 = (this.f99801b - 1) / 32;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            long j10 = this.f99800a[i12];
            long j11 = ((j10 & 1431655765) << 1) | ((j10 >> 1) & 1431655765);
            long j12 = ((j11 & 858993459) << 2) | ((j11 >> 2) & 858993459);
            long j13 = ((j12 & 252645135) << 4) | ((j12 >> 4) & 252645135);
            long j14 = ((j13 & 16711935) << 8) | ((j13 >> 8) & 16711935);
            iArr[i10 - i12] = (int) (((j14 & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((j14 >> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX));
        }
        int i13 = this.f99801b;
        int i14 = i11 << 5;
        if (i13 != i14) {
            int i15 = i14 - i13;
            int i16 = iArr[0] >>> i15;
            for (int i17 = 1; i17 < i11; i17++) {
                int i18 = iArr[i17];
                iArr[i17 - 1] = i16 | (i18 << (32 - i15));
                i16 = i18 >>> i15;
            }
            iArr[i10] = i16;
        }
        this.f99800a = iArr;
    }

    /* JADX INFO: renamed from: q */
    public void m95409q(int i10) {
        int[] iArr = this.f99800a;
        int i11 = i10 / 32;
        iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
    }

    /* JADX INFO: renamed from: r */
    public void m95410r(int i10, int i11) {
        this.f99800a[i10 / 32] = i11;
    }

    /* JADX INFO: renamed from: s */
    public void m95411s(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < 8; i15++) {
                if (m95401h(i10)) {
                    i14 |= 1 << (7 - i15);
                }
                i10++;
            }
            bArr[i11 + i13] = (byte) i14;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m95412t(C20164a c20164a) {
        if (this.f99801b != c20164a.f99801b) {
            C16412h0.m82600a("Sizes don't match");
            return;
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f99800a;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = iArr[i10] ^ c20164a.f99800a[i10];
            i10++;
        }
    }

    public String toString() {
        int i10 = this.f99801b;
        StringBuilder sb2 = new StringBuilder(i10 + (i10 / 8) + 1);
        for (int i11 = 0; i11 < this.f99801b; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(m95401h(i11) ? 'X' : '.');
        }
        return sb2.toString();
    }

    public C20164a(int i10) {
        this.f99801b = i10;
        this.f99800a = m95394o(i10);
    }

    public C20164a(int[] iArr, int i10) {
        this.f99800a = iArr;
        this.f99801b = i10;
    }
}
