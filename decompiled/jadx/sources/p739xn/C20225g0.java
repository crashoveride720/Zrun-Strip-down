package p739xn;

import kotlin.jvm.internal.C15526s;
import p687vo.C19601a;

/* JADX INFO: renamed from: xn.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20225g0 {
    /* JADX INFO: renamed from: a */
    public static final int m95600a(int i10, int i11) {
        return C15526s.m79939c(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: b */
    public static final int m95601b(long j10, long j11) {
        return C15526s.m79940d(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static final String m95602c(long j10, int i10) {
        if (j10 >= 0) {
            String string = Long.toString(j10, C19601a.m93794a(i10));
            string.getClass();
            return string;
        }
        long j11 = i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        StringBuilder sb2 = new StringBuilder();
        String string2 = Long.toString(j12, C19601a.m93794a(i10));
        string2.getClass();
        sb2.append(string2);
        String string3 = Long.toString(j13, C19601a.m93794a(i10));
        string3.getClass();
        sb2.append(string3);
        return sb2.toString();
    }
}
