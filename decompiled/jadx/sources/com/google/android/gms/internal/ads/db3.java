package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class db3 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ hb3 f45833a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xa3 f45834b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f45835c;

    public db3(hb3 hb3Var, xa3 xa3Var, boolean z10) {
        this.f45833a = hb3Var;
        this.f45834b = xa3Var;
        this.f45835c = z10;
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        xa3 xa3Var = this.f45834b;
        if (xa3Var.mo48175p()) {
            hb3 hb3Var = this.f45833a;
            xa3Var.mo48169b(th2);
            xa3Var.mo48168a(false);
            hb3Var.m50289a(xa3Var);
            if (this.f45835c) {
                hb3Var.m50296h();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final void mo46077b(Object obj) {
        xa3 xa3Var = this.f45834b;
        xa3Var.mo48168a(true);
        hb3 hb3Var = this.f45833a;
        hb3Var.m50289a(xa3Var);
        if (this.f45835c) {
            hb3Var.m50296h();
        }
    }
}
