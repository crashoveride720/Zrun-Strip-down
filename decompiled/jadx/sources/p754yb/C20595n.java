package p754yb;

import java.io.IOException;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p640tb.C18798j2;

/* JADX INFO: renamed from: yb.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C20595n {

    /* JADX INFO: renamed from: yb.n$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public long f101342a;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m97114a(C15681b0 c15681b0, C20598q c20598q, int i10) {
        int iM97123j = m97123j(c15681b0, i10);
        return iM97123j != -1 && iM97123j <= c20598q.f101347b;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m97115b(C15681b0 c15681b0, int i10) {
        return c15681b0.m80422D() == C15703m0.m80652s(c15681b0.m80439d(), i10, c15681b0.m80440e() - 1, 0);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m97116c(C15681b0 c15681b0, C20598q c20598q, boolean z10, a aVar) {
        try {
            long jM80429K = c15681b0.m80429K();
            if (!z10) {
                jM80429K *= (long) c20598q.f101347b;
            }
            aVar.f101342a = jM80429K;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m97117d(C15681b0 c15681b0, C20598q c20598q, int i10, a aVar) {
        int iM80440e = c15681b0.m80440e();
        long jM80424F = c15681b0.m80424F();
        long j10 = jM80424F >>> 16;
        if (j10 != i10) {
            return false;
        }
        return m97120g((int) ((jM80424F >> 4) & 15), c20598q) && m97119f((int) ((jM80424F >> 1) & 7), c20598q) && !(((jM80424F & 1) > 1L ? 1 : ((jM80424F & 1) == 1L ? 0 : -1)) == 0) && m97116c(c15681b0, c20598q, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && m97114a(c15681b0, c20598q, (int) ((jM80424F >> 12) & 15)) && m97118e(c15681b0, c20598q, (int) ((jM80424F >> 8) & 15)) && m97115b(c15681b0, iM80440e);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m97118e(C15681b0 c15681b0, C20598q c20598q, int i10) {
        int i11 = c20598q.f101350e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == c20598q.f101351f;
        }
        if (i10 == 12) {
            return c15681b0.m80422D() * 1000 == i11;
        }
        if (i10 <= 14) {
            int iM80428J = c15681b0.m80428J();
            if (i10 == 14) {
                iM80428J *= 10;
            }
            if (iM80428J == i11) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m97119f(int i10, C20598q c20598q) {
        return i10 == 0 || i10 == c20598q.f101354i;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m97120g(int i10, C20598q c20598q) {
        if (i10 <= 7) {
            return i10 == c20598q.f101352g - 1;
        }
        return i10 <= 10 && c20598q.f101352g == 2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m97121h(InterfaceC20590i interfaceC20590i, C20598q c20598q, int i10, a aVar) throws IOException {
        long jMo9212f = interfaceC20590i.mo9212f();
        byte[] bArr = new byte[2];
        interfaceC20590i.mo97096k(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
            interfaceC20590i.mo97090d();
            interfaceC20590i.mo97092g((int) (jMo9212f - interfaceC20590i.getPosition()));
            return false;
        }
        C15681b0 c15681b0 = new C15681b0(16);
        System.arraycopy(bArr, 0, c15681b0.m80439d(), 0, 2);
        c15681b0.m80433O(C20592k.m97110c(interfaceC20590i, c15681b0.m80439d(), 2, 14));
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97092g((int) (jMo9212f - interfaceC20590i.getPosition()));
        return m97117d(c15681b0, c20598q, i10, aVar);
    }

    /* JADX INFO: renamed from: i */
    public static long m97122i(InterfaceC20590i interfaceC20590i, C20598q c20598q) throws IOException {
        interfaceC20590i.mo97090d();
        interfaceC20590i.mo97092g(1);
        byte[] bArr = new byte[1];
        interfaceC20590i.mo97096k(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        interfaceC20590i.mo97092g(2);
        int i10 = z10 ? 7 : 6;
        C15681b0 c15681b0 = new C15681b0(i10);
        c15681b0.m80433O(C20592k.m97110c(interfaceC20590i, c15681b0.m80439d(), 0, i10));
        interfaceC20590i.mo97090d();
        a aVar = new a();
        if (m97116c(c15681b0, c20598q, z10, aVar)) {
            return aVar.f101342a;
        }
        throw C18798j2.m91184a(null, null);
    }

    /* JADX INFO: renamed from: j */
    public static int m97123j(C15681b0 c15681b0, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return c15681b0.m80422D() + 1;
            case 7:
                return c15681b0.m80428J() + 1;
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
