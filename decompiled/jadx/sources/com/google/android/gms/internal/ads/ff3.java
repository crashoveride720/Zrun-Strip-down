package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ff3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zze f47538a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ of3 f47539b;

    public ff3(of3 of3Var, zze zzeVar) {
        this.f47538a = zzeVar;
        Objects.requireNonNull(of3Var);
        this.f47539b = of3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f47539b.m53865j(this.f47538a);
    }
}
