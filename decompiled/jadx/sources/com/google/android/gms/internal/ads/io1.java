package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class io1 extends f91 {

    /* JADX INFO: renamed from: l */
    public final Context f49984l;

    /* JADX INFO: renamed from: m */
    public final WeakReference f49985m;

    /* JADX INFO: renamed from: n */
    public final jm1 f49986n;

    /* JADX INFO: renamed from: o */
    public final yp1 f49987o;

    /* JADX INFO: renamed from: p */
    public final ba1 f49988p;

    /* JADX INFO: renamed from: q */
    public final fk3 f49989q;

    /* JADX INFO: renamed from: r */
    public final ef1 f49990r;

    /* JADX INFO: renamed from: s */
    public final bq0 f49991s;

    /* JADX INFO: renamed from: t */
    public final j22 f49992t;

    /* JADX INFO: renamed from: u */
    public boolean f49993u;

    public io1(e91 e91Var, Context context, sv0 sv0Var, jm1 jm1Var, yp1 yp1Var, ba1 ba1Var, fk3 fk3Var, ef1 ef1Var, bq0 bq0Var, j22 j22Var) {
        super(e91Var);
        this.f49993u = false;
        this.f49984l = context;
        this.f49985m = new WeakReference(sv0Var);
        this.f49986n = jm1Var;
        this.f49987o = yp1Var;
        this.f49988p = ba1Var;
        this.f49989q = fk3Var;
        this.f49990r = ef1Var;
        this.f49991s = bq0Var;
        this.f49992t = j22Var;
    }

    public final void finalize() throws Throwable {
        try {
            final sv0 sv0Var = (sv0) this.f49985m.get();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43681T7)).booleanValue()) {
                if (!this.f49993u && sv0Var != null) {
                    kq0.f51522f.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.ho1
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

    /* JADX WARN: Code duplicated, block: B:14:0x007d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0098 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00df  */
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
    public final boolean m50798k(boolean z10, Activity activity) {
        Context context;
        z43 z43VarMo51491A;
        jm1 jm1Var = this.f49986n;
        jm1Var.m51407k();
        C19070s.m92441g();
        yp1 yp1Var = this.f49987o;
        if (C21148d2.m98840r(yp1Var.mo48268p())) {
            sv0 sv0Var = (sv0) this.f49985m.get();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43585Nd)).booleanValue()) {
                if (this.f49993u) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("The interstitial ad has been shown.");
                    this.f49990r.mo46217Z(w63.m57261d(10, null, null));
                }
                context = activity;
                if (!this.f49993u) {
                    if (activity == null) {
                        context = this.f49984l;
                    }
                    yp1Var.mo48267a(z10, context, this.f49990r);
                    jm1Var.m51406R0();
                    this.f49993u = true;
                    return true;
                }
            } else {
                if (this.f49993u) {
                    int i11 = C21183m1.f102850b;
                    C0195o.m907f("The interstitial ad has been shown.");
                    this.f49990r.mo46217Z(w63.m57261d(10, null, null));
                }
                context = activity;
                if (!this.f49993u) {
                    if (activity == null) {
                        context = this.f49984l;
                    }
                    yp1Var.mo48267a(z10, context, this.f49990r);
                    jm1Var.m51406R0();
                    this.f49993u = true;
                    return true;
                }
            }
        } else {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43485Hf)).booleanValue()) {
                C19070s.m92441g();
                C21148d2.m98839q(this.f49984l, this.f47426b, this.f49992t);
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44171v1)).booleanValue()) {
                C19070s.m92441g();
                if (C21148d2.m98830j(this.f49984l)) {
                    int i12 = C21183m1.f102850b;
                    C0195o.m907f("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit  https://goo.gle/admob-interstitial-policies");
                    this.f49990r.mo46218i();
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f44189w1)).booleanValue()) {
                        this.f49989q.m49334a(this.f47425a.f51866b.f51171b.f45117b);
                    }
                } else {
                    sv0 sv0Var2 = (sv0) this.f49985m.get();
                    if (((Boolean) C19327a0.m93451c().m58502d(b40.f43585Nd)).booleanValue() || sv0Var2 == null || (z43VarMo51491A = sv0Var2.mo51491A()) == null || !z43VarMo51491A.f60776r0 || z43VarMo51491A.f60778s0 == this.f49991s.m47208i()) {
                        if (this.f49993u) {
                            int i13 = C21183m1.f102850b;
                            C0195o.m907f("The interstitial ad has been shown.");
                            this.f49990r.mo46217Z(w63.m57261d(10, null, null));
                        }
                        context = activity;
                        if (!this.f49993u) {
                            if (activity == null) {
                                context = this.f49984l;
                            }
                            try {
                                yp1Var.mo48267a(z10, context, this.f49990r);
                                jm1Var.m51406R0();
                                this.f49993u = true;
                                return true;
                            } catch (xp1 e10) {
                                this.f49990r.mo46216O(e10);
                            }
                        }
                    } else {
                        int i14 = C21183m1.f102850b;
                        C0195o.m907f("The interstitial consent form has been shown.");
                        this.f49990r.mo46217Z(w63.m57261d(12, "The consent form has already been shown.", null));
                    }
                }
            } else {
                sv0 sv0Var3 = (sv0) this.f49985m.get();
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43585Nd)).booleanValue()) {
                    if (this.f49993u) {
                        int i15 = C21183m1.f102850b;
                        C0195o.m907f("The interstitial ad has been shown.");
                        this.f49990r.mo46217Z(w63.m57261d(10, null, null));
                    }
                    context = activity;
                    if (!this.f49993u) {
                        if (activity == null) {
                            context = this.f49984l;
                        }
                        yp1Var.mo48267a(z10, context, this.f49990r);
                        jm1Var.m51406R0();
                        this.f49993u = true;
                        return true;
                    }
                } else {
                    if (this.f49993u) {
                        int i16 = C21183m1.f102850b;
                        C0195o.m907f("The interstitial ad has been shown.");
                        this.f49990r.mo46217Z(w63.m57261d(10, null, null));
                    }
                    context = activity;
                    if (!this.f49993u) {
                        if (activity == null) {
                            context = this.f49984l;
                        }
                        yp1Var.mo48267a(z10, context, this.f49990r);
                        jm1Var.m51406R0();
                        this.f49993u = true;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m50799l() {
        return this.f49988p.m46893a();
    }
}
