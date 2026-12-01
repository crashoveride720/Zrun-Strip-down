package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public interface kn5 {
    /* JADX INFO: renamed from: r */
    static boolean m51867r(int i10, boolean z10) {
        int i11 = i10 & 7;
        if (i11 != 4) {
            return z10 && i11 == 3;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    String mo45976c();

    /* JADX INFO: renamed from: g */
    int mo47995g(lv5 lv5Var) throws lj5;

    /* JADX INFO: renamed from: k */
    int mo50788k();

    /* JADX INFO: renamed from: m */
    int mo51868m() throws lj5;

    /* JADX INFO: renamed from: w */
    default void mo51869w() {
    }

    /* JADX INFO: renamed from: x */
    default void mo51870x(jn5 jn5Var) {
    }
}
