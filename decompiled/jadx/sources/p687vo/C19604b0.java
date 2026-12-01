package p687vo;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: vo.b0 */
/* JADX INFO: loaded from: classes5.dex */
public class C19604b0 extends C19602a0 {
    /* JADX INFO: renamed from: u */
    public static final Void m93801u(String str) {
        str.getClass();
        throw new NumberFormatException("Invalid number format: '" + str + '\'');
    }

    /* JADX INFO: renamed from: v */
    public static Integer m93802v(String str) {
        str.getClass();
        return m93803w(str, 10);
    }

    /* JADX INFO: renamed from: w */
    public static Integer m93803w(String str, int i10) {
        boolean z10;
        int i11;
        int i12;
        str.getClass();
        C19601a.m93794a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i13 = 0;
        char cCharAt = str.charAt(0);
        int i14 = -2147483647;
        if (C15526s.m79939c(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z10 = false;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                i14 = Integer.MIN_VALUE;
                z10 = true;
            }
        } else {
            z10 = false;
            i11 = 0;
        }
        int i15 = -59652323;
        while (i11 < length) {
            int iM93795b = C19601a.m93795b(str.charAt(i11), i10);
            if (iM93795b < 0) {
                return null;
            }
            if ((i13 < i15 && (i15 != -59652323 || i13 < (i15 = i14 / i10))) || (i12 = i13 * i10) < i14 + iM93795b) {
                return null;
            }
            i13 = i12 - iM93795b;
            i11++;
        }
        return z10 ? Integer.valueOf(i13) : Integer.valueOf(-i13);
    }

    /* JADX INFO: renamed from: x */
    public static Long m93804x(String str) {
        str.getClass();
        return m93805y(str, 10);
    }

    /* JADX INFO: renamed from: y */
    public static final Long m93805y(String str, int i10) {
        boolean z10;
        str.getClass();
        C19601a.m93794a(i10);
        int length = str.length();
        Long l10 = null;
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        long j10 = -9223372036854775807L;
        if (C15526s.m79939c(cCharAt, 48) < 0) {
            z10 = true;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '+') {
                z10 = false;
                i11 = 1;
            } else {
                if (cCharAt != '-') {
                    return null;
                }
                j10 = Long.MIN_VALUE;
                i11 = 1;
            }
        } else {
            z10 = false;
        }
        long j11 = 0;
        long j12 = -256204778801521550L;
        while (i11 < length) {
            int iM93795b = C19601a.m93795b(str.charAt(i11), i10);
            if (iM93795b < 0) {
                return l10;
            }
            if (j11 < j12) {
                if (j12 != -256204778801521550L) {
                    return l10;
                }
                j12 = j10 / ((long) i10);
                if (j11 < j12) {
                    return l10;
                }
            }
            Long l11 = l10;
            int i12 = i11;
            long j13 = j11 * ((long) i10);
            long j14 = iM93795b;
            if (j13 < j10 + j14) {
                return l11;
            }
            j11 = j13 - j14;
            i11 = i12 + 1;
            l10 = l11;
        }
        return z10 ? Long.valueOf(j11) : Long.valueOf(-j11);
    }
}
