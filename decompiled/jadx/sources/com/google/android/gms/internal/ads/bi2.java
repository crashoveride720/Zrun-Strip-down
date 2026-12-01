package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class bi2 {

    /* JADX INFO: renamed from: a */
    public final Context f44479a;

    /* JADX INFO: renamed from: b */
    public final hb3 f44480b;

    /* JADX INFO: renamed from: c */
    public final Executor f44481c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f44482d;

    /* JADX INFO: renamed from: e */
    public final j91 f44483e;

    /* JADX INFO: renamed from: f */
    public final si2 f44484f;

    /* JADX INFO: renamed from: g */
    public final jd3 f44485g;

    /* JADX INFO: renamed from: h */
    public final gg4 f44486h = gg4.m49718C();

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f44487i = new AtomicBoolean();

    /* JADX INFO: renamed from: j */
    public ci2 f44488j;

    /* JADX INFO: renamed from: k */
    public l53 f44489k;

    public bi2(Context context, hb3 hb3Var, Executor executor, ScheduledExecutorService scheduledExecutorService, j91 j91Var, si2 si2Var, jd3 jd3Var) {
        this.f44479a = context;
        this.f44480b = hb3Var;
        this.f44481c = executor;
        this.f44482d = scheduledExecutorService;
        this.f44483e = j91Var;
        this.f44484f = si2Var;
        this.f44485g = jd3Var;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized InterfaceFutureC16850n m46999a(l53 l53Var) {
        try {
            if (!this.f44487i.getAndSet(true)) {
                List list = l53Var.f51866b.f51170a;
                if (list.isEmpty()) {
                    this.f44486h.mo49720l(new wi2(3, zi2.m58703c(l53Var)));
                } else {
                    this.f44489k = l53Var;
                    si2 si2Var = this.f44484f;
                    this.f44488j = new ci2(l53Var, si2Var, this.f44486h);
                    si2Var.m55703c(list);
                    z43 z43VarM47793a = this.f44488j.m47793a();
                    while (z43VarM47793a != null) {
                        m47000b(z43VarM47793a);
                        z43VarM47793a = this.f44488j.m47793a();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f44486h;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ci2 m47001c() {
        return this.f44488j;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized InterfaceFutureC16850n m47002d(z43 z43Var) {
        Iterator it = z43Var.f60741a.iterator();
        while (it.hasNext()) {
            ef2 ef2VarMo49835a = this.f44483e.mo49835a(z43Var.f60743b, (String) it.next());
            if (ef2VarMo49835a != null && ef2VarMo49835a.mo46987b(this.f44489k, z43Var)) {
                InterfaceFutureC16850n interfaceFutureC16850nM51326i = jf4.m51326i(ef2VarMo49835a.mo46986a(this.f44489k, z43Var), z43Var.f60732R, TimeUnit.MILLISECONDS, this.f44482d);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44252za)).booleanValue()) {
                    xa3 xa3VarM57782f = xa3.m57782f(this.f44479a, 12);
                    xa3VarM57782f.mo48164K(z43Var.f60711E);
                    xa3VarM57782f.mo48174k();
                    gb3.m49675d(interfaceFutureC16850nM51326i, this.f44480b, xa3VarM57782f);
                }
                return interfaceFutureC16850nM51326i;
            }
        }
        return jf4.m51320c(new g72(3));
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void m47000b(z43 z43Var) {
        InterfaceFutureC16850n interfaceFutureC16850nM47002d = m47002d(z43Var);
        this.f44484f.m55705e(this.f44489k, z43Var, interfaceFutureC16850nM47002d, this.f44485g);
        jf4.m51336s(interfaceFutureC16850nM47002d, new ai2(this, z43Var), this.f44481c);
    }
}
