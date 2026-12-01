package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class pg3 {

    /* JADX INFO: renamed from: a */
    public final String f54478a;

    /* JADX INFO: renamed from: b */
    public final String f54479b;

    public pg3(String str, String str2) {
        this.f54478a = str;
        this.f54479b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static pg3 m54260a(String str, String str2) {
        si3.m55720c(str, "Name is null or empty");
        si3.m55720c(str2, "Version is null or empty");
        return new pg3(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public final String m54261b() {
        return this.f54478a;
    }

    /* JADX INFO: renamed from: c */
    public final String m54262c() {
        return this.f54479b;
    }
}
