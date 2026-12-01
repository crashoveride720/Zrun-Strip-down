package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import p743y0.C20363a;

/* JADX INFO: loaded from: classes4.dex */
public final class iu1 implements lf1 {

    /* JADX INFO: renamed from: a */
    public final gs1 f50080a;

    /* JADX INFO: renamed from: b */
    public final ls1 f50081b;

    /* JADX INFO: renamed from: c */
    public final Executor f50082c;

    /* JADX INFO: renamed from: d */
    public final Executor f50083d;

    public iu1(gs1 gs1Var, ls1 ls1Var, Executor executor, Executor executor2) {
        this.f50080a = gs1Var;
        this.f50081b = ls1Var;
        this.f50082c = executor;
        this.f50083d = executor2;
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        if (this.f50081b.mo51936d()) {
            gs1 gs1Var = this.f50080a;
            ye2 ye2VarM49932z = gs1Var.m49932z();
            if (ye2VarM49932z == null && gs1Var.m49930x() != null && ((Boolean) C19327a0.m93451c().m58502d(b40.f43425E6)).booleanValue()) {
                InterfaceFutureC16850n interfaceFutureC16850nM49930x = gs1Var.m49930x();
                qq0 qq0VarM49931y = gs1Var.m49931y();
                if (interfaceFutureC16850nM49930x == null || qq0VarM49931y == null) {
                    return;
                }
                jf4.m51336s(jf4.m51335r(interfaceFutureC16850nM49930x, qq0VarM49931y), new gu1(this), this.f50083d);
                return;
            }
            if (ye2VarM49932z != null) {
                sv0 sv0VarM49929w = gs1Var.m49929w();
                sv0 sv0VarM49926t = gs1Var.m49926t();
                if (sv0VarM49929w == null) {
                    sv0VarM49929w = sv0VarM49926t == null ? null : sv0VarM49926t;
                }
                if (sv0VarM49929w != null) {
                    m50902a(sv0VarM49929w);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void m50902a(final sv0 sv0Var) {
        this.f50082c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.hu1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                sv0Var.mo54430i("onSdkImpression", new C20363a());
            }
        });
    }
}
