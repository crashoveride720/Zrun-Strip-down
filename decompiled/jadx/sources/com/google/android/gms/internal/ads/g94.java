package com.google.android.gms.internal.ads;

import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g94 {
    /* JADX INFO: renamed from: b */
    public static int m49661b(int i10, int i11) {
        if (i11 < 0) {
            C16412h0.m82600a("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i11 <= i10) {
            return i10;
        }
        int i12 = i10 + (i10 >> 1) + 1;
        if (i12 < i11) {
            int iHighestOneBit = Integer.highestOneBit(i11 - 1);
            i12 = iHighestOneBit + iHighestOneBit;
        }
        if (i12 < 0) {
            return Integer.MAX_VALUE;
        }
        return i12;
    }

    /* JADX INFO: renamed from: a */
    public abstract g94 mo49662a(Object obj);
}
