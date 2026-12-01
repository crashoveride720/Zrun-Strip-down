package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class tg3 {
    /* JADX INFO: renamed from: a */
    public static boolean m56131a(int i10, int i11) {
        if ((i10 >> 18) == 0) {
            return i10 == 0 || Integer.bitCount(i10) == i11;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m56132b(int i10) {
        if (i10 == 0) {
            return -1;
        }
        return i10 << 2;
    }
}
