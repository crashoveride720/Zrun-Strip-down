package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ec */
/* JADX INFO: loaded from: classes4.dex */
public final class C8925ec implements InterfaceC9071i7 {

    /* JADX INFO: renamed from: b */
    public static final C8925ec f46866b = new C8925ec(true);

    /* JADX INFO: renamed from: c */
    public static final C8925ec f46867c = new C8925ec(false);

    /* JADX INFO: renamed from: a */
    public final boolean f46868a;

    public C8925ec(boolean z10) {
        this.f46868a = z10;
    }

    public final String toString() {
        boolean z10 = !this.f46868a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(z10).length() + 33);
        sb2.append("IncorrectFragmentation{expected=");
        sb2.append(z10);
        sb2.append("}");
        return sb2.toString();
    }
}
