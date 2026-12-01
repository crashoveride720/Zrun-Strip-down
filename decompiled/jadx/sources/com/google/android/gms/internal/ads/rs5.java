package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class rs5 extends Exception {

    /* JADX INFO: renamed from: a */
    public final int f55789a;

    /* JADX INFO: renamed from: b */
    public final boolean f55790b;

    /* JADX INFO: renamed from: c */
    public final lv5 f55791c;

    public rs5(int i10, lv5 lv5Var, boolean z10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 25);
        sb2.append("AudioTrack write failed: ");
        sb2.append(i10);
        super(sb2.toString());
        this.f55790b = z10;
        this.f55789a = i10;
        this.f55791c = lv5Var;
    }
}
