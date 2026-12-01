package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class x13 implements ff4 {
    public x13(a23 a23Var) {
        Objects.requireNonNull(a23Var);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        C21183m1.m98902k("Notification of cache hit failed.");
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void mo46077b(@NullableDecl Object obj) {
        C21183m1.m98902k("Notification of cache hit successful.");
    }
}
