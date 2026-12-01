package p321f3;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p384i3.C14463a;
import p384i3.InterfaceC14464b;
import p472m3.InterfaceC15888o0;
import p567q2.InterfaceC17566j;
import p614rp.C18221f;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;
import p692w2.C19649c;
import p692w2.C19652f;

/* JADX INFO: renamed from: f3.w0 */
/* JADX INFO: loaded from: classes.dex */
public class C13555w0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14464b f75911a;

    /* JADX INFO: renamed from: b */
    public final int f75912b;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f75913c;

    /* JADX INFO: renamed from: d */
    public a f75914d;

    /* JADX INFO: renamed from: e */
    public a f75915e;

    /* JADX INFO: renamed from: f */
    public a f75916f;

    /* JADX INFO: renamed from: g */
    public long f75917g;

    /* JADX INFO: renamed from: f3.w0$a */
    public static final class a implements InterfaceC14464b.a {

        /* JADX INFO: renamed from: a */
        public long f75918a;

        /* JADX INFO: renamed from: b */
        public long f75919b;

        /* JADX INFO: renamed from: c */
        public C14463a f75920c;

        /* JADX INFO: renamed from: d */
        public a f75921d;

        public a(long j10, int i10) {
            m72553d(j10, i10);
        }

        @Override // p384i3.InterfaceC14464b.a
        /* JADX INFO: renamed from: a */
        public C14463a mo72550a() {
            return (C14463a) C18598a.m90016e(this.f75920c);
        }

        /* JADX INFO: renamed from: b */
        public a m72551b() {
            this.f75920c = null;
            a aVar = this.f75921d;
            this.f75921d = null;
            return aVar;
        }

        /* JADX INFO: renamed from: c */
        public void m72552c(C14463a c14463a, a aVar) {
            this.f75920c = c14463a;
            this.f75921d = aVar;
        }

        /* JADX INFO: renamed from: d */
        public void m72553d(long j10, int i10) {
            C18598a.m90018g(this.f75920c == null);
            this.f75918a = j10;
            this.f75919b = j10 + ((long) i10);
        }

        /* JADX INFO: renamed from: e */
        public int m72554e(long j10) {
            return ((int) (j10 - this.f75918a)) + this.f75920c.f79503b;
        }

        @Override // p384i3.InterfaceC14464b.a
        public InterfaceC14464b.a next() {
            a aVar = this.f75921d;
            if (aVar == null || aVar.f75920c == null) {
                return null;
            }
            return aVar;
        }
    }

    public C13555w0(InterfaceC14464b interfaceC14464b) {
        this.f75911a = interfaceC14464b;
        int iMo75701c = interfaceC14464b.mo75701c();
        this.f75912b = iMo75701c;
        this.f75913c = new C18615i0(32);
        a aVar = new a(0L, iMo75701c);
        this.f75914d = aVar;
        this.f75915e = aVar;
        this.f75916f = aVar;
    }

    /* JADX INFO: renamed from: c */
    public static a m72534c(a aVar, long j10) {
        while (j10 >= aVar.f75919b) {
            aVar = aVar.f75921d;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: h */
    public static a m72535h(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarM72534c = m72534c(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarM72534c.f75919b - j10));
            byteBuffer.put(aVarM72534c.f75920c.f79502a, aVarM72534c.m72554e(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarM72534c.f75919b) {
                aVarM72534c = aVarM72534c.f75921d;
            }
        }
        return aVarM72534c;
    }

    /* JADX INFO: renamed from: i */
    public static a m72536i(a aVar, long j10, byte[] bArr, int i10) {
        a aVarM72534c = m72534c(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarM72534c.f75919b - j10));
            System.arraycopy(aVarM72534c.f75920c.f79502a, aVarM72534c.m72554e(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarM72534c.f75919b) {
                aVarM72534c = aVarM72534c.f75921d;
            }
        }
        return aVarM72534c;
    }

    /* JADX INFO: renamed from: j */
    public static a m72537j(a aVar, C19652f c19652f, C13559y0.b bVar, C18615i0 c18615i0) {
        long j10 = bVar.f75973b;
        int iM90104T = 1;
        c18615i0.m90107W(1);
        a aVarM72536i = m72536i(aVar, j10, c18615i0.m90119f(), 1);
        long j11 = j10 + 1;
        byte b10 = c18615i0.m90119f()[0];
        boolean z10 = (b10 & 128) != 0;
        int i10 = b10 & 127;
        C19649c c19649c = c19652f.f98244c;
        byte[] bArr = c19649c.f98231a;
        if (bArr == null) {
            c19649c.f98231a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarM72536i2 = m72536i(aVarM72536i, j11, c19649c.f98231a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            c18615i0.m90107W(2);
            aVarM72536i2 = m72536i(aVarM72536i2, j12, c18615i0.m90119f(), 2);
            j12 += 2;
            iM90104T = c18615i0.m90104T();
        }
        int i11 = iM90104T;
        int[] iArr = c19649c.f98234d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = c19649c.f98235e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            c18615i0.m90107W(i12);
            aVarM72536i2 = m72536i(aVarM72536i2, j12, c18615i0.m90119f(), i12);
            j12 += (long) i12;
            c18615i0.m90112a0(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = c18615i0.m90104T();
                iArr4[i13] = c18615i0.m90100P();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f75972a - ((int) (j12 - bVar.f75973b));
        }
        InterfaceC15888o0.a aVar2 = (InterfaceC15888o0.a) C18643w0.m90423h(bVar.f75974c);
        c19649c.m94052c(i11, iArr2, iArr4, aVar2.f84319b, c19649c.f98231a, aVar2.f84318a, aVar2.f84320c, aVar2.f84321d);
        long j13 = bVar.f75973b;
        int i14 = (int) (j12 - j13);
        bVar.f75973b = j13 + ((long) i14);
        bVar.f75972a -= i14;
        return aVarM72536i2;
    }

    /* JADX INFO: renamed from: k */
    public static a m72538k(a aVar, C19652f c19652f, C13559y0.b bVar, C18615i0 c18615i0) {
        if (c19652f.m94059v()) {
            aVar = m72537j(aVar, c19652f, bVar, c18615i0);
        }
        if (!c19652f.m94043h()) {
            c19652f.m94057t(bVar.f75972a);
            return m72535h(aVar, bVar.f75973b, c19652f.f98245d, bVar.f75972a);
        }
        c18615i0.m90107W(4);
        a aVarM72536i = m72536i(aVar, bVar.f75973b, c18615i0.m90119f(), 4);
        int iM90100P = c18615i0.m90100P();
        bVar.f75973b += 4;
        bVar.f75972a -= 4;
        c19652f.m94057t(iM90100P);
        a aVarM72535h = m72535h(aVarM72536i, bVar.f75973b, c19652f.f98245d, iM90100P);
        bVar.f75973b += (long) iM90100P;
        int i10 = bVar.f75972a - iM90100P;
        bVar.f75972a = i10;
        c19652f.m94060x(i10);
        return m72535h(aVarM72535h, bVar.f75973b, c19652f.f98248g, bVar.f75972a);
    }

    /* JADX INFO: renamed from: a */
    public final void m72539a(a aVar) {
        if (aVar.f75920c == null) {
            return;
        }
        this.f75911a.mo75702d(aVar);
        aVar.m72551b();
    }

    /* JADX INFO: renamed from: b */
    public void m72540b(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f75914d;
            if (j10 < aVar.f75919b) {
                break;
            }
            this.f75911a.mo75703e(aVar.f75920c);
            this.f75914d = this.f75914d.m72551b();
        }
        if (this.f75915e.f75918a < aVar.f75918a) {
            this.f75915e = aVar;
        }
    }

    /* JADX INFO: renamed from: d */
    public long m72541d() {
        return this.f75917g;
    }

    /* JADX INFO: renamed from: e */
    public void m72542e(C19652f c19652f, C13559y0.b bVar) {
        m72538k(this.f75915e, c19652f, bVar, this.f75913c);
    }

    /* JADX INFO: renamed from: f */
    public final void m72543f(int i10) {
        long j10 = this.f75917g + ((long) i10);
        this.f75917g = j10;
        a aVar = this.f75916f;
        if (j10 == aVar.f75919b) {
            this.f75916f = aVar.f75921d;
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m72544g(int i10) {
        a aVar = this.f75916f;
        if (aVar.f75920c == null) {
            aVar.m72552c(this.f75911a.mo75699a(), new a(this.f75916f.f75919b, this.f75912b));
        }
        return Math.min(i10, (int) (this.f75916f.f75919b - this.f75917g));
    }

    /* JADX INFO: renamed from: l */
    public void m72545l(C19652f c19652f, C13559y0.b bVar) {
        this.f75915e = m72538k(this.f75915e, c19652f, bVar, this.f75913c);
    }

    /* JADX INFO: renamed from: m */
    public void m72546m() {
        m72539a(this.f75914d);
        this.f75914d.m72553d(0L, this.f75912b);
        a aVar = this.f75914d;
        this.f75915e = aVar;
        this.f75916f = aVar;
        this.f75917g = 0L;
        this.f75911a.mo75700b();
    }

    /* JADX INFO: renamed from: n */
    public void m72547n() {
        this.f75915e = this.f75914d;
    }

    /* JADX INFO: renamed from: o */
    public int m72548o(InterfaceC17566j interfaceC17566j, int i10, boolean z10) throws IOException {
        int iM72544g = m72544g(i10);
        a aVar = this.f75916f;
        int i11 = interfaceC17566j.read(aVar.f75920c.f79502a, aVar.m72554e(this.f75917g), iM72544g);
        if (i11 != -1) {
            m72543f(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public void m72549p(C18615i0 c18615i0, int i10) {
        while (i10 > 0) {
            int iM72544g = m72544g(i10);
            a aVar = this.f75916f;
            c18615i0.m90128q(aVar.f75920c.f79502a, aVar.m72554e(this.f75917g), iM72544g);
            i10 -= iM72544g;
            m72543f(iM72544g);
        }
    }
}
