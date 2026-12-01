package com.google.android.gms.internal.ads;

import java.io.File;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wr */
/* JADX INFO: loaded from: classes4.dex */
public final class C9612wr implements il3 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ oj3 f59254a;

    public C9612wr(C9686yr c9686yr, oj3 oj3Var) {
        this.f59254a = oj3Var;
        Objects.requireNonNull(c9686yr);
    }

    @Override // com.google.android.gms.internal.ads.il3
    /* JADX INFO: renamed from: a */
    public final boolean mo50758a(File file) {
        try {
            return this.f59254a.m53907a(file);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
