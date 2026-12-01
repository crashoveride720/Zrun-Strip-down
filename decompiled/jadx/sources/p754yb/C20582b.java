package p754yb;

import p456ld.C15681b0;
import p456ld.C15710s;

/* JADX INFO: renamed from: yb.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C20582b {
    /* JADX INFO: renamed from: a */
    public static void m97068a(long j10, C15681b0 c15681b0, InterfaceC20606y[] interfaceC20606yArr) {
        while (true) {
            if (c15681b0.m80436a() <= 1) {
                return;
            }
            int iM97070c = m97070c(c15681b0);
            int iM97070c2 = m97070c(c15681b0);
            int iM80440e = c15681b0.m80440e() + iM97070c2;
            if (iM97070c2 == -1 || iM97070c2 > c15681b0.m80436a()) {
                C15710s.m80717i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM80440e = c15681b0.m80441f();
            } else if (iM97070c == 4 && iM97070c2 >= 8) {
                int iM80422D = c15681b0.m80422D();
                int iM80428J = c15681b0.m80428J();
                int iM80449n = iM80428J == 49 ? c15681b0.m80449n() : 0;
                int iM80422D2 = c15681b0.m80422D();
                if (iM80428J == 47) {
                    c15681b0.m80435Q(1);
                }
                boolean z10 = iM80422D == 181 && (iM80428J == 49 || iM80428J == 47) && iM80422D2 == 3;
                if (iM80428J == 49) {
                    z10 &= iM80449n == 1195456820;
                }
                if (z10) {
                    m97069b(j10, c15681b0, interfaceC20606yArr);
                }
            }
            c15681b0.m80434P(iM80440e);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m97069b(long j10, C15681b0 c15681b0, InterfaceC20606y[] interfaceC20606yArr) {
        long j11;
        int iM80422D = c15681b0.m80422D();
        if ((iM80422D & 64) != 0) {
            c15681b0.m80435Q(1);
            int i10 = (iM80422D & 31) * 3;
            int iM80440e = c15681b0.m80440e();
            int length = interfaceC20606yArr.length;
            int i11 = 0;
            while (i11 < length) {
                InterfaceC20606y interfaceC20606y = interfaceC20606yArr[i11];
                c15681b0.m80434P(iM80440e);
                interfaceC20606y.m97150a(c15681b0, i10);
                if (j10 != -9223372036854775807L) {
                    j11 = j10;
                    interfaceC20606y.mo88146b(j11, 1, i10, 0, null);
                } else {
                    j11 = j10;
                }
                i11++;
                j10 = j11;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m97070c(C15681b0 c15681b0) {
        int i10 = 0;
        while (c15681b0.m80436a() != 0) {
            int iM80422D = c15681b0.m80422D();
            i10 += iM80422D;
            if (iM80422D != 255) {
                return i10;
            }
        }
        return -1;
    }
}
