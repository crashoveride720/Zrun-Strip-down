package p603rc;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p438kd.C15292a;
import p438kd.InterfaceC15294b;
import p438kd.InterfaceC15314l;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p614rp.C18221f;
import p701wb.C19688c;
import p701wb.C19692g;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: rc.f0 */
/* JADX INFO: loaded from: classes3.dex */
public class C18059f0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15294b f92833a;

    /* JADX INFO: renamed from: b */
    public final int f92834b;

    /* JADX INFO: renamed from: c */
    public final C15681b0 f92835c;

    /* JADX INFO: renamed from: d */
    public a f92836d;

    /* JADX INFO: renamed from: e */
    public a f92837e;

    /* JADX INFO: renamed from: f */
    public a f92838f;

    /* JADX INFO: renamed from: g */
    public long f92839g;

    /* JADX INFO: renamed from: rc.f0$a */
    public static final class a implements InterfaceC15294b.a {

        /* JADX INFO: renamed from: a */
        public long f92840a;

        /* JADX INFO: renamed from: b */
        public long f92841b;

        /* JADX INFO: renamed from: c */
        public C15292a f92842c;

        /* JADX INFO: renamed from: d */
        public a f92843d;

        public a(long j10, int i10) {
            m88122d(j10, i10);
        }

        @Override // p438kd.InterfaceC15294b.a
        /* JADX INFO: renamed from: a */
        public C15292a mo79146a() {
            return (C15292a) C15678a.m80393e(this.f92842c);
        }

        /* JADX INFO: renamed from: b */
        public a m88120b() {
            this.f92842c = null;
            a aVar = this.f92843d;
            this.f92843d = null;
            return aVar;
        }

        /* JADX INFO: renamed from: c */
        public void m88121c(C15292a c15292a, a aVar) {
            this.f92842c = c15292a;
            this.f92843d = aVar;
        }

        /* JADX INFO: renamed from: d */
        public void m88122d(long j10, int i10) {
            C15678a.m80394f(this.f92842c == null);
            this.f92840a = j10;
            this.f92841b = j10 + ((long) i10);
        }

        /* JADX INFO: renamed from: e */
        public int m88123e(long j10) {
            return ((int) (j10 - this.f92840a)) + this.f92842c.f82689b;
        }

        @Override // p438kd.InterfaceC15294b.a
        public InterfaceC15294b.a next() {
            a aVar = this.f92843d;
            if (aVar == null || aVar.f92842c == null) {
                return null;
            }
            return aVar;
        }
    }

    public C18059f0(InterfaceC15294b interfaceC15294b) {
        this.f92833a = interfaceC15294b;
        int iMo79143c = interfaceC15294b.mo79143c();
        this.f92834b = iMo79143c;
        this.f92835c = new C15681b0(32);
        a aVar = new a(0L, iMo79143c);
        this.f92836d = aVar;
        this.f92837e = aVar;
        this.f92838f = aVar;
    }

    /* JADX INFO: renamed from: c */
    public static a m88104c(a aVar, long j10) {
        while (j10 >= aVar.f92841b) {
            aVar = aVar.f92843d;
        }
        return aVar;
    }

    /* JADX INFO: renamed from: h */
    public static a m88105h(a aVar, long j10, ByteBuffer byteBuffer, int i10) {
        a aVarM88104c = m88104c(aVar, j10);
        while (i10 > 0) {
            int iMin = Math.min(i10, (int) (aVarM88104c.f92841b - j10));
            byteBuffer.put(aVarM88104c.f92842c.f82688a, aVarM88104c.m88123e(j10), iMin);
            i10 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarM88104c.f92841b) {
                aVarM88104c = aVarM88104c.f92843d;
            }
        }
        return aVarM88104c;
    }

    /* JADX INFO: renamed from: i */
    public static a m88106i(a aVar, long j10, byte[] bArr, int i10) {
        a aVarM88104c = m88104c(aVar, j10);
        int i11 = i10;
        while (i11 > 0) {
            int iMin = Math.min(i11, (int) (aVarM88104c.f92841b - j10));
            System.arraycopy(aVarM88104c.f92842c.f82688a, aVarM88104c.m88123e(j10), bArr, i10 - i11, iMin);
            i11 -= iMin;
            j10 += (long) iMin;
            if (j10 == aVarM88104c.f92841b) {
                aVarM88104c = aVarM88104c.f92843d;
            }
        }
        return aVarM88104c;
    }

    /* JADX INFO: renamed from: j */
    public static a m88107j(a aVar, C19692g c19692g, C18063h0.b bVar, C15681b0 c15681b0) {
        long j10 = bVar.f92890b;
        int iM80428J = 1;
        c15681b0.m80430L(1);
        a aVarM88106i = m88106i(aVar, j10, c15681b0.m80439d(), 1);
        long j11 = j10 + 1;
        byte b10 = c15681b0.m80439d()[0];
        boolean z10 = (b10 & 128) != 0;
        int i10 = b10 & 127;
        C19688c c19688c = c19692g.f98370b;
        byte[] bArr = c19688c.f98346a;
        if (bArr == null) {
            c19688c.f98346a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a aVarM88106i2 = m88106i(aVarM88106i, j11, c19688c.f98346a, i10);
        long j12 = j11 + ((long) i10);
        if (z10) {
            c15681b0.m80430L(2);
            aVarM88106i2 = m88106i(aVarM88106i2, j12, c15681b0.m80439d(), 2);
            j12 += 2;
            iM80428J = c15681b0.m80428J();
        }
        int i11 = iM80428J;
        int[] iArr = c19688c.f98349d;
        if (iArr == null || iArr.length < i11) {
            iArr = new int[i11];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = c19688c.f98350e;
        if (iArr3 == null || iArr3.length < i11) {
            iArr3 = new int[i11];
        }
        int[] iArr4 = iArr3;
        if (z10) {
            int i12 = i11 * 6;
            c15681b0.m80430L(i12);
            aVarM88106i2 = m88106i(aVarM88106i2, j12, c15681b0.m80439d(), i12);
            j12 += (long) i12;
            c15681b0.m80434P(0);
            for (int i13 = 0; i13 < i11; i13++) {
                iArr2[i13] = c15681b0.m80428J();
                iArr4[i13] = c15681b0.m80426H();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.f92889a - ((int) (j12 - bVar.f92890b));
        }
        InterfaceC20606y.a aVar2 = (InterfaceC20606y.a) C15703m0.m80634j(bVar.f92891c);
        c19688c.m94179c(i11, iArr2, iArr4, aVar2.f101378b, c19688c.f98346a, aVar2.f101377a, aVar2.f101379c, aVar2.f101380d);
        long j13 = bVar.f92890b;
        int i14 = (int) (j12 - j13);
        bVar.f92890b = j13 + ((long) i14);
        bVar.f92889a -= i14;
        return aVarM88106i2;
    }

    /* JADX INFO: renamed from: k */
    public static a m88108k(a aVar, C19692g c19692g, C18063h0.b bVar, C15681b0 c15681b0) {
        if (c19692g.m94192u()) {
            aVar = m88107j(aVar, c19692g, bVar, c15681b0);
        }
        if (!c19692g.m94172l()) {
            c19692g.m94190s(bVar.f92889a);
            return m88105h(aVar, bVar.f92890b, c19692g.f98371c, bVar.f92889a);
        }
        c15681b0.m80430L(4);
        a aVarM88106i = m88106i(aVar, bVar.f92890b, c15681b0.m80439d(), 4);
        int iM80426H = c15681b0.m80426H();
        bVar.f92890b += 4;
        bVar.f92889a -= 4;
        c19692g.m94190s(iM80426H);
        a aVarM88105h = m88105h(aVarM88106i, bVar.f92890b, c19692g.f98371c, iM80426H);
        bVar.f92890b += (long) iM80426H;
        int i10 = bVar.f92889a - iM80426H;
        bVar.f92889a = i10;
        c19692g.m94193w(i10);
        return m88105h(aVarM88105h, bVar.f92890b, c19692g.f98374f, bVar.f92889a);
    }

    /* JADX INFO: renamed from: a */
    public final void m88109a(a aVar) {
        if (aVar.f92842c == null) {
            return;
        }
        this.f92833a.mo79144d(aVar);
        aVar.m88120b();
    }

    /* JADX INFO: renamed from: b */
    public void m88110b(long j10) {
        a aVar;
        if (j10 == -1) {
            return;
        }
        while (true) {
            aVar = this.f92836d;
            if (j10 < aVar.f92841b) {
                break;
            }
            this.f92833a.mo79145e(aVar.f92842c);
            this.f92836d = this.f92836d.m88120b();
        }
        if (this.f92837e.f92840a < aVar.f92840a) {
            this.f92837e = aVar;
        }
    }

    /* JADX INFO: renamed from: d */
    public long m88111d() {
        return this.f92839g;
    }

    /* JADX INFO: renamed from: e */
    public void m88112e(C19692g c19692g, C18063h0.b bVar) {
        m88108k(this.f92837e, c19692g, bVar, this.f92835c);
    }

    /* JADX INFO: renamed from: f */
    public final void m88113f(int i10) {
        long j10 = this.f92839g + ((long) i10);
        this.f92839g = j10;
        a aVar = this.f92838f;
        if (j10 == aVar.f92841b) {
            this.f92838f = aVar.f92843d;
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m88114g(int i10) {
        a aVar = this.f92838f;
        if (aVar.f92842c == null) {
            aVar.m88121c(this.f92833a.mo79141a(), new a(this.f92838f.f92841b, this.f92834b));
        }
        return Math.min(i10, (int) (this.f92838f.f92841b - this.f92839g));
    }

    /* JADX INFO: renamed from: l */
    public void m88115l(C19692g c19692g, C18063h0.b bVar) {
        this.f92837e = m88108k(this.f92837e, c19692g, bVar, this.f92835c);
    }

    /* JADX INFO: renamed from: m */
    public void m88116m() {
        m88109a(this.f92836d);
        this.f92836d.m88122d(0L, this.f92834b);
        a aVar = this.f92836d;
        this.f92837e = aVar;
        this.f92838f = aVar;
        this.f92839g = 0L;
        this.f92833a.mo79142b();
    }

    /* JADX INFO: renamed from: n */
    public void m88117n() {
        this.f92837e = this.f92836d;
    }

    /* JADX INFO: renamed from: o */
    public int m88118o(InterfaceC15314l interfaceC15314l, int i10, boolean z10) throws IOException {
        int iM88114g = m88114g(i10);
        a aVar = this.f92838f;
        int i11 = interfaceC15314l.read(aVar.f92842c.f82688a, aVar.m88123e(this.f92839g), iM88114g);
        if (i11 != -1) {
            m88113f(i11);
            return i11;
        }
        if (z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    /* JADX INFO: renamed from: p */
    public void m88119p(C15681b0 c15681b0, int i10) {
        while (i10 > 0) {
            int iM88114g = m88114g(i10);
            a aVar = this.f92838f;
            c15681b0.m80445j(aVar.f92842c.f82688a, aVar.m88123e(this.f92839g), iM88114g);
            i10 -= iM88114g;
            m88113f(iM88114g);
        }
    }
}
