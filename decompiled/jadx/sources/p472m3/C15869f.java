package p472m3;

import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;

/* JADX INFO: renamed from: m3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C15869f {
    /* JADX INFO: renamed from: a */
    public static void m81182a(long j10, C18615i0 c18615i0, InterfaceC15888o0[] interfaceC15888o0Arr) {
        while (true) {
            if (c18615i0.m90111a() <= 1) {
                return;
            }
            int iM81184c = m81184c(c18615i0);
            int iM81184c2 = m81184c(c18615i0);
            int iM90120g = c18615i0.m90120g() + iM81184c2;
            if (iM81184c2 == -1 || iM81184c2 > c18615i0.m90111a()) {
                C18642w.m90344i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM90120g = c18615i0.m90121j();
            } else if (iM81184c == 4 && iM81184c2 >= 8) {
                int iM90096L = c18615i0.m90096L();
                int iM90104T = c18615i0.m90104T();
                int iM90132u = iM90104T == 49 ? c18615i0.m90132u() : 0;
                int iM90096L2 = c18615i0.m90096L();
                if (iM90104T == 47) {
                    c18615i0.m90114b0(1);
                }
                boolean z10 = iM90096L == 181 && (iM90104T == 49 || iM90104T == 47) && iM90096L2 == 3;
                if (iM90104T == 49) {
                    z10 &= iM90132u == 1195456820;
                }
                if (z10) {
                    m81183b(j10, c18615i0, interfaceC15888o0Arr);
                }
            }
            c18615i0.m90112a0(iM90120g);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81183b(long j10, C18615i0 c18615i0, InterfaceC15888o0[] interfaceC15888o0Arr) {
        int iM90096L = c18615i0.m90096L();
        if ((iM90096L & 64) != 0) {
            c18615i0.m90114b0(1);
            int i10 = (iM90096L & 31) * 3;
            int iM90120g = c18615i0.m90120g();
            for (InterfaceC15888o0 interfaceC15888o0 : interfaceC15888o0Arr) {
                c18615i0.m90112a0(iM90120g);
                interfaceC15888o0.m81268f(c18615i0, i10);
                C18598a.m90018g(j10 != -9223372036854775807L);
                interfaceC15888o0.mo72593b(j10, 1, i10, 0, null);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m81184c(C18615i0 c18615i0) {
        int i10 = 0;
        while (c18615i0.m90111a() != 0) {
            int iM90096L = c18615i0.m90096L();
            i10 += iM90096L;
            if (iM90096L != 255) {
                return i10;
            }
        }
        return -1;
    }
}
