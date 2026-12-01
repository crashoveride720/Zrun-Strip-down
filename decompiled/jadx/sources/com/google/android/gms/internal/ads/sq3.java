package com.google.android.gms.internal.ads;

import android.os.Build;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class sq3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f56550a;

    /* JADX INFO: renamed from: b */
    public final bi5 f56551b;

    public sq3(bi5 bi5Var, bi5 bi5Var2) {
        this.f56550a = bi5Var;
        this.f56551b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static sq3 m55803a(bi5 bi5Var, bi5 bi5Var2) {
        return new sq3(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        ExecutorService executorService = (ExecutorService) this.f56550a.mo45900p();
        np3 np3Var = (np3) this.f56551b.mo45900p();
        String str = Build.VERSION.RELEASE;
        String str2 = Build.MODEL;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 30 + String.valueOf(str2).length() + 1);
        sb2.append("Mozilla/5.0 (Linux; Android ");
        sb2.append(str);
        sb2.append("; ");
        sb2.append(str2);
        sb2.append(")");
        return new xq3(executorService, sb2.toString(), np3Var.m53553K0());
    }
}
