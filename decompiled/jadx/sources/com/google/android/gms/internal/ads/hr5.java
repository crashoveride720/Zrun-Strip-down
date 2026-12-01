package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class hr5 extends Exception {

    /* JADX INFO: renamed from: a */
    public final int f49442a;

    /* JADX INFO: renamed from: b */
    public final boolean f49443b;

    public hr5(int i10, boolean z10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 26);
        sb2.append("AudioOutput write failed: ");
        sb2.append(i10);
        super(sb2.toString());
        this.f49443b = z10;
        this.f49442a = i10;
    }
}
