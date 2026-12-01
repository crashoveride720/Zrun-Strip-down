package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class na2 {

    /* JADX INFO: renamed from: a */
    public final ly0 f53222a;

    /* JADX INFO: renamed from: b */
    public final Context f53223b;

    /* JADX INFO: renamed from: c */
    public final Executor f53224c;

    public na2(ly0 ly0Var, Context context, Executor executor) {
        this.f53222a = ly0Var;
        this.f53223b = context;
        this.f53224c = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m53337a() {
        this.f53224c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ma2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f52510a.m53338b();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m53338b() {
        pa2 pa2VarMo46777p = this.f53222a.mo46777p();
        pa2VarMo46777p.mo54200h(this.f53223b);
        pa2VarMo46777p.mo54201k().mo54643k().m56445a();
    }
}
