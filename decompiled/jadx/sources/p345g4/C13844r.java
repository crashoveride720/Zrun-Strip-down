package p345g4;

import com.umeng.commonsdk.statistics.UMErrorCode;
import p026b4.C1517d;
import p567q2.C17593z;
import p631t2.C18615i0;

/* JADX INFO: renamed from: g4.r */
/* JADX INFO: loaded from: classes.dex */
public final class C13844r {
    /* JADX INFO: renamed from: a */
    public static int m73526a(int i10, C18615i0 c18615i0, int i11) {
        if (i10 == 12) {
            return 240;
        }
        if (i10 == 13) {
            return UMErrorCode.E_UM_BE_NOT_MAINPROCESS;
        }
        if (i10 == 21 && c18615i0.m90111a() >= 8 && c18615i0.m90120g() + 8 <= i11) {
            int iM90132u = c18615i0.m90132u();
            int iM90132u2 = c18615i0.m90132u();
            if (iM90132u >= 12 && iM90132u2 == 1936877170) {
                return c18615i0.m90097M();
            }
        }
        return -2147483647;
    }

    /* JADX INFO: renamed from: b */
    public static C17593z m73527b(C18615i0 c18615i0, int i10) {
        c18615i0.m90114b0(12);
        while (c18615i0.m90120g() < i10) {
            int iM90120g = c18615i0.m90120g();
            int iM90132u = c18615i0.m90132u();
            if (c18615i0.m90132u() == 1935766900) {
                if (iM90132u < 16) {
                    return null;
                }
                c18615i0.m90114b0(4);
                int i11 = -1;
                int i12 = 0;
                for (int i13 = 0; i13 < 2; i13++) {
                    int iM90096L = c18615i0.m90096L();
                    int iM90096L2 = c18615i0.m90096L();
                    if (iM90096L == 0) {
                        i11 = iM90096L2;
                    } else if (iM90096L == 1) {
                        i12 = iM90096L2;
                    }
                }
                int iM73526a = m73526a(i11, c18615i0, i10);
                if (iM73526a == -2147483647) {
                    return null;
                }
                return new C17593z(new C1517d(iM73526a, i12));
            }
            c18615i0.m90112a0(iM90120g + iM90132u);
        }
        return null;
    }
}
