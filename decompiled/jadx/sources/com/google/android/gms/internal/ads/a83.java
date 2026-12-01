package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class a83 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ d83 f42629a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ f83 f42630b;

    public a83(f83 f83Var, d83 d83Var) {
        this.f42629a = d83Var;
        Objects.requireNonNull(f83Var);
        this.f42630b = f83Var;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        f83 f83Var = this.f42630b;
        synchronized (f83Var) {
            f83Var.m49138f(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        f83 f83Var = this.f42630b;
        synchronized (f83Var) {
            try {
                f83Var.m49138f(null);
                f83Var.m49137e().addFirst(this.f42629a);
                if (f83Var.m49139g() == 1) {
                    f83Var.m49136d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
