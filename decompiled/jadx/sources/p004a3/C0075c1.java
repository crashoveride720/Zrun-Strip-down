package p004a3;

import com.umeng.analytics.pro.C11759a0;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import p593r2.AbstractC17981i;
import p593r2.InterfaceC17979g;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: a3.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0075c1 extends AbstractC17981i {

    /* JADX INFO: renamed from: i */
    public final float f248i;

    /* JADX INFO: renamed from: j */
    public final short f249j;

    /* JADX INFO: renamed from: k */
    public final int f250k;

    /* JADX INFO: renamed from: l */
    public final long f251l;

    /* JADX INFO: renamed from: m */
    public final long f252m;

    /* JADX INFO: renamed from: n */
    public int f253n;

    /* JADX INFO: renamed from: o */
    public boolean f254o;

    /* JADX INFO: renamed from: p */
    public int f255p;

    /* JADX INFO: renamed from: q */
    public long f256q;

    /* JADX INFO: renamed from: r */
    public int f257r;

    /* JADX INFO: renamed from: s */
    public byte[] f258s;

    /* JADX INFO: renamed from: t */
    public int f259t;

    /* JADX INFO: renamed from: u */
    public int f260u;

    /* JADX INFO: renamed from: v */
    public byte[] f261v;

    public C0075c1(long j10, float f10, long j11, int i10, short s10) {
        boolean z10 = false;
        this.f257r = 0;
        this.f259t = 0;
        this.f260u = 0;
        if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= 1.0f) {
            z10 = true;
        }
        C18598a.m90012a(z10);
        this.f251l = j10;
        this.f248i = f10;
        this.f252m = j11;
        this.f250k = i10;
        this.f249j = s10;
        byte[] bArr = C18643w0.f94552f;
        this.f258s = bArr;
        this.f261v = bArr;
    }

    /* JADX INFO: renamed from: C */
    public static void m335C(byte[] bArr, int i10, int i11) {
        if (i11 >= 32767) {
            bArr[i10] = -1;
            bArr[i10 + 1] = 127;
        } else if (i11 <= -32768) {
            bArr[i10] = 0;
            bArr[i10 + 1] = -128;
        } else {
            bArr[i10] = (byte) (i11 & 255);
            bArr[i10 + 1] = (byte) (i11 >> 8);
        }
    }

    /* JADX INFO: renamed from: F */
    public static int m336F(byte b10, byte b11) {
        return (b10 << 8) | (b11 & 255);
    }

    /* JADX INFO: renamed from: A */
    public final void m337A(int i10, int i11) {
        if (i10 == 0) {
            return;
        }
        C18598a.m90012a(this.f260u >= i10);
        int i12 = this.f259t;
        if (i11 == 2) {
            int i13 = this.f260u;
            int i14 = i12 + i13;
            byte[] bArr = this.f258s;
            if (i14 <= bArr.length) {
                System.arraycopy(bArr, (i12 + i13) - i10, this.f261v, 0, i10);
            } else {
                int length = i13 - (bArr.length - i12);
                if (length >= i10) {
                    System.arraycopy(bArr, length - i10, this.f261v, 0, i10);
                } else {
                    int i15 = i10 - length;
                    System.arraycopy(bArr, bArr.length - i15, this.f261v, 0, i15);
                    System.arraycopy(this.f258s, 0, this.f261v, i15, length);
                }
            }
        } else {
            int i16 = i12 + i10;
            byte[] bArr2 = this.f258s;
            if (i16 <= bArr2.length) {
                System.arraycopy(bArr2, i12, this.f261v, 0, i10);
            } else {
                int length2 = bArr2.length - i12;
                System.arraycopy(bArr2, i12, this.f261v, 0, length2);
                System.arraycopy(this.f258s, 0, this.f261v, length2, i10 - length2);
            }
        }
        C18598a.m90013b(i10 % this.f253n == 0, "sizeToOutput is not aligned to frame size: " + i10);
        C18598a.m90018g(this.f259t < this.f258s.length);
        m354y(this.f261v, i10, i11);
    }

    /* JADX INFO: renamed from: B */
    public final void m338B(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + this.f258s.length));
        int iM348s = m348s(byteBuffer);
        if (iM348s == byteBuffer.position()) {
            this.f255p = 1;
        } else {
            byteBuffer.limit(Math.min(iM348s, byteBuffer.capacity()));
            m353x(byteBuffer);
        }
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: D */
    public void m339D(boolean z10) {
        this.f254o = z10;
    }

    /* JADX INFO: renamed from: E */
    public final void m340E(ByteBuffer byteBuffer) {
        int length;
        int i10;
        C18598a.m90018g(this.f259t < this.f258s.length);
        int iLimit = byteBuffer.limit();
        int iM349t = m349t(byteBuffer);
        int iPosition = iM349t - byteBuffer.position();
        int i11 = this.f259t;
        int i12 = this.f260u;
        int i13 = i11 + i12;
        byte[] bArr = this.f258s;
        if (i13 < bArr.length) {
            length = bArr.length - (i12 + i11);
            i10 = i11 + i12;
        } else {
            int length2 = i12 - (bArr.length - i11);
            length = i11 - length2;
            i10 = length2;
        }
        boolean z10 = iM349t < iLimit;
        int iMin = Math.min(iPosition, length);
        byteBuffer.limit(byteBuffer.position() + iMin);
        byteBuffer.get(this.f258s, i10, iMin);
        int i14 = this.f260u + iMin;
        this.f260u = i14;
        C18598a.m90018g(i14 <= this.f258s.length);
        boolean z11 = z10 && iPosition < length;
        m355z(z11);
        if (z11) {
            this.f255p = 0;
            this.f257r = 0;
        }
        byteBuffer.limit(iLimit);
    }

    @Override // p593r2.InterfaceC17979g
    /* JADX INFO: renamed from: c */
    public void mo330c(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining() && !m87667g()) {
            int i10 = this.f255p;
            if (i10 == 0) {
                m338B(byteBuffer);
            } else {
                if (i10 != 1) {
                    C11759a0.m64510a();
                    return;
                }
                m340E(byteBuffer);
            }
        }
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: h */
    public InterfaceC17979g.a mo331h(InterfaceC17979g.a aVar) throws InterfaceC17979g.b {
        if (aVar.f92269c == 2) {
            return aVar.f92267a == -1 ? InterfaceC17979g.a.f92266e : aVar;
        }
        throw new InterfaceC17979g.b(aVar);
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: i */
    public void mo332i() {
        if (isActive()) {
            this.f253n = this.f92272b.f92268b * 2;
            int iM343n = m343n(m347r(this.f251l) / 2) * 2;
            if (this.f258s.length != iM343n) {
                this.f258s = new byte[iM343n];
                this.f261v = new byte[iM343n];
            }
        }
        this.f255p = 0;
        this.f256q = 0L;
        this.f257r = 0;
        this.f259t = 0;
        this.f260u = 0;
    }

    @Override // p593r2.AbstractC17981i, p593r2.InterfaceC17979g
    public boolean isActive() {
        return super.isActive() && this.f254o;
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: j */
    public void mo341j() {
        if (this.f260u > 0) {
            m355z(true);
            this.f257r = 0;
        }
    }

    @Override // p593r2.AbstractC17981i
    /* JADX INFO: renamed from: k */
    public void mo333k() {
        this.f254o = false;
        byte[] bArr = C18643w0.f94552f;
        this.f258s = bArr;
        this.f261v = bArr;
    }

    /* JADX INFO: renamed from: m */
    public final int m342m(float f10) {
        return m343n((int) f10);
    }

    /* JADX INFO: renamed from: n */
    public final int m343n(int i10) {
        int i11 = this.f253n;
        return (i10 / i11) * i11;
    }

    /* JADX INFO: renamed from: o */
    public final int m344o(int i10, int i11) {
        int i12 = this.f250k;
        return i12 + ((((100 - i12) * (i10 * 1000)) / i11) / 1000);
    }

    /* JADX INFO: renamed from: p */
    public final int m345p(int i10, int i11) {
        return (((this.f250k - 100) * ((i10 * 1000) / i11)) / 1000) + 100;
    }

    /* JADX INFO: renamed from: q */
    public final int m346q(int i10) {
        int iM347r = ((m347r(this.f252m) - this.f257r) * this.f253n) - (this.f258s.length / 2);
        C18598a.m90018g(iM347r >= 0);
        return m342m(Math.min((i10 * this.f248i) + 0.5f, iM347r));
    }

    /* JADX INFO: renamed from: r */
    public final int m347r(long j10) {
        return (int) ((j10 * ((long) this.f92272b.f92267a)) / 1000000);
    }

    /* JADX INFO: renamed from: s */
    public final int m348s(ByteBuffer byteBuffer) {
        for (int iLimit = byteBuffer.limit() - 1; iLimit >= byteBuffer.position(); iLimit -= 2) {
            if (m351v(byteBuffer.get(iLimit), byteBuffer.get(iLimit - 1))) {
                int i10 = this.f253n;
                return ((iLimit / i10) * i10) + i10;
            }
        }
        return byteBuffer.position();
    }

    /* JADX INFO: renamed from: t */
    public final int m349t(ByteBuffer byteBuffer) {
        for (int iPosition = byteBuffer.position() + 1; iPosition < byteBuffer.limit(); iPosition += 2) {
            if (m351v(byteBuffer.get(iPosition), byteBuffer.get(iPosition - 1))) {
                int i10 = this.f253n;
                return i10 * (iPosition / i10);
            }
        }
        return byteBuffer.limit();
    }

    /* JADX INFO: renamed from: u */
    public long m350u() {
        return this.f256q;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m351v(byte b10, byte b11) {
        return Math.abs(m336F(b10, b11)) > this.f249j;
    }

    /* JADX INFO: renamed from: w */
    public final void m352w(byte[] bArr, int i10, int i11) {
        if (i11 == 3) {
            return;
        }
        for (int i12 = 0; i12 < i10; i12 += 2) {
            m335C(bArr, i12, (m336F(bArr[i12 + 1], bArr[i12]) * (i11 == 0 ? m345p(i12, i10 - 1) : i11 == 2 ? m344o(i12, i10 - 1) : this.f250k)) / 100);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m353x(ByteBuffer byteBuffer) {
        m87668l(byteBuffer.remaining()).put(byteBuffer).flip();
    }

    /* JADX INFO: renamed from: y */
    public final void m354y(byte[] bArr, int i10, int i11) {
        C18598a.m90013b(i10 % this.f253n == 0, "byteOutput size is not aligned to frame size " + i10);
        m352w(bArr, i10, i11);
        m87668l(i10).put(bArr, 0, i10).flip();
    }

    /* JADX INFO: renamed from: z */
    public final void m355z(boolean z10) {
        int length;
        int iM346q;
        int i10 = this.f260u;
        byte[] bArr = this.f258s;
        if (i10 == bArr.length || z10) {
            if (this.f257r == 0) {
                if (z10) {
                    m337A(i10, 3);
                    length = i10;
                } else {
                    C18598a.m90018g(i10 >= bArr.length / 2);
                    length = this.f258s.length / 2;
                    m337A(length, 0);
                }
                iM346q = length;
            } else if (z10) {
                int length2 = i10 - (bArr.length / 2);
                int length3 = (bArr.length / 2) + length2;
                int iM346q2 = m346q(length2) + (this.f258s.length / 2);
                m337A(iM346q2, 2);
                iM346q = iM346q2;
                length = length3;
            } else {
                length = i10 - (bArr.length / 2);
                iM346q = m346q(length);
                m337A(iM346q, 1);
            }
            C18598a.m90019h(length % this.f253n == 0, "bytesConsumed is not aligned to frame size: %s" + length);
            C18598a.m90018g(i10 >= iM346q);
            this.f260u -= length;
            int i11 = this.f259t + length;
            this.f259t = i11;
            this.f259t = i11 % this.f258s.length;
            int i12 = this.f257r;
            int i13 = this.f253n;
            this.f257r = i12 + (iM346q / i13);
            this.f256q += (long) ((length - iM346q) / i13);
        }
    }

    public C0075c1() {
        this(100000L, 0.2f, 2000000L, 10, (short) 1024);
    }
}
