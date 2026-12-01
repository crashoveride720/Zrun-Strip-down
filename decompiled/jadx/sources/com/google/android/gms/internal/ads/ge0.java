package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ge0 implements eb0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f48289a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ af0 f48290b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ vd0 f48291c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ bf0 f48292d;

    public ge0(bf0 bf0Var, long j10, af0 af0Var, vd0 vd0Var) {
        this.f48289a = j10;
        this.f48290b = af0Var;
        this.f48291c = vd0Var;
        Objects.requireNonNull(bf0Var);
        this.f48292d = bf0Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.eb0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo46122a(Object obj, Map map) {
        long jMo89628b = C19070s.m92449o().mo89628b() - this.f48289a;
        StringBuilder sb2 = new StringBuilder(String.valueOf(jMo89628b).length() + 42);
        sb2.append("onGmsg /jsLoaded. JsLoaded latency is ");
        sb2.append(jMo89628b);
        sb2.append(" ms.");
        C21183m1.m98902k(sb2.toString());
        C21183m1.m98902k("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        bf0 bf0Var = this.f48292d;
        synchronized (bf0Var.m46946g()) {
            C21183m1.m98902k("loadJavascriptEngine > /jsLoaded handler: Lock acquired");
            af0 af0Var = this.f48290b;
            if (af0Var.m57938e() != -1 && af0Var.m57938e() != 1) {
                bf0Var.m46951l(0);
                vd0 vd0Var = this.f48291c;
                vd0Var.mo47772o("/log", db0.f45810g);
                vd0Var.mo47772o("/result", db0.f45818o);
                af0Var.m57935b(vd0Var);
                bf0Var.m46949j(af0Var);
                C21183m1.m98902k("Successfully loaded JS Engine.");
                C21183m1.m98902k("loadJavascriptEngine > /jsLoaded handler: Lock released");
                return;
            }
            C21183m1.m98902k("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise is already settled");
        }
    }
}
