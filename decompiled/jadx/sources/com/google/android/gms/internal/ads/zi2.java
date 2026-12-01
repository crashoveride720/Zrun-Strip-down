package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class zi2 implements pe4 {

    /* JADX INFO: renamed from: a */
    public final ia3 f61086a;

    /* JADX INFO: renamed from: b */
    public final te1 f61087b;

    /* JADX INFO: renamed from: c */
    public final jd3 f61088c;

    /* JADX INFO: renamed from: d */
    public final nd3 f61089d;

    /* JADX INFO: renamed from: e */
    public final Executor f61090e;

    /* JADX INFO: renamed from: f */
    public final ScheduledExecutorService f61091f;

    /* JADX INFO: renamed from: g */
    public final j91 f61092g;

    /* JADX INFO: renamed from: h */
    public final si2 f61093h;

    /* JADX INFO: renamed from: i */
    public final jf2 f61094i;

    /* JADX INFO: renamed from: j */
    public final Context f61095j;

    /* JADX INFO: renamed from: k */
    public final hb3 f61096k;

    /* JADX INFO: renamed from: l */
    public final bi2 f61097l;

    /* JADX INFO: renamed from: m */
    public final e22 f61098m;

    public zi2(Context context, ia3 ia3Var, si2 si2Var, te1 te1Var, jd3 jd3Var, nd3 nd3Var, j91 j91Var, Executor executor, ScheduledExecutorService scheduledExecutorService, jf2 jf2Var, hb3 hb3Var, bi2 bi2Var, e22 e22Var) {
        this.f61095j = context;
        this.f61086a = ia3Var;
        this.f61093h = si2Var;
        this.f61087b = te1Var;
        this.f61088c = jd3Var;
        this.f61089d = nd3Var;
        this.f61092g = j91Var;
        this.f61090e = executor;
        this.f61091f = scheduledExecutorService;
        this.f61094i = jf2Var;
        this.f61096k = hb3Var;
        this.f61097l = bi2Var;
        this.f61098m = e22Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX INFO: renamed from: c */
    public static String m58703c(l53 l53Var) {
        String string = "No fill.";
        String str = true != ((Boolean) C19327a0.m93451c().m58502d(b40.f43595O6)).booleanValue() ? "No ad config." : "No fill.";
        c53 c53Var = l53Var.f51866b.f51171b;
        int i10 = c53Var.f45121f;
        if (i10 == 0) {
            string = str;
        } else if (i10 >= 200 && i10 < 300) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43578N6)).booleanValue()) {
                string = str;
            }
        } else if (i10 < 300 || i10 >= 400) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 35);
            sb2.append("Received error HTTP response code: ");
            sb2.append(i10);
            string = sb2.toString();
        } else {
            string = "No location header to follow redirect or too many redirects.";
        }
        b53 b53Var = c53Var.f45125j;
        return b53Var != null ? b53Var.m46835a() : string;
    }

    @Override // com.google.android.gms.internal.ads.pe4
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) throws Exception {
        int i10;
        Bundle bundle;
        final l53 l53Var = (l53) obj;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue() && (bundle = l53Var.f51866b.f51173d) != null) {
            this.f61098m.m48503g(bundle);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43727W2)).booleanValue()) {
            this.f61098m.m48502f(s12.RENDERING_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        String strM58703c = m58703c(l53Var);
        jf2 jf2Var = this.f61094i;
        k53 k53Var = l53Var.f51866b;
        c53 c53Var = k53Var.f51171b;
        jf2Var.m51307a(c53Var);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43632Q9)).booleanValue() && (i10 = c53Var.f45121f) != 0 && (i10 < 200 || i10 >= 300)) {
            return jf4.m51320c(new wi2(3, strM58703c));
        }
        String str = c53Var.f45132q;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43525K4)).booleanValue() || TextUtils.isEmpty(str)) {
            for (z43 z43Var : k53Var.f51170a) {
                jf2Var.m51308b(z43Var);
                Iterator it = z43Var.f60741a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        jf2Var.m51311e(z43Var, 0L, w63.m57261d(1, null, null));
                        break;
                    }
                    ef2 ef2VarMo49835a = this.f61092g.mo49835a(z43Var.f60743b, (String) it.next());
                    if (ef2VarMo49835a != null && ef2VarMo49835a.mo46987b(l53Var, z43Var)) {
                        break;
                    }
                }
            }
        } else {
            jf2Var.m51309c(str, k53Var.f51170a);
        }
        te1 te1Var = this.f61087b;
        v41 v41Var = new v41(l53Var, this.f61089d, this.f61088c);
        Executor executor = this.f61090e;
        te1Var.m56994E0(v41Var, executor);
        if (c53Var.f45133r > 1) {
            return this.f61097l.m46999a(l53Var);
        }
        String strM58703c2 = m58703c(l53Var);
        ia3 ia3Var = this.f61086a;
        ca3 ca3Var = ca3.RENDER_CONFIG_INIT;
        Objects.requireNonNull(ia3Var);
        p93 p93VarM58573i = t93.m56051a(jf4.m51320c(new wi2(3, strM58703c2)), ca3Var, ia3Var).m58573i();
        final si2 si2Var = this.f61093h;
        si2Var.m55701a();
        int i11 = 0;
        for (final z43 z43Var2 : k53Var.f51170a) {
            for (String str2 : z43Var2.f60741a) {
                final ef2 ef2VarMo49835a2 = this.f61092g.mo49835a(z43Var2.f60743b, str2);
                if (ef2VarMo49835a2 != null && ef2VarMo49835a2.mo46987b(l53Var, z43Var2)) {
                    z93 z93VarM46128a = ia3Var.m46128a(ca3.RENDER_CONFIG_WATERFALL, p93VarM58573i);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 15 + String.valueOf(str2).length());
                    sb2.append("render-config-");
                    sb2.append(i11);
                    sb2.append("-");
                    sb2.append(str2);
                    p93VarM58573i = z93VarM46128a.m58565a(sb2.toString()).m58571g(Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.yi2
                        @Override // com.google.android.gms.internal.ads.pe4
                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj2) {
                            return this.f60267a.m58704d(z43Var2, l53Var, ef2VarMo49835a2, (Throwable) obj2);
                        }
                    }).m58573i();
                    break;
                }
            }
            i11++;
        }
        p93VarM58573i.mo245e(new Runnable() { // from class: com.google.android.gms.internal.ads.xi2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                si2Var.m55702b();
            }
        }, executor);
        return p93VarM58573i;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceFutureC16850n m58704d(z43 z43Var, l53 l53Var, ef2 ef2Var, Throwable th2) {
        xa3 xa3VarM57782f = xa3.m57782f(this.f61095j, 12);
        xa3VarM57782f.mo48164K(z43Var.f60711E);
        xa3VarM57782f.mo48174k();
        InterfaceFutureC16850n interfaceFutureC16850nM51326i = jf4.m51326i(ef2Var.mo46986a(l53Var, z43Var), z43Var.f60732R, TimeUnit.MILLISECONDS, this.f61091f);
        this.f61093h.m55705e(l53Var, z43Var, interfaceFutureC16850nM51326i, this.f61088c);
        gb3.m49675d(interfaceFutureC16850nM51326i, this.f61096k, xa3VarM57782f);
        return interfaceFutureC16850nM51326i;
    }
}
