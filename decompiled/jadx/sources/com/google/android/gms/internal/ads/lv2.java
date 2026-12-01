package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes4.dex */
public final class lv2 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f52243a;

    /* JADX INFO: renamed from: b */
    public final bi5 f52244b;

    /* JADX INFO: renamed from: c */
    public final bi5 f52245c;

    public lv2(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f52243a = bi5Var;
        this.f52244b = bi5Var2;
        this.f52245c = bi5Var3;
    }

    /* JADX INFO: renamed from: b */
    public static lv2 m52474b(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new lv2(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final jv2 mo45900p() {
        return new jv2((ApplicationInfo) this.f52243a.mo45900p(), (PackageInfo) this.f52244b.mo45900p(), ((uy0) this.f52245c).m56801a());
    }
}
