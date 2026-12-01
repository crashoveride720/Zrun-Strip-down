package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class hf4 {

    /* JADX INFO: renamed from: a */
    public final boolean f49246a;

    /* JADX INFO: renamed from: b */
    public final m94 f49247b;

    public /* synthetic */ hf4(boolean z10, m94 m94Var, byte[] bArr) {
        this.f49246a = z10;
        this.f49247b = m94Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m50329a(Callable callable, Executor executor) {
        return new ve4(this.f49247b, this.f49246a, executor, callable);
    }
}
