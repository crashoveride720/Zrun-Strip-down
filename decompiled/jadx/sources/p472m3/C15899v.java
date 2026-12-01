package p472m3;

import java.io.IOException;
import p567q2.C17555d0;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: m3.v */
/* JADX INFO: loaded from: classes.dex */
public final class C15899v {

    /* JADX INFO: renamed from: m3.v$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f84352a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81302a(C18615i0 c18615i0, C15902y c15902y, int i10) {
        int iM81311j = m81311j(c18615i0, i10);
        return iM81311j != -1 && iM81311j <= c15902y.f84357b;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81303b(C18615i0 c18615i0, int i10) {
        return c18615i0.m90096L() == C18643w0.m90454w(c18615i0.m90119f(), i10, c18615i0.m90120g() - 1, 0);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m81304c(C18615i0 c18615i0, C15902y c15902y, boolean z10, a aVar) {
        try {
            long jM90105U = c18615i0.m90105U();
            if (!z10) {
                jM90105U *= (long) c15902y.f84357b;
            }
            aVar.f84352a = jM90105U;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m81305d(C18615i0 c18615i0, C15902y c15902y, int i10, a aVar) {
        int iM90120g = c18615i0.m90120g();
        long jM90098N = c18615i0.m90098N();
        long j10 = jM90098N >>> 16;
        if (j10 != i10) {
            return false;
        }
        return m81308g((int) ((jM90098N >> 4) & 15), c15902y) && m81307f((int) ((jM90098N >> 1) & 7), c15902y) && !(((jM90098N & 1) > 1L ? 1 : ((jM90098N & 1) == 1L ? 0 : -1)) == 0) && m81304c(c18615i0, c15902y, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && m81302a(c18615i0, c15902y, (int) ((jM90098N >> 12) & 15)) && m81306e(c18615i0, c15902y, (int) ((jM90098N >> 8) & 15)) && m81303b(c18615i0, iM90120g);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m81306e(C18615i0 c18615i0, C15902y c15902y, int i10) {
        int i11 = c15902y.f84360e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == c15902y.f84361f;
        }
        if (i10 == 12) {
            return c18615i0.m90096L() * 1000 == i11;
        }
        if (i10 <= 14) {
            int iM90104T = c18615i0.m90104T();
            if (i10 == 14) {
                iM90104T *= 10;
            }
            if (iM90104T == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m81307f(int i10, C15902y c15902y) {
        return i10 == 0 || i10 == c15902y.f84364i;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m81308g(int i10, C15902y c15902y) {
        if (i10 <= 7) {
            return i10 == c15902y.f84362g - 1;
        }
        return i10 <= 10 && c15902y.f84362g == 2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m81309h(InterfaceC15891q interfaceC15891q, C15902y c15902y, int i10, a aVar) throws IOException {
        long jMo81221f = interfaceC15891q.mo81221f();
        byte[] bArr = new byte[2];
        interfaceC15891q.mo81226k(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
            interfaceC15891q.mo81219d();
            interfaceC15891q.mo81222g((int) (jMo81221f - interfaceC15891q.getPosition()));
            return false;
        }
        C18615i0 c18615i0 = new C18615i0(16);
        System.arraycopy(bArr, 0, c18615i0.m90119f(), 0, 2);
        c18615i0.m90110Z(C15895s.m81297d(interfaceC15891q, c18615i0.m90119f(), 2, 14));
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81222g((int) (jMo81221f - interfaceC15891q.getPosition()));
        return m81305d(c18615i0, c15902y, i10, aVar);
    }

    /* JADX INFO: renamed from: i */
    public static long m81310i(InterfaceC15891q interfaceC15891q, C15902y c15902y) throws IOException {
        interfaceC15891q.mo81219d();
        interfaceC15891q.mo81222g(1);
        byte[] bArr = new byte[1];
        interfaceC15891q.mo81226k(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        interfaceC15891q.mo81222g(2);
        int i10 = z10 ? 7 : 6;
        C18615i0 c18615i0 = new C18615i0(i10);
        c18615i0.m90110Z(C15895s.m81297d(interfaceC15891q, c18615i0.m90119f(), 0, i10));
        interfaceC15891q.mo81219d();
        a aVar = new a();
        if (m81304c(c18615i0, c15902y, z10, aVar)) {
            return aVar.f84352a;
        }
        throw C17555d0.m85644a(null, null);
    }

    /* JADX INFO: renamed from: j */
    public static int m81311j(C18615i0 c18615i0, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return c18615i0.m90096L() + 1;
            case 7:
                return c18615i0.m90104T() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}
