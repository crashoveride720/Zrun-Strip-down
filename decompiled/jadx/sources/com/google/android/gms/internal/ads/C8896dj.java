package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dj */
/* JADX INFO: loaded from: classes4.dex */
public class C8896dj extends IOException {

    /* JADX INFO: renamed from: a */
    public final boolean f45973a;

    /* JADX INFO: renamed from: b */
    public final int f45974b;

    public C8896dj(String str, Throwable th2, boolean z10, int i10) {
        super(str, th2);
        this.f45973a = z10;
        this.f45974b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C8896dj m48236a(String str, Throwable th2) {
        return new C8896dj(str, th2, true, 0);
    }

    /* JADX INFO: renamed from: b */
    public static C8896dj m48237b(String str, Throwable th2) {
        return new C8896dj(str, th2, true, 1);
    }

    /* JADX INFO: renamed from: c */
    public static C8896dj m48238c(String str) {
        return new C8896dj(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        String strConcat = message != null ? message.concat(" ") : "";
        boolean z10 = this.f45973a;
        int i10 = this.f45974b;
        StringBuilder sb2 = new StringBuilder(strConcat.length() + 20 + String.valueOf(z10).length() + 11 + String.valueOf(i10).length() + 1);
        sb2.append(strConcat);
        sb2.append("{contentIsMalformed=");
        sb2.append(z10);
        sb2.append(", dataType=");
        sb2.append(i10);
        sb2.append("}");
        return sb2.toString();
    }
}
