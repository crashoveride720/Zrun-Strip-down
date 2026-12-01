package p627sp;

import p614rp.C18256v0;

/* JADX INFO: renamed from: sp.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C18532f {
    /* JADX INFO: renamed from: a */
    public static final int m89872a(int[] iArr, int i10, int i11, int i12) {
        iArr.getClass();
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m89873b(C18256v0 c18256v0, int i10) {
        c18256v0.getClass();
        int iM89872a = m89872a(c18256v0.m88794N(), i10 + 1, 0, c18256v0.m88795O().length);
        return iM89872a >= 0 ? iM89872a : ~iM89872a;
    }
}
