package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class qr4 {

    /* JADX INFO: renamed from: a */
    public final Class f55124a;

    /* JADX INFO: renamed from: b */
    public final Class f55125b;

    public /* synthetic */ qr4(Class cls, Class cls2, byte[] bArr) {
        this.f55124a = cls;
        this.f55125b = cls2;
    }

    /* JADX INFO: renamed from: d */
    public static qr4 m54806d(pr4 pr4Var, Class cls, Class cls2) {
        return new nr4(cls, cls2, pr4Var);
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo53614a(gh4 gh4Var) throws GeneralSecurityException;

    /* JADX INFO: renamed from: b */
    public final Class m54807b() {
        return this.f55124a;
    }

    /* JADX INFO: renamed from: c */
    public final Class m54808c() {
        return this.f55125b;
    }
}
