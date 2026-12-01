package com.google.android.gms.internal.ads;

import java.security.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public final class cz4 {

    /* JADX INFO: renamed from: c */
    public static final cz4 f45628c = new cz4("NIST_P256", pp4.f54589a);

    /* JADX INFO: renamed from: d */
    public static final cz4 f45629d = new cz4("NIST_P384", pp4.f54590b);

    /* JADX INFO: renamed from: e */
    public static final cz4 f45630e = new cz4("NIST_P521", pp4.f54591c);

    /* JADX INFO: renamed from: a */
    public final String f45631a;

    /* JADX INFO: renamed from: b */
    public final ECParameterSpec f45632b;

    public cz4(String str, ECParameterSpec eCParameterSpec) {
        this.f45631a = str;
        this.f45632b = eCParameterSpec;
    }

    /* JADX INFO: renamed from: a */
    public final ECParameterSpec m47993a() {
        return this.f45632b;
    }

    public final String toString() {
        return this.f45631a;
    }
}
