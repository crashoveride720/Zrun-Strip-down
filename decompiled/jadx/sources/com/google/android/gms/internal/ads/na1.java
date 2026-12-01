package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zze;
import com.google.android.gms.ads.internal.client.zzm;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class na1 {

    /* JADX INFO: renamed from: a */
    public final x82 f53210a;

    /* JADX INFO: renamed from: b */
    public final t53 f53211b;

    /* JADX INFO: renamed from: c */
    public final ia3 f53212c;

    /* JADX INFO: renamed from: d */
    public final x21 f53213d;

    /* JADX INFO: renamed from: e */
    public final zi2 f53214e;

    /* JADX INFO: renamed from: f */
    public final lk1 f53215f;

    /* JADX INFO: renamed from: g */
    public l53 f53216g;

    /* JADX INFO: renamed from: h */
    public final ka2 f53217h;

    /* JADX INFO: renamed from: i */
    public final vd1 f53218i;

    /* JADX INFO: renamed from: j */
    public final Executor f53219j;

    /* JADX INFO: renamed from: k */
    public final t92 f53220k;

    /* JADX INFO: renamed from: l */
    public final jf2 f53221l;

    public na1(x82 x82Var, t53 t53Var, ia3 ia3Var, x21 x21Var, zi2 zi2Var, lk1 lk1Var, l53 l53Var, ka2 ka2Var, vd1 vd1Var, Executor executor, t92 t92Var, jf2 jf2Var) {
        this.f53210a = x82Var;
        this.f53211b = t53Var;
        this.f53212c = ia3Var;
        this.f53213d = x21Var;
        this.f53214e = zi2Var;
        this.f53215f = lk1Var;
        this.f53216g = l53Var;
        this.f53217h = ka2Var;
        this.f53218i = vd1Var;
        this.f53219j = executor;
        this.f53220k = t92Var;
        this.f53221l = jf2Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m53326a(InterfaceFutureC16850n interfaceFutureC16850n) {
        if (this.f53216g != null) {
            ia3 ia3Var = this.f53212c;
            ca3 ca3Var = ca3.SERVER_TRANSACTION;
            Objects.requireNonNull(ia3Var);
            return t93.m56051a(jf4.m51318a(this.f53216g), ca3Var, ia3Var).m58573i();
        }
        C19070s.m92448n().m58831b();
        z93 z93VarM46128a = this.f53212c.m46128a(ca3.SERVER_TRANSACTION, interfaceFutureC16850n);
        final t92 t92Var = this.f53220k;
        Objects.requireNonNull(t92Var);
        return z93VarM46128a.m58567c(new pe4() { // from class: com.google.android.gms.internal.ads.ma1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return t92Var.mo53755a((zzcch) obj);
            }
        }).m58573i();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m53327b() {
        t53 t53Var = this.f53211b;
        if (!t53Var.f56845v) {
            zzm zzmVar = t53Var.f56827d;
            if (zzmVar.zzx != null || zzmVar.zzs != null) {
                ia3 ia3Var = this.f53212c;
                ca3 ca3Var = ca3.PRELOADED_LOADER;
                Objects.requireNonNull(ia3Var);
                return t93.m56051a(this.f53210a.m57760a(), ca3Var, ia3Var).m58573i();
            }
        }
        return m53326a(this.f53218i.m56933b());
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n m53328c(InterfaceFutureC16850n interfaceFutureC16850n) {
        z93 z93VarM58567c = this.f53212c.m46128a(ca3.RENDERER, interfaceFutureC16850n).m58566b(new h93() { // from class: com.google.android.gms.internal.ads.la1
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj) throws Exception {
                l53 l53Var = (l53) obj;
                this.f51902a.m53334i(l53Var);
                return l53Var;
            }
        }).m58567c(this.f53214e);
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43612P6)).booleanValue()) {
            z93VarM58567c = z93VarM58567c.m58572h(((Integer) C19327a0.m93451c().m58502d(b40.f43629Q6)).intValue(), TimeUnit.SECONDS);
        }
        return z93VarM58567c.m58573i();
    }

    /* JADX INFO: renamed from: d */
    public final lk1 m53329d() {
        return this.f53215f;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC16850n m53330e(final zzfof zzfofVar) {
        p93 p93VarM58573i = this.f53212c.m46128a(ca3.GET_CACHE_KEY, this.f53218i.m56933b()).m58567c(new pe4() { // from class: com.google.android.gms.internal.ads.ha1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f49178a.m53335j(zzfofVar, (zzcch) obj);
            }
        }).m58573i();
        jf4.m51336s(p93VarM58573i, new fa1(this), this.f53219j);
        return p93VarM58573i;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceFutureC16850n m53331f(zzcch zzcchVar) {
        p93 p93VarM58573i = this.f53212c.m46128a(ca3.NOTIFY_CACHE_HIT, this.f53217h.m51751b(zzcchVar)).m58573i();
        jf4.m51336s(p93VarM58573i, new ga1(this), this.f53219j);
        return p93VarM58573i;
    }

    /* JADX INFO: renamed from: g */
    public final zze m53332g(Throwable th2) {
        return w63.m57259b(th2, this.f53221l);
    }

    /* JADX INFO: renamed from: h */
    public final void m53333h(l53 l53Var) {
        this.f53216g = l53Var;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ l53 m53334i(l53 l53Var) throws Exception {
        this.f53213d.m57688a(l53Var);
        return l53Var;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceFutureC16850n m53335j(zzfof zzfofVar, zzcch zzcchVar) {
        zzcchVar.zzi = zzfofVar;
        return this.f53217h.m51750a(zzcchVar);
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ lk1 m53336k() {
        return this.f53215f;
    }
}
