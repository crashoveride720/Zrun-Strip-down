package com.google.android.gms.internal.ads;

import p643tp.C18913a;

/* JADX INFO: loaded from: classes4.dex */
public final class ad4 {
    /* JADX INFO: renamed from: a */
    public static long m46201a(String str, long j10) {
        if (j10 >= 0) {
            return j10;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 17);
        sb2.append(str);
        sb2.append(" (");
        sb2.append(j10);
        sb2.append(") must be >= 0");
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    public static void m46202b(boolean z10) {
        if (z10) {
            return;
        }
        C18913a.m91905a("mode was UNNECESSARY, but rounding was necessary");
    }
}
