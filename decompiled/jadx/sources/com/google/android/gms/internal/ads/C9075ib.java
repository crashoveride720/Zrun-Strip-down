package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ib */
/* JADX INFO: loaded from: classes4.dex */
public final class C9075ib implements InterfaceC9071i7 {

    /* JADX INFO: renamed from: a */
    public final int f49819a;

    /* JADX INFO: renamed from: b */
    public final long f49820b;

    /* JADX INFO: renamed from: c */
    public final int f49821c;

    public C9075ib(int i10, long j10, int i11) {
        this.f49819a = i10;
        this.f49820b = j10;
        this.f49821c = i11;
    }

    public final String toString() {
        String strM52706a = m93.m52706a(this.f49819a);
        int length = strM52706a.length();
        long j10 = this.f49820b;
        int length2 = String.valueOf(j10).length();
        int i10 = this.f49821c;
        StringBuilder sb2 = new StringBuilder(length + 29 + length2 + 16 + String.valueOf(i10).length() + 1);
        sb2.append("AtomSizeTooSmall{type=");
        sb2.append(strM52706a);
        sb2.append(", size=");
        sb2.append(j10);
        sb2.append(", minHeaderSize=");
        sb2.append(i10);
        sb2.append("}");
        return sb2.toString();
    }
}
