package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class p61 extends f91 {

    /* JADX INFO: renamed from: l */
    public final sv0 f54239l;

    /* JADX INFO: renamed from: m */
    public final int f54240m;

    /* JADX INFO: renamed from: n */
    public final Context f54241n;

    /* JADX INFO: renamed from: o */
    public final c61 f54242o;

    /* JADX INFO: renamed from: p */
    public final yp1 f54243p;

    /* JADX INFO: renamed from: q */
    public final jm1 f54244q;

    /* JADX INFO: renamed from: r */
    public final ef1 f54245r;

    /* JADX INFO: renamed from: s */
    public final boolean f54246s;

    /* JADX INFO: renamed from: t */
    public final bq0 f54247t;

    /* JADX INFO: renamed from: u */
    public final j22 f54248u;

    /* JADX INFO: renamed from: v */
    public boolean f54249v;

    public p61(e91 e91Var, Context context, sv0 sv0Var, int i10, c61 c61Var, yp1 yp1Var, jm1 jm1Var, ef1 ef1Var, bq0 bq0Var, j22 j22Var) {
        super(e91Var);
        this.f54249v = false;
        this.f54239l = sv0Var;
        this.f54241n = context;
        this.f54240m = i10;
        this.f54242o = c61Var;
        this.f54243p = yp1Var;
        this.f54244q = jm1Var;
        this.f54245r = ef1Var;
        this.f54246s = ((Boolean) C19327a0.m93451c().m58502d(b40.f43493I6)).booleanValue();
        this.f54247t = bq0Var;
        this.f54248u = j22Var;
    }

    @Override // com.google.android.gms.internal.ads.f91
    /* JADX INFO: renamed from: a */
    public final void mo46531a() {
        super.mo46531a();
        sv0 sv0Var = this.f54239l;
        if (sv0Var != null) {
            sv0Var.destroy();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m54120k(InterfaceC8985fy interfaceC8985fy) {
        sv0 sv0Var = this.f54239l;
        if (sv0Var != null) {
            sv0Var.mo54436l0(interfaceC8985fy);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: l */
    public final void m54121l(Activity activity, InterfaceC9469sy interfaceC9469sy, boolean z10) throws RemoteException {
        sv0 sv0Var;
        z43 z43VarMo51491A;
        Context context = activity;
        if (activity == null) {
            context = this.f54241n;
        }
        boolean z11 = this.f54246s;
        if (z11) {
            this.f54244q.m51407k();
        }
        C19070s.m92441g();
        yp1 yp1Var = this.f54243p;
        if (!C21148d2.m98840r(yp1Var.mo48268p())) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43485Hf)).booleanValue()) {
                C19070s.m92441g();
                C21148d2.m98839q(context, this.f47426b, this.f54248u);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44171v1)).booleanValue()) {
                C19070s.m92441g();
                if (C21148d2.m98830j(context)) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                    this.f54245r.mo46218i();
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44189w1)).booleanValue()) {
                        new fk3(context.getApplicationContext(), C19070s.m92457w().m98966a()).m49334a(this.f47425a.f51866b.f51171b.f45117b);
                        return;
                    }
                    return;
                }
            }
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43585Nd)).booleanValue() && (sv0Var = this.f54239l) != null && (z43VarMo51491A = sv0Var.mo51491A()) != null && z43VarMo51491A.f60776r0 && z43VarMo51491A.f60778s0 != this.f54247t.m47208i()) {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("The app open consent form has been shown.");
            this.f54245r.mo46217Z(w63.m57261d(12, "The consent form has already been shown.", null));
            return;
        }
        if (this.f54249v) {
            int i12 = C21183m1.f102850b;
            C0195o.m907f("App open interstitial ad is already visible.");
            this.f54245r.mo46217Z(w63.m57261d(10, null, null));
        }
        if (this.f54249v) {
            return;
        }
        try {
            yp1Var.mo48267a(z10, context, this.f54245r);
            if (z11) {
                this.f54244q.m51406R0();
            }
            this.f54249v = true;
        } catch (xp1 e10) {
            this.f54245r.mo46216O(e10);
        }
    }

    /* JADX INFO: renamed from: m */
    public final int m54122m() {
        return this.f54240m;
    }

    /* JADX INFO: renamed from: n */
    public final void m54123n(long j10, int i10) {
        this.f54242o.m47655a(j10, i10);
    }
}
