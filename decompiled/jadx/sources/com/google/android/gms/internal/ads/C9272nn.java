package com.google.android.gms.internal.ads;

import java.util.Comparator;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.nn */
/* JADX INFO: loaded from: classes4.dex */
public final class C9272nn implements Comparator {

    /* JADX INFO: renamed from: a */
    public final boolean f53426a;

    public C9272nn(boolean z10) {
        this.f53426a = z10;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparator comparatorM56866a;
        Object objM55166n;
        Object objM55166n2;
        int[] iArr = {446703183, 1862618146, 1081639777, -1087935358, -803036955, 1104011716, 5522510, 2017461929, 496612959};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        int i18 = i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15);
        int i19 = i17 % 496612959;
        C9421rn c9421rn = (C9421rn) obj;
        C9421rn c9421rn2 = (C9421rn) obj2;
        int i20 = c9421rn.f55710g;
        if (i20 != c9421rn2.f55710g) {
            C18246q0.m88765a();
            return 0;
        }
        int i21 = i19 ^ i18;
        try {
            if (i20 == 0) {
                throw null;
            }
            switch (i20 + i21) {
                case 0:
                    return 0;
                case 1:
                    if (this.f53426a) {
                        return c9421rn.m55164l() != c9421rn2.m55164l() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 2:
                    return Long.compare(c9421rn.m55165m(), c9421rn2.m55165m());
                case 3:
                    comparatorM56866a = C9532um.f58011c;
                    objM55166n = c9421rn.m55166n();
                    objM55166n2 = c9421rn2.m55166n();
                    break;
                case 4:
                    objM55166n = c9421rn.m55167o();
                    objM55166n2 = c9421rn2.m55167o();
                    comparatorM56866a = v84.m56866a(this);
                    break;
                case 5:
                    if (this.f53426a) {
                        return c9421rn.m55168p() != c9421rn2.m55168p() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 6:
                    return Double.compare(c9421rn.m55169q(), c9421rn2.m55169q());
                default:
                    return 0;
            }
            return comparatorM56866a.compare(objM55166n, objM55166n2);
        } catch (C9309on e10) {
            throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e10);
        }
    }
}
