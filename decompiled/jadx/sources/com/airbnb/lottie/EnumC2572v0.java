package com.airbnb.lottie;

/* JADX INFO: renamed from: com.airbnb.lottie.v0 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2572v0 {
    AUTOMATIC,
    HARDWARE,
    SOFTWARE;

    /* JADX INFO: renamed from: b */
    public boolean m10928b(int i10, boolean z10, int i11) {
        int iOrdinal = ordinal();
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal != 2) {
            return (z10 && i10 < 28) || i11 > 4 || i10 <= 25;
        }
        return true;
    }
}
