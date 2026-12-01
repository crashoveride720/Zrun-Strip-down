package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.InputEvent;
import android.view.View;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class ws3 implements fs3 {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f59297a;

    /* JADX INFO: renamed from: b */
    public final lh5 f59298b;

    /* JADX INFO: renamed from: c */
    public final lh5 f59299c;

    /* JADX INFO: renamed from: d */
    public final r14 f59300d;

    /* JADX INFO: renamed from: e */
    public final lh5 f59301e;

    /* JADX INFO: renamed from: f */
    public final gi5 f59302f;

    /* JADX INFO: renamed from: g */
    public final np3 f59303g;

    public ws3(ExecutorService executorService, lh5 lh5Var, lh5 lh5Var2, r14 r14Var, lh5 lh5Var3, gi5 gi5Var, np3 np3Var) {
        this.f59297a = executorService;
        this.f59298b = lh5Var;
        this.f59299c = lh5Var2;
        this.f59300d = r14Var;
        this.f59301e = lh5Var3;
        this.f59302f = gi5Var;
        this.f59303g = np3Var;
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo46668a(Context context) {
        mt3 mt3VarMo49838b = ((mt3) this.f59302f.mo45900p()).mo49838b(context);
        mt3VarMo49838b.mo49837a(this.f59300d.m54915b());
        mt3VarMo49838b.mo49840d(C9572vp.m57061o1());
        mt3VarMo49838b.mo49839c(oq3.QUERY);
        return mt3VarMo49838b.mo49843k().mo50417k().m51953a();
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n mo46669b(Context context, String str, View view, Activity activity) {
        mt3 mt3VarMo49838b = ((mt3) this.f59302f.mo45900p()).mo49838b(context);
        mt3VarMo49838b.mo49842f(view);
        mt3VarMo49838b.mo49841e(activity);
        mt3VarMo49838b.mo49844s(true != this.f59303g.m53547E0() ? "" : null);
        mt3VarMo49838b.mo49837a(this.f59300d.m54916c(context, view));
        mt3VarMo49838b.mo49840d(C9572vp.m57061o1());
        mt3VarMo49838b.mo49839c(oq3.VIEW);
        return mt3VarMo49838b.mo49843k().mo50417k().m51953a();
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n mo46670c(Context context, String str, View view, Activity activity) {
        lh5 lh5Var = this.f59301e;
        Map mapM54917d = this.f59300d.m54917d();
        ((ct3) lh5Var.m52294p()).m47934b(mapM54917d);
        mt3 mt3VarMo49838b = ((mt3) this.f59302f.mo45900p()).mo49838b(context);
        mt3VarMo49838b.mo49842f(view);
        mt3VarMo49838b.mo49841e(null);
        mt3VarMo49838b.mo49844s(str);
        mt3VarMo49838b.mo49837a(mapM54917d);
        mt3VarMo49838b.mo49839c(oq3.CLICK);
        mt3VarMo49838b.mo49840d(C9572vp.m57061o1());
        return mt3VarMo49838b.mo49843k().mo50417k().m51953a();
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: d */
    public final void mo46671d(InputEvent inputEvent) {
        ((ct3) this.f59301e.m52294p()).m47933a(inputEvent);
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: e */
    public final int mo46672e() {
        return 2;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Void m57582f() {
        ((pt3) this.f59299c.m52294p()).m54383a();
        ((ju3) this.f59298b.m52294p()).mo51486k();
        return null;
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: k */
    public final String mo46678k() {
        return "1.960507516";
    }

    @Override // com.google.android.gms.internal.ads.fs3
    /* JADX INFO: renamed from: p */
    public final InterfaceFutureC16850n mo46679p() {
        return jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.vs3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.f58742a.m57582f();
                return null;
            }
        }, this.f59297a);
    }
}
