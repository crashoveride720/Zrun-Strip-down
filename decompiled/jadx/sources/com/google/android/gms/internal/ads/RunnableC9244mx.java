package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mx */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC9244mx implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f52907a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9394qx f52908b;

    public RunnableC9244mx(C9394qx c9394qx, View view) {
        this.f52907a = view;
        Objects.requireNonNull(c9394qx);
        this.f52908b = c9394qx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f52908b.m54879b(this.f52907a);
    }
}
