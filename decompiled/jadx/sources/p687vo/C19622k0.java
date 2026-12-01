package p687vo;

import kotlin.jvm.internal.C15526s;
import p739xn.C20215b0;
import p739xn.C20239u;
import p739xn.C20241w;
import p739xn.C20243y;

/* JADX INFO: renamed from: vo.k0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C19622k0 {
    /* JADX INFO: renamed from: a */
    public static final byte m93949a(String str) {
        str.getClass();
        C20239u c20239uM93950b = m93950b(str);
        if (c20239uM93950b != null) {
            return c20239uM93950b.m95634f();
        }
        C19604b0.m93801u(str);
        C19620j0.m93943a();
        return (byte) 0;
    }

    /* JADX INFO: renamed from: b */
    public static final C20239u m93950b(String str) {
        str.getClass();
        return m93951c(str, 10);
    }

    /* JADX INFO: renamed from: c */
    public static final C20239u m93951c(String str, int i10) {
        str.getClass();
        C20241w c20241wM93954f = m93954f(str, i10);
        if (c20241wM93954f == null) {
            return null;
        }
        int iM95657f = c20241wM93954f.m95657f();
        if (Integer.compareUnsigned(iM95657f, C20241w.m95653b(255)) > 0) {
            return null;
        }
        return C20239u.m95629a(C20239u.m95630b((byte) iM95657f));
    }

    /* JADX INFO: renamed from: d */
    public static final int m93952d(String str) {
        str.getClass();
        C20241w c20241wM93953e = m93953e(str);
        if (c20241wM93953e != null) {
            return c20241wM93953e.m95657f();
        }
        C19604b0.m93801u(str);
        C19620j0.m93943a();
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static final C20241w m93953e(String str) {
        str.getClass();
        return m93954f(str, 10);
    }

    /* JADX INFO: renamed from: f */
    public static final C20241w m93954f(String str, int i10) {
        int i11;
        str.getClass();
        C19601a.m93794a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (C15526s.m79939c(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int iM95653b = C20241w.m95653b(i10);
        int iDivideUnsigned = 119304647;
        while (i11 < length) {
            int iM93795b = C19601a.m93795b(str.charAt(i11), i10);
            if (iM93795b < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i12, iDivideUnsigned) > 0) {
                if (iDivideUnsigned == 119304647) {
                    iDivideUnsigned = Integer.divideUnsigned(-1, iM95653b);
                    if (Integer.compareUnsigned(i12, iDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            int iM95653b2 = C20241w.m95653b(i12 * iM95653b);
            int iM95653b3 = C20241w.m95653b(C20241w.m95653b(iM93795b) + iM95653b2);
            if (Integer.compareUnsigned(iM95653b3, iM95653b2) < 0) {
                return null;
            }
            i11++;
            i12 = iM95653b3;
        }
        return C20241w.m95652a(i12);
    }

    /* JADX INFO: renamed from: g */
    public static final long m93955g(String str) {
        str.getClass();
        C20243y c20243yM93956h = m93956h(str);
        if (c20243yM93956h != null) {
            return c20243yM93956h.m95680f();
        }
        C19604b0.m93801u(str);
        C19620j0.m93943a();
        return 0L;
    }

    /* JADX INFO: renamed from: h */
    public static final C20243y m93956h(String str) {
        str.getClass();
        return m93957i(str, 10);
    }

    /* JADX INFO: renamed from: i */
    public static final C20243y m93957i(String str, int i10) {
        str.getClass();
        C19601a.m93794a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (C15526s.m79939c(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jM95676b = C20243y.m95676b(i10);
        long j10 = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i11 < length) {
            int iM93795b = C19601a.m93795b(str.charAt(i11), i10);
            if (iM93795b < 0) {
                return null;
            }
            if (Long.compareUnsigned(j10, jDivideUnsigned) > 0) {
                if (jDivideUnsigned == 512409557603043100L) {
                    jDivideUnsigned = Long.divideUnsigned(-1L, jM95676b);
                    if (Long.compareUnsigned(j10, jDivideUnsigned) > 0) {
                    }
                }
                return null;
            }
            long jM95676b2 = C20243y.m95676b(j10 * jM95676b);
            long jM95676b3 = C20243y.m95676b(C20243y.m95676b(((long) C20241w.m95653b(iM93795b)) & 4294967295L) + jM95676b2);
            if (Long.compareUnsigned(jM95676b3, jM95676b2) < 0) {
                return null;
            }
            i11++;
            j10 = jM95676b3;
        }
        return C20243y.m95675a(j10);
    }

    /* JADX INFO: renamed from: j */
    public static final short m93958j(String str) {
        str.getClass();
        C20215b0 c20215b0M93959k = m93959k(str);
        if (c20215b0M93959k != null) {
            return c20215b0M93959k.m95578f();
        }
        C19604b0.m93801u(str);
        C19620j0.m93943a();
        return (short) 0;
    }

    /* JADX INFO: renamed from: k */
    public static final C20215b0 m93959k(String str) {
        str.getClass();
        return m93960l(str, 10);
    }

    /* JADX INFO: renamed from: l */
    public static final C20215b0 m93960l(String str, int i10) {
        str.getClass();
        C20241w c20241wM93954f = m93954f(str, i10);
        if (c20241wM93954f == null) {
            return null;
        }
        int iM95657f = c20241wM93954f.m95657f();
        if (Integer.compareUnsigned(iM95657f, C20241w.m95653b(65535)) > 0) {
            return null;
        }
        return C20215b0.m95573a(C20215b0.m95574b((short) iM95657f));
    }
}
