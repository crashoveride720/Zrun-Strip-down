package p354go;

import p490n6.C16412h0;

/* JADX INFO: renamed from: go.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14074c {
    /* JADX INFO: renamed from: a */
    public static final int m74041a(int i10, int i11, int i12) {
        return m74043c(m74043c(i10, i12) - m74043c(i11, i12), i12);
    }

    /* JADX INFO: renamed from: b */
    public static final int m74042b(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 < i11) {
                return i11 - m74041a(i11, i10, i12);
            }
        } else {
            if (i12 >= 0) {
                C16412h0.m82600a("Step is zero.");
                return 0;
            }
            if (i10 > i11) {
                return i11 + m74041a(i10, i11, -i12);
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static final int m74043c(int i10, int i11) {
        int i12 = i10 % i11;
        return i12 >= 0 ? i12 : i12 + i11;
    }
}
