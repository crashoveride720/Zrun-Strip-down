package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ey1 extends f91 {

    /* JADX INFO: renamed from: l */
    public final Context f47219l;

    /* JADX INFO: renamed from: m */
    public final WeakReference f47220m;

    /* JADX INFO: renamed from: n */
    public final yp1 f47221n;

    /* JADX INFO: renamed from: o */
    public final jm1 f47222o;

    /* JADX INFO: renamed from: p */
    public final ef1 f47223p;

    /* JADX INFO: renamed from: q */
    public final mg1 f47224q;

    /* JADX INFO: renamed from: r */
    public final ba1 f47225r;

    /* JADX INFO: renamed from: s */
    public final bn0 f47226s;

    /* JADX INFO: renamed from: t */
    public final fk3 f47227t;

    /* JADX INFO: renamed from: u */
    public final n53 f47228u;

    /* JADX INFO: renamed from: v */
    public final j22 f47229v;

    /* JADX INFO: renamed from: w */
    public boolean f47230w;

    public ey1(e91 e91Var, Context context, sv0 sv0Var, yp1 yp1Var, jm1 jm1Var, ef1 ef1Var, mg1 mg1Var, ba1 ba1Var, z43 z43Var, fk3 fk3Var, n53 n53Var, j22 j22Var) {
        super(e91Var);
        this.f47230w = false;
        this.f47219l = context;
        this.f47221n = yp1Var;
        this.f47220m = new WeakReference(sv0Var);
        this.f47222o = jm1Var;
        this.f47223p = ef1Var;
        this.f47224q = mg1Var;
        this.f47225r = ba1Var;
        this.f47227t = fk3Var;
        zzcdf zzcdfVar = z43Var.f60763l;
        this.f47226s = new un0(zzcdfVar != null ? zzcdfVar.zza : "", zzcdfVar != null ? zzcdfVar.zzb : 1);
        this.f47228u = n53Var;
        this.f47229v = j22Var;
    }

    public final void finalize() throws Throwable {
        try {
            final sv0 sv0Var = (sv0) this.f47220m.get();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43681T7)).booleanValue()) {
                if (!this.f47230w && sv0Var != null) {
                    kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.dy1
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            sv0Var.destroy();
                        }
                    });
                }
            } else if (sv0Var != null) {
                sv0Var.destroy();
            }
        } finally {
            super.finalize();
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
    /* JADX INFO: renamed from: k */
    public final boolean m48965k(boolean z10, Activity activity) {
        C19070s.m92441g();
        yp1 yp1Var = this.f47221n;
        if (!C21148d2.m98840r(yp1Var.mo48268p())) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43485Hf)).booleanValue()) {
                C19070s.m92441g();
                C21148d2.m98839q(this.f47219l, this.f47426b, this.f47229v);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44171v1)).booleanValue()) {
                C19070s.m92441g();
                if (C21148d2.m98830j(this.f47219l)) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("Rewarded ads that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                    this.f47223p.mo46218i();
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44189w1)).booleanValue()) {
                        this.f47227t.m49334a(this.f47425a.f51866b.f51171b.f45117b);
                    }
                    return false;
                }
            }
        }
        if (this.f47230w) {
            int i11 = C21183m1.f102850b;
            C0195o.m907f("The rewarded ad have been showed.");
            this.f47223p.mo46217Z(w63.m57261d(10, null, null));
            return false;
        }
        this.f47230w = true;
        jm1 jm1Var = this.f47222o;
        jm1Var.m51407k();
        Context context = activity;
        if (activity == null) {
            context = this.f47219l;
        }
        try {
            yp1Var.mo48267a(z10, context, this.f47223p);
            jm1Var.m51406R0();
            return true;
        } catch (xp1 e10) {
            this.f47223p.mo46216O(e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m48966l() {
        return this.f47230w;
    }

    /* JADX INFO: renamed from: m */
    public final bn0 m48967m() {
        return this.f47226s;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m48968n() {
        return this.f47225r.m46893a();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m48969o() {
        sv0 sv0Var = (sv0) this.f47220m.get();
        return (sv0Var == null || sv0Var.mo54435k1()) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public final Bundle m48970p() {
        return this.f47224q.m52785R0();
    }

    /* JADX INFO: renamed from: q */
    public final n53 m48971q() {
        return this.f47228u;
    }
}
