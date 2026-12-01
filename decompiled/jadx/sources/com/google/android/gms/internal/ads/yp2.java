package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ne.C16463a;
import ne.C16465c;
import ne.InterfaceC16464b;
import p306ef.AbstractC13350i;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class yp2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final wp0 f60404a;

    /* JADX INFO: renamed from: b */
    public InterfaceC16464b f60405b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f60406c;

    /* JADX INFO: renamed from: d */
    public final tf4 f60407d;

    /* JADX INFO: renamed from: e */
    public final Context f60408e;

    public yp2(Context context, wp0 wp0Var, ScheduledExecutorService scheduledExecutorService, tf4 tf4Var) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43887f4)).booleanValue()) {
            this.f60405b = C16463a.m82764a(context);
        }
        this.f60408e = context;
        this.f60404a = wp0Var;
        this.f60406c = scheduledExecutorService;
        this.f60407d = tf4Var;
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43815b4)).booleanValue()) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43905g4)).booleanValue()) {
                if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43833c4)).booleanValue()) {
                    return jf4.m51328k(ap3.m46401a(this.f60405b.mo82765b(), null), new x54() { // from class: com.google.android.gms.internal.ads.xp2
                        @Override // com.google.android.gms.internal.ads.x54
                        public final /* synthetic */ Object apply(Object obj) {
                            C16465c c16465c = (C16465c) obj;
                            return new zp2(c16465c.m82766a(), c16465c.m82767b());
                        }
                    }, kq0.f51524h);
                }
                AbstractC13350i<C16465c> abstractC13350iM58548b = ((Boolean) C19327a0.m93451c().m58502d(b40.f43887f4)).booleanValue() ? z63.m58548b(this.f60408e) : this.f60405b.mo82765b();
                if (abstractC13350iM58548b == null) {
                    return jf4.m51318a(new zp2(null, -1));
                }
                InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(ap3.m46401a(abstractC13350iM58548b, null), new pe4() { // from class: com.google.android.gms.internal.ads.vp2
                    @Override // com.google.android.gms.internal.ads.pe4
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                        C16465c c16465c = (C16465c) obj;
                        return c16465c == null ? jf4.m51318a(new zp2(null, -1)) : jf4.m51318a(new zp2(c16465c.m82766a(), c16465c.m82767b()));
                    }
                }, kq0.f51524h);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43851d4)).booleanValue()) {
                    interfaceFutureC16850nM51327j = jf4.m51326i(interfaceFutureC16850nM51327j, ((Long) C19327a0.m93451c().m58502d(b40.f43869e4)).longValue(), TimeUnit.MILLISECONDS, this.f60406c);
                }
                return jf4.m51324g(interfaceFutureC16850nM51327j, Exception.class, new x54() { // from class: com.google.android.gms.internal.ads.wp2
                    @Override // com.google.android.gms.internal.ads.x54
                    public final /* synthetic */ Object apply(Object obj) {
                        this.f59230a.f60404a.m57511l((Exception) obj, "AppSetIdInfoSignal");
                        return new zp2(null, -1);
                    }
                }, this.f60407d);
            }
        }
        return jf4.m51318a(new zp2(null, -1));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 11;
    }
}
