package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final class ll5 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f52078a;

    /* JADX INFO: renamed from: b */
    public final IntConsumer f52079b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ml5 f52080c;

    public /* synthetic */ ll5(ml5 ml5Var, Context context, byte[] bArr) {
        Objects.requireNonNull(ml5Var);
        this.f52080c = ml5Var;
        this.f52078a = new WeakReference(context);
        IntConsumer intConsumer = new IntConsumer() { // from class: com.google.android.gms.internal.ads.hl5
            @Override // java.util.function.IntConsumer
            public final /* synthetic */ void accept(int i10) {
                ml5 ml5Var2 = this.f49343a.f52080c;
                if (ml5Var2.m52894U()) {
                    return;
                }
                ml5Var2.m52874J(1, 19, Integer.valueOf(i10));
            }
        };
        this.f52079b = intConsumer;
        final m12 m12VarMo49555a = ml5Var.m52882N().mo49555a(ml5Var.m52880M(), null);
        Objects.requireNonNull(m12VarMo49555a);
        context.registerDeviceIdChangeListener(new Executor() { // from class: com.google.android.gms.internal.ads.il5
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
                m12VarMo49555a.mo50593i(runnable);
            }
        }, intConsumer);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m52354a() {
        Context context = (Context) this.f52078a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.f52079b);
    }
}
