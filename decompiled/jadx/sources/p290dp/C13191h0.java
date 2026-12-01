package p290dp;

import p687vo.C19604b0;

/* JADX INFO: renamed from: dp.h0 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C13191h0 {
    /* JADX INFO: renamed from: a */
    public static final int m70858a(String str, int i10, int i11, int i12) {
        return (int) C13187f0.m70849c(str, i10, i11, i12);
    }

    /* JADX INFO: renamed from: b */
    public static final long m70859b(String str, long j10, long j11, long j12) {
        String strM70850d = C13187f0.m70850d(str);
        if (strM70850d == null) {
            return j10;
        }
        Long lM93804x = C19604b0.m93804x(strM70850d);
        if (lM93804x == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM70850d + '\'').toString());
        }
        long jLongValue = lM93804x.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j11 + ".." + j12 + ", but is '" + jLongValue + '\'').toString());
    }

    /* JADX INFO: renamed from: c */
    public static final String m70860c(String str, String str2) {
        String strM70850d = C13187f0.m70850d(str);
        return strM70850d == null ? str2 : strM70850d;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m70861d(String str, boolean z10) {
        String strM70850d = C13187f0.m70850d(str);
        return strM70850d != null ? Boolean.parseBoolean(strM70850d) : z10;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m70862e(String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i11 = 1;
        }
        if ((i13 & 8) != 0) {
            i12 = Integer.MAX_VALUE;
        }
        return C13187f0.m70848b(str, i10, i11, i12);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m70863f(String str, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j11 = 1;
        }
        long j13 = j11;
        if ((i10 & 8) != 0) {
            j12 = Long.MAX_VALUE;
        }
        return C13187f0.m70849c(str, j10, j13, j12);
    }
}
