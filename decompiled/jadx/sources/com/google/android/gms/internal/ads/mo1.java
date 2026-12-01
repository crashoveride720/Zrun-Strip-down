package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import p756yd.BinderC20655x;

/* JADX INFO: loaded from: classes4.dex */
public class mo1 {

    /* JADX INFO: renamed from: a */
    public final yp1 f52769a;

    /* JADX INFO: renamed from: b */
    public final sv0 f52770b;

    public mo1(yp1 yp1Var, sv0 sv0Var) {
        this.f52769a = yp1Var;
        this.f52770b = sv0Var;
    }

    /* JADX INFO: renamed from: a */
    public final yp1 m53044a() {
        return this.f52769a;
    }

    /* JADX INFO: renamed from: b */
    public final sv0 m53045b() {
        return this.f52770b;
    }

    /* JADX INFO: renamed from: c */
    public final View m53046c() {
        sv0 sv0Var = this.f52770b;
        if (sv0Var != null) {
            return sv0Var.mo54453x();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final View m53047d() {
        sv0 sv0Var = this.f52770b;
        if (sv0Var == null) {
            return null;
        }
        return sv0Var.mo54453x();
    }

    /* JADX INFO: renamed from: e */
    public Set mo48759e(ed1 ed1Var) {
        return Collections.singleton(new ym1(ed1Var, kq0.f51524h));
    }

    /* JADX INFO: renamed from: f */
    public Set mo48760f(ed1 ed1Var) {
        return Collections.singleton(new ym1(ed1Var, kq0.f51524h));
    }

    /* JADX INFO: renamed from: g */
    public final ym1 m53048g(Executor executor) {
        final sv0 sv0Var = this.f52770b;
        return new ym1(new sj1() { // from class: com.google.android.gms.internal.ads.ko1
            @Override // com.google.android.gms.internal.ads.sj1
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ void mo46055k() {
                BinderC20655x binderC20655xMo54404P;
                sv0 sv0Var2 = sv0Var;
                if (sv0Var2 == null || (binderC20655xMo54404P = sv0Var2.mo54404P()) == null) {
                    return;
                }
                binderC20655xMo54404P.m97248k();
            }
        }, executor);
    }
}
