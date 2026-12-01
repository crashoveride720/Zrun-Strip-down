package com.google.android.gms.internal.ads;

import java.util.Objects;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class yn0 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceFutureC16850n f60369a;

    public yn0(do0 do0Var, InterfaceFutureC16850n interfaceFutureC16850n) {
        this.f60369a = interfaceFutureC16850n;
        Objects.requireNonNull(do0Var);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        do0.f46074l.remove(this.f60369a);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        do0.f46074l.remove(this.f60369a);
    }
}
