package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class ji4 implements ch4 {
    @Override // com.google.android.gms.internal.ads.ch4
    /* JADX INFO: renamed from: a */
    public final Object mo47782a(Class cls) {
        if (cls.equals(di4.class)) {
            return cls.cast(li4.f52013a);
        }
        if (!cls.equals(cs4.class) || xo4.f59829a.mo57495k()) {
            return null;
        }
        return cls.cast(new ii4(this));
    }

    @Override // com.google.android.gms.internal.ads.ch4
    /* JADX INFO: renamed from: b */
    public final Object mo47783b(th4 th4Var, Class cls) throws GeneralSecurityException {
        return xq4.m57946a().m57950e(th4Var, cls);
    }
}
