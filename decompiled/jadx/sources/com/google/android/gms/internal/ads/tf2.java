package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class tf2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f56985a;

    /* JADX INFO: renamed from: b */
    public final j61 f56986b;

    /* JADX INFO: renamed from: c */
    public final Executor f56987c;

    public tf2(Context context, j61 j61Var, Executor executor) {
        this.f56985a = context;
        this.f56986b = j61Var;
        this.f56987c = executor;
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        g61 g61VarMo48453a = this.f56986b.mo48453a(new w91(l53Var, z43Var, hf2Var.f49242a), new mo1(new sf2(this, hf2Var, z43Var), null), new h61(z43Var.f60742a0));
        g61VarMo48453a.mo47425a().m56994E0(new h41((s63) hf2Var.f49243b), this.f56987c);
        ((ug2) hf2Var.f49244c).m56591b6(g61VarMo48453a.mo47427f());
        return g61VarMo48453a.mo47429h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        s63 s63Var = (s63) hf2Var.f49243b;
        t53 t53Var = l53Var.f51865a.f49108a;
        String string = z43Var.f60783v.toString();
        s63Var.m55524D(this.f56985a, t53Var.f56827d, string, (sg0) hf2Var.f49244c);
    }
}
