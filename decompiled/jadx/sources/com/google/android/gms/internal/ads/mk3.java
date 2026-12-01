package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class mk3 implements r95 {

    /* JADX INFO: renamed from: a */
    public static final r95 f52666a = new mk3();

    @Override // com.google.android.gms.internal.ads.r95
    /* JADX INFO: renamed from: a */
    public final boolean mo46219a(int i10) {
        nk3 nk3Var;
        if (i10 != 1) {
            nk3Var = i10 != 2 ? null : nk3.BLOCKED_REASON_BACKGROUND;
        } else {
            nk3Var = nk3.BLOCKED_REASON_UNKNOWN;
        }
        return nk3Var != null;
    }
}
