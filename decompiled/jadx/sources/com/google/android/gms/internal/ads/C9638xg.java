package com.google.android.gms.internal.ads;

import com.artillery.ctc.uitls.MemoryConstants;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xg */
/* JADX INFO: loaded from: classes4.dex */
public final class C9638xg {

    /* JADX INFO: renamed from: a */
    public final int f59715a;

    public C9638xg(int i10, int i11) {
        this.f59715a = i11;
    }

    /* JADX INFO: renamed from: a */
    public final int m57825a() {
        int i10 = this.f59715a;
        if (i10 == 2) {
            return 10;
        }
        if (i10 == 5) {
            return 11;
        }
        if (i10 == 29) {
            return 12;
        }
        if (i10 == 42) {
            return 16;
        }
        if (i10 != 22) {
            return i10 != 23 ? 0 : 15;
        }
        return MemoryConstants.f12967GB;
    }
}
