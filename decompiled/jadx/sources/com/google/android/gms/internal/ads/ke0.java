package com.google.android.gms.internal.ads;

import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ke0 implements uq0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ af0 f51343a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xa3 f51344b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ bf0 f51345c;

    public ke0(bf0 bf0Var, af0 af0Var, xa3 xa3Var) {
        this.f51343a = af0Var;
        this.f51344b = xa3Var;
        Objects.requireNonNull(bf0Var);
        this.f51345c = bf0Var;
    }

    @Override // com.google.android.gms.internal.ads.uq0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo51783a(Object obj) {
        C21183m1.m98902k("loadNewJavascriptEngine (success): Trying to acquire lock");
        bf0 bf0Var = this.f51345c;
        synchronized (bf0Var.m46946g()) {
            try {
                C21183m1.m98902k("loadNewJavascriptEngine (success): Lock acquired");
                bf0Var.m46951l(0);
                if (bf0Var.m46948i() != null && this.f51343a != bf0Var.m46948i()) {
                    C21183m1.m98902k("New JS engine is loaded, marking previous one as destroyable.");
                    bf0Var.m46948i().m46214i();
                }
                bf0Var.m46949j(this.f51343a);
                if (((Boolean) x50.f59553d.m53280e()).booleanValue() && bf0Var.m46947h() != null) {
                    kb3 kb3VarM46947h = bf0Var.m46947h();
                    xa3 xa3Var = this.f51344b;
                    xa3Var.mo48168a(true);
                    kb3VarM46947h.m51761b(xa3Var.mo48167M0());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C21183m1.m98902k("loadNewJavascriptEngine (success): Lock released");
    }
}
