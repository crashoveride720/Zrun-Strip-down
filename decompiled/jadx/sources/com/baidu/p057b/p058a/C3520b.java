package com.baidu.p057b.p058a;

import java.io.ObjectStreamField;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.b.a.b */
/* JADX INFO: loaded from: classes.dex */
public class C3520b implements Serializable, Cloneable {

    /* JADX INFO: renamed from: a */
    static final /* synthetic */ boolean f16266a = true;

    /* JADX INFO: renamed from: b */
    private static final ObjectStreamField[] f16267b = {new ObjectStreamField("bits", long[].class)};

    /* JADX INFO: renamed from: c */
    private long[] f16268c;

    /* JADX INFO: renamed from: d */
    private transient int f16269d;

    /* JADX INFO: renamed from: e */
    private transient boolean f16270e;

    public C3520b(int i10) {
        this.f16269d = 0;
        this.f16270e = false;
        if (i10 >= 0) {
            m15248g(i10);
            this.f16270e = true;
        } else {
            throw new NegativeArraySizeException("nbits < 0: " + i10);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m15243d() {
        int i10;
        int i11;
        boolean z10 = f16266a;
        if (!z10 && (i11 = this.f16269d) != 0 && this.f16268c[i11 - 1] == 0) {
            C3531m.m15300a();
            return;
        }
        if (!z10 && ((i10 = this.f16269d) < 0 || i10 > this.f16268c.length)) {
            C3531m.m15300a();
            return;
        }
        if (z10) {
            return;
        }
        int i12 = this.f16269d;
        long[] jArr = this.f16268c;
        if (i12 == jArr.length || jArr[i12] == 0) {
            return;
        }
        C3531m.m15300a();
    }

    /* JADX INFO: renamed from: f */
    private void m15247f() {
        int i10 = this.f16269d;
        long[] jArr = this.f16268c;
        if (i10 != jArr.length) {
            this.f16268c = Arrays.copyOf(jArr, i10);
            m15243d();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m15248g(int i10) {
        this.f16268c = new long[m15246f(i10 - 1) + 1];
    }

    /* JADX INFO: renamed from: h */
    private void m15249h(int i10) {
        long[] jArr = this.f16268c;
        if (jArr.length < i10) {
            this.f16268c = Arrays.copyOf(this.f16268c, Math.max(jArr.length * 2, i10));
            this.f16270e = false;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m15250i(int i10) {
        int i11 = i10 + 1;
        if (this.f16269d < i11) {
            m15249h(i11);
            this.f16269d = i11;
        }
    }

    /* JADX INFO: renamed from: a */
    public byte[] m15256a() {
        long[] jArr;
        int i10 = this.f16269d;
        int i11 = 0;
        if (i10 == 0) {
            return new byte[0];
        }
        int i12 = i10 - 1;
        int i13 = i12 * 8;
        for (long j10 = this.f16268c[i12]; j10 != 0; j10 >>>= 8) {
            i13++;
        }
        byte[] bArr = new byte[i13];
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        while (true) {
            jArr = this.f16268c;
            if (i11 >= i12) {
                break;
            }
            byteBufferOrder.putLong(jArr[i11]);
            i11++;
        }
        for (long j11 = jArr[i12]; j11 != 0; j11 >>>= 8) {
            byteBufferOrder.put((byte) (255 & j11));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public void m15259b(int i10, int i11) {
        int iM15246f;
        long[] jArr;
        m15244d(i10, i11);
        if (i10 != i11 && (iM15246f = m15246f(i10)) < this.f16269d) {
            int iM15246f2 = m15246f(i11 - 1);
            if (iM15246f2 >= this.f16269d) {
                i11 = m15257b();
                iM15246f2 = this.f16269d - 1;
            }
            long j10 = (-1) << i10;
            long j11 = (-1) >>> (-i11);
            long[] jArr2 = this.f16268c;
            if (iM15246f == iM15246f2) {
                jArr2[iM15246f] = (~(j11 & j10)) & jArr2[iM15246f];
            } else {
                jArr2[iM15246f] = (~j10) & jArr2[iM15246f];
                while (true) {
                    iM15246f++;
                    jArr = this.f16268c;
                    if (iM15246f >= iM15246f2) {
                        break;
                    } else {
                        jArr[iM15246f] = 0;
                    }
                }
                jArr[iM15246f2] = (~j11) & jArr[iM15246f2];
            }
            m15245e();
            m15243d();
        }
    }

    /* JADX INFO: renamed from: c */
    public C3520b m15262c(int i10, int i11) {
        long[] jArr;
        long j10;
        int i12 = i11;
        m15244d(i10, i11);
        m15243d();
        int iM15257b = m15257b();
        int i13 = 0;
        if (iM15257b <= i10 || i10 == i12) {
            return new C3520b(0);
        }
        if (i12 > iM15257b) {
            i12 = iM15257b;
        }
        int i14 = i12 - i10;
        C3520b c3520b = new C3520b(i14);
        int iM15246f = m15246f(i14 - 1);
        int i15 = iM15246f + 1;
        int iM15246f2 = m15246f(i10);
        int i16 = i10 & 63;
        boolean z10 = i16 == 0;
        while (true) {
            jArr = c3520b.f16268c;
            if (i13 >= iM15246f) {
                break;
            }
            long[] jArr2 = this.f16268c;
            jArr[i13] = z10 ? jArr2[iM15246f2] : (jArr2[iM15246f2] >>> i10) | (jArr2[iM15246f2 + 1] << (-i10));
            i13++;
            iM15246f2++;
        }
        long j11 = (-1) >>> (-i12);
        int i17 = (i12 - 1) & 63;
        long[] jArr3 = this.f16268c;
        if (i17 < i16) {
            j10 = ((j11 & jArr3[iM15246f2 + 1]) << (-i10)) | (jArr3[iM15246f2] >>> i10);
        } else {
            j10 = (jArr3[iM15246f2] & j11) >>> i10;
        }
        jArr[iM15246f] = j10;
        c3520b.f16269d = i15;
        c3520b.m15245e();
        c3520b.m15243d();
        return c3520b;
    }

    public Object clone() {
        if (!this.f16270e) {
            m15247f();
        }
        try {
            C3520b c3520b = (C3520b) super.clone();
            c3520b.f16268c = (long[]) this.f16268c.clone();
            c3520b.m15243d();
            return c3520b;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    /* JADX INFO: renamed from: e */
    public int m15267e(int i10) {
        if (i10 < 0) {
            C3532n.m15301a("fromIndex < 0: ", i10);
            return 0;
        }
        m15243d();
        int iM15246f = m15246f(i10);
        if (iM15246f >= this.f16269d) {
            return i10;
        }
        long j10 = (~this.f16268c[iM15246f]) & ((-1) << i10);
        while (j10 == 0) {
            iM15246f++;
            int i11 = this.f16269d;
            if (iM15246f == i11) {
                return i11 * 64;
            }
            j10 = ~this.f16268c[iM15246f];
        }
        return (iM15246f * 64) + Long.numberOfTrailingZeros(j10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3520b)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C3520b c3520b = (C3520b) obj;
        m15243d();
        c3520b.m15243d();
        if (this.f16269d != c3520b.f16269d) {
            return false;
        }
        for (int i10 = 0; i10 < this.f16269d; i10++) {
            if (this.f16268c[i10] != c3520b.f16268c[i10]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i10 = this.f16269d;
        long j10 = 1234;
        while (true) {
            int i11 = i10 - 1;
            if (i11 < 0) {
                return (int) ((j10 >> 32) ^ j10);
            }
            j10 ^= this.f16268c[i11] * ((long) i10);
            i10 = i11;
        }
    }

    public String toString() {
        m15243d();
        int i10 = this.f16269d;
        StringBuilder sb2 = new StringBuilder(((i10 > 128 ? m15261c() : i10 * 64) * 6) + 2);
        sb2.append('{');
        int iM15265d = m15265d(0);
        if (iM15265d != -1) {
            sb2.append(iM15265d);
            int i11 = iM15265d + 1;
            while (true) {
                int iM15265d2 = m15265d(i11);
                if (iM15265d2 < 0) {
                    break;
                }
                int iM15267e = m15267e(iM15265d2);
                while (true) {
                    sb2.append(", ");
                    sb2.append(iM15265d2);
                    int i12 = iM15265d2 + 1;
                    if (i12 >= iM15267e) {
                        break;
                    }
                    iM15265d2 = i12;
                }
                i11 = iM15265d2 + 2;
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    private static int m15246f(int i10) {
        return i10 >> 6;
    }

    public C3520b() {
        this.f16269d = 0;
        this.f16270e = false;
        m15248g(64);
        this.f16270e = false;
    }

    private C3520b(long[] jArr) {
        this.f16269d = 0;
        this.f16270e = false;
        this.f16268c = jArr;
        this.f16269d = jArr.length;
        m15243d();
    }

    /* JADX INFO: renamed from: e */
    private void m15245e() {
        int i10 = this.f16269d - 1;
        while (i10 >= 0 && this.f16268c[i10] == 0) {
            i10--;
        }
        this.f16269d = i10 + 1;
    }

    /* JADX INFO: renamed from: d */
    public int m15265d(int i10) {
        if (i10 < 0) {
            C3532n.m15301a("fromIndex < 0: ", i10);
            return 0;
        }
        m15243d();
        int iM15246f = m15246f(i10);
        if (iM15246f >= this.f16269d) {
            return -1;
        }
        long j10 = this.f16268c[iM15246f] & ((-1) << i10);
        while (j10 == 0) {
            iM15246f++;
            if (iM15246f == this.f16269d) {
                return -1;
            }
            j10 = this.f16268c[iM15246f];
        }
        return (iM15246f * 64) + Long.numberOfTrailingZeros(j10);
    }

    /* JADX INFO: renamed from: d */
    private static void m15244d(int i10, int i11) {
        if (i10 < 0) {
            C3532n.m15301a("fromIndex < 0: ", i10);
        } else if (i11 < 0) {
            C3532n.m15301a("toIndex < 0: ", i11);
        } else {
            if (i10 <= i11) {
                return;
            }
            C3530l.m15299a("fromIndex: ", i10, " > toIndex: ", i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m15266d(C3520b c3520b) {
        for (int iMin = Math.min(this.f16269d, c3520b.f16269d) - 1; iMin >= 0; iMin--) {
            long[] jArr = this.f16268c;
            jArr[iMin] = jArr[iMin] & (~c3520b.f16268c[iMin]);
        }
        m15245e();
        m15243d();
    }

    /* JADX INFO: renamed from: a */
    public void m15251a(int i10) {
        if (i10 < 0) {
            C3532n.m15301a("bitIndex < 0: ", i10);
            return;
        }
        int iM15246f = m15246f(i10);
        m15250i(iM15246f);
        long[] jArr = this.f16268c;
        jArr[iM15246f] = jArr[iM15246f] | (1 << i10);
        m15243d();
    }

    /* JADX INFO: renamed from: a */
    public void m15252a(int i10, int i11) {
        long[] jArr;
        m15244d(i10, i11);
        if (i10 == i11) {
            return;
        }
        int iM15246f = m15246f(i10);
        int iM15246f2 = m15246f(i11 - 1);
        m15250i(iM15246f2);
        long j10 = (-1) << i10;
        long j11 = (-1) >>> (-i11);
        long[] jArr2 = this.f16268c;
        if (iM15246f == iM15246f2) {
            jArr2[iM15246f] = (j11 & j10) | jArr2[iM15246f];
        } else {
            jArr2[iM15246f] = j10 | jArr2[iM15246f];
            while (true) {
                iM15246f++;
                jArr = this.f16268c;
                if (iM15246f >= iM15246f2) {
                    break;
                } else {
                    jArr[iM15246f] = -1;
                }
            }
            jArr[iM15246f2] = j11 | jArr[iM15246f2];
        }
        m15243d();
    }

    /* JADX INFO: renamed from: a */
    public void m15253a(int i10, int i11, boolean z10) {
        if (z10) {
            m15252a(i10, i11);
        } else {
            m15259b(i10, i11);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15254a(int i10, boolean z10) {
        if (z10) {
            m15251a(i10);
        } else {
            m15258b(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m15255a(C3520b c3520b) {
        if (this == c3520b) {
            return;
        }
        while (true) {
            int i10 = this.f16269d;
            if (i10 <= c3520b.f16269d) {
                break;
            }
            long[] jArr = this.f16268c;
            int i11 = i10 - 1;
            this.f16269d = i11;
            jArr[i11] = 0;
        }
        for (int i12 = 0; i12 < this.f16269d; i12++) {
            long[] jArr2 = this.f16268c;
            jArr2[i12] = jArr2[i12] & c3520b.f16268c[i12];
        }
        m15245e();
        m15243d();
    }

    /* JADX INFO: renamed from: a */
    public static C3520b m15242a(long[] jArr) {
        int length = jArr.length;
        while (length > 0 && jArr[length - 1] == 0) {
            length--;
        }
        return new C3520b(Arrays.copyOf(jArr, length));
    }

    /* JADX INFO: renamed from: b */
    public void m15258b(int i10) {
        if (i10 < 0) {
            C3532n.m15301a("bitIndex < 0: ", i10);
            return;
        }
        int iM15246f = m15246f(i10);
        if (iM15246f >= this.f16269d) {
            return;
        }
        long[] jArr = this.f16268c;
        jArr[iM15246f] = jArr[iM15246f] & (~(1 << i10));
        m15245e();
        m15243d();
    }

    /* JADX INFO: renamed from: b */
    public int m15257b() {
        int i10 = this.f16269d;
        if (i10 == 0) {
            return 0;
        }
        int i11 = i10 - 1;
        return (i11 * 64) + (64 - Long.numberOfLeadingZeros(this.f16268c[i11]));
    }

    /* JADX INFO: renamed from: b */
    public void m15260b(C3520b c3520b) {
        if (this == c3520b) {
            return;
        }
        int iMin = Math.min(this.f16269d, c3520b.f16269d);
        int i10 = this.f16269d;
        int i11 = c3520b.f16269d;
        if (i10 < i11) {
            m15249h(i11);
            this.f16269d = c3520b.f16269d;
        }
        for (int i12 = 0; i12 < iMin; i12++) {
            long[] jArr = this.f16268c;
            jArr[i12] = jArr[i12] | c3520b.f16268c[i12];
        }
        if (iMin < c3520b.f16269d) {
            System.arraycopy(c3520b.f16268c, iMin, this.f16268c, iMin, this.f16269d - iMin);
        }
        m15243d();
    }

    /* JADX INFO: renamed from: c */
    public int m15261c() {
        int iBitCount = 0;
        for (int i10 = 0; i10 < this.f16269d; i10++) {
            iBitCount += Long.bitCount(this.f16268c[i10]);
        }
        return iBitCount;
    }

    /* JADX INFO: renamed from: c */
    public void m15263c(C3520b c3520b) {
        int iMin = Math.min(this.f16269d, c3520b.f16269d);
        int i10 = this.f16269d;
        int i11 = c3520b.f16269d;
        if (i10 < i11) {
            m15249h(i11);
            this.f16269d = c3520b.f16269d;
        }
        for (int i12 = 0; i12 < iMin; i12++) {
            long[] jArr = this.f16268c;
            jArr[i12] = jArr[i12] ^ c3520b.f16268c[i12];
        }
        int i13 = c3520b.f16269d;
        if (iMin < i13) {
            System.arraycopy(c3520b.f16268c, iMin, this.f16268c, iMin, i13 - iMin);
        }
        m15245e();
        m15243d();
    }

    /* JADX INFO: renamed from: c */
    public boolean m15264c(int i10) {
        if (i10 < 0) {
            C3532n.m15301a("bitIndex < 0: ", i10);
            return false;
        }
        m15243d();
        int iM15246f = m15246f(i10);
        return iM15246f < this.f16269d && (this.f16268c[iM15246f] & (1 << i10)) != 0;
    }
}
