package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class c82 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f45178a;

    public c82(bi5 bi5Var) {
        this.f45178a = bi5Var;
    }

    /* JADX INFO: renamed from: b */
    public static c82 m47676b(bi5 bi5Var) {
        return new c82(bi5Var);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String mo45900p() {
        String packageName = ((uy0) this.f45178a).m56801a().getPackageName();
        ai5.m46273b(packageName);
        return packageName;
    }
}
