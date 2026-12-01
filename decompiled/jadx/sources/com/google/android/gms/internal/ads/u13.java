package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzx;
import java.util.concurrent.Executor;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class u13 implements o23 {

    /* JADX INFO: renamed from: a */
    public final o23 f57740a;

    /* JADX INFO: renamed from: b */
    public final o23 f57741b;

    /* JADX INFO: renamed from: c */
    public final f83 f57742c;

    /* JADX INFO: renamed from: d */
    public final String f57743d;

    /* JADX INFO: renamed from: e */
    public yd1 f57744e;

    /* JADX INFO: renamed from: f */
    public final Executor f57745f;

    public u13(o23 o23Var, o23 o23Var2, f83 f83Var, String str, Executor executor) {
        this.f57740a = o23Var;
        this.f57741b = o23Var2;
        this.f57742c = f83Var;
        this.f57743d = str;
        this.f57745f = executor;
    }

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceFutureC16850n mo45923a(p23 p23Var, n23 n23Var, Object obj) {
        return m56402c(p23Var, n23Var, null);
    }

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final synchronized yd1 mo45926j() {
        return this.f57744e;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized InterfaceFutureC16850n m56402c(final p23 p23Var, final n23 n23Var, yd1 yd1Var) {
        xd1 xd1VarMo45892a = n23Var.mo45892a(p23Var.f54180b);
        xd1VarMo45892a.mo48002d(new v13(this.f57743d));
        final yd1 yd1Var2 = (yd1) xd1VarMo45892a.mo47999H0();
        yd1Var2.mo48458p();
        yd1Var2.mo48458p();
        zzm zzmVar = yd1Var2.mo48458p().f56827d;
        if (zzmVar.zzs != null || zzmVar.zzx != null) {
            this.f57744e = yd1Var2;
            return ((e23) this.f57740a).m48507c(p23Var, n23Var, yd1Var2);
        }
        t53 t53VarMo48458p = yd1Var2.mo48458p();
        zzm zzmVar2 = t53VarMo48458p.f56827d;
        String str = t53VarMo48458p.f56830g;
        zzx zzxVar = t53VarMo48458p.f56834k;
        Executor executor = this.f57745f;
        final t13 t13Var = new t13(n23Var, p23Var, zzmVar2, str, executor, zzxVar, null);
        return (ze4) jf4.m51327j(ze4.m58686C(((a23) this.f57741b).m45924b(p23Var, n23Var, yd1Var2)), new pe4() { // from class: com.google.android.gms.internal.ads.s13
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f56165a.m56403d(p23Var, t13Var, n23Var, yd1Var2, (z13) obj);
            }
        }, executor);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceFutureC16850n m56403d(p23 p23Var, t13 t13Var, n23 n23Var, yd1 yd1Var, z13 z13Var) {
        if (z13Var != null) {
            t13 t13Var2 = new t13(t13Var.f56737a, t13Var.f56738b, t13Var.f56739c, t13Var.f56740d, t13Var.f56741e, t13Var.f56742f, z13Var.f60654a);
            s73 s73Var = z13Var.f60656c;
            if (s73Var != null) {
                this.f57744e = null;
                this.f57742c.m49133a(t13Var2);
                return m56405f(s73Var, p23Var);
            }
            f83 f83Var = this.f57742c;
            InterfaceFutureC16850n interfaceFutureC16850nM49134b = f83Var.m49134b(t13Var2);
            if (interfaceFutureC16850nM49134b != null) {
                this.f57744e = null;
                return jf4.m51327j(interfaceFutureC16850nM49134b, new pe4() { // from class: com.google.android.gms.internal.ads.r13
                    @Override // com.google.android.gms.internal.ads.pe4
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                        return this.f55293a.m56404e((b83) obj);
                    }
                }, this.f57745f);
            }
            f83Var.m49133a(t13Var2);
            p23Var = new p23(p23Var.f54180b, z13Var.f60655b);
        }
        InterfaceFutureC16850n interfaceFutureC16850nM48507c = ((e23) this.f57740a).m48507c(p23Var, n23Var, yd1Var);
        this.f57744e = yd1Var;
        return interfaceFutureC16850nM48507c;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceFutureC16850n m56404e(b83 b83Var) throws g72 {
        s73 s73Var;
        d83 d83Var;
        if (b83Var == null || (s73Var = b83Var.f44356a) == null || (d83Var = b83Var.f44357b) == null) {
            throw new g72(1, "Empty prefetch");
        }
        m10 m10VarM55934i0 = t10.m55934i0();
        k10 k10VarM52114k0 = l10.m52114k0();
        k10VarM52114k0.m51582A(n10.IN_MEMORY);
        k10VarM52114k0.m51583B(q10.m54509h0());
        m10VarM55934i0.m52567A(k10VarM52114k0);
        s73Var.f56277a.mo48457k().m53329d().mo52333n(m10VarM55934i0.m48133v());
        return m56405f(s73Var, ((t13) d83Var).f56738b);
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceFutureC16850n m56405f(s73 s73Var, p23 p23Var) {
        yd1 yd1Var = s73Var.f56277a;
        this.f57744e = yd1Var;
        if (s73Var.f56279c != null) {
            if (yd1Var.zzc() != null) {
                s73Var.f56279c.m49148f().mo47622a(s73Var.f56277a.zzc());
            }
            return jf4.m51318a(s73Var.f56279c);
        }
        yd1Var.mo48457k().m53333h(s73Var.f56278b);
        return ((e23) this.f57740a).m48507c(p23Var, null, s73Var.f56277a);
    }
}
