package com.google.android.gms.internal.ads;

import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class le0 implements sq0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ af0 f51953a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xa3 f51954b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bf0 f51955c;

    public le0(bf0 bf0Var, af0 af0Var, xa3 xa3Var) {
        this.f51953a = af0Var;
        this.f51954b = xa3Var;
        Objects.requireNonNull(bf0Var);
        this.f51955c = bf0Var;
    }

    @Override // com.google.android.gms.internal.ads.sq0
    /* JADX INFO: renamed from: k */
    public final void mo52275k() {
        C21183m1.m98902k("loadNewJavascriptEngine (failure): Trying to acquire lock");
        bf0 bf0Var = this.f51955c;
        synchronized (bf0Var.m46946g()) {
            try {
                C21183m1.m98902k("loadNewJavascriptEngine (failure): Lock acquired");
                bf0Var.m46951l(1);
                C21183m1.m98902k("Failed loading new engine. Marking new engine destroyable.");
                this.f51953a.m46214i();
                if (((Boolean) x50.f59553d.m53280e()).booleanValue() && bf0Var.m46947h() != null) {
                    kb3 kb3VarM46947h = bf0Var.m46947h();
                    xa3 xa3Var = this.f51954b;
                    xa3Var.mo48166L("Failed loading new engine");
                    xa3Var.mo48168a(false);
                    kb3VarM46947h.m51761b(xa3Var.mo48167M0());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C21183m1.m98902k("loadNewJavascriptEngine (failure): Lock released");
    }
}
