package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.w */
/* JADX INFO: loaded from: classes4.dex */
public final class C9583w implements Comparable {

    /* JADX INFO: renamed from: a */
    public final boolean f58832a;

    /* JADX INFO: renamed from: b */
    public final boolean f58833b;

    public C9583w(lv5 lv5Var, int i10) {
        this.f58832a = 1 == (lv5Var.f52270e & 1);
        this.f58833b = kn5.m51867r(i10, false);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C9583w c9583w) {
        return y84.m58160f().mo57285d(this.f58833b, c9583w.f58833b).mo57285d(this.f58832a, c9583w.f58832a).mo57286e();
    }
}
