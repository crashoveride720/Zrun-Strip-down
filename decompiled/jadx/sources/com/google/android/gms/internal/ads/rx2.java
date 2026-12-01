package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p275d5.C12997b;
import p275d5.C12998c;
import p515od.C16765r;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class rx2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21190o1 f55887a;

    /* JADX INFO: renamed from: b */
    public final Context f55888b;

    /* JADX INFO: renamed from: c */
    public final tf4 f55889c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f55890d;

    /* JADX INFO: renamed from: e */
    public final cf2 f55891e;

    /* JADX INFO: renamed from: f */
    public final t53 f55892f;

    /* JADX INFO: renamed from: g */
    public final VersionInfoParcel f55893g;

    public rx2(InterfaceC21190o1 interfaceC21190o1, Context context, tf4 tf4Var, ScheduledExecutorService scheduledExecutorService, cf2 cf2Var, t53 t53Var, VersionInfoParcel versionInfoParcel) {
        this.f55887a = interfaceC21190o1;
        this.f55888b = context;
        this.f55889c = tf4Var;
        this.f55890d = scheduledExecutorService;
        this.f55891e = cf2Var;
        this.f55892f = t53Var;
        this.f55893g = versionInfoParcel;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceFutureC16850n m55334a(final Throwable th2) {
        sx2 sx2Var;
        this.f55889c.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.px2
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43966jc)).booleanValue();
                Throwable th3 = th2;
                if (zBooleanValue) {
                    C19070s.m92446l().m57513n(th3, "TopicsSignalUnsampled.fetchTopicsSignal");
                } else {
                    C19070s.m92446l().m57512m(th3, "TopicsSignal.fetchTopicsSignal");
                }
            }
        });
        if (th2 instanceof SecurityException) {
            sx2Var = new sx2("", 2, null);
        } else if (th2 instanceof IllegalStateException) {
            sx2Var = new sx2("", 3, null);
        } else if (th2 instanceof IllegalArgumentException) {
            sx2Var = new sx2("", 4, null);
        } else {
            sx2Var = th2 instanceof TimeoutException ? new sx2("", 5, null) : new sx2("", 0, null);
        }
        return jf4.m51318a(sx2Var);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:14:0x0066  */
    /* JADX WARN: Code duplicated, block: B:17:0x0079  */
    /* JADX WARN: Code duplicated, block: B:20:0x008c  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a0, code lost:
    
        if (java.util.Arrays.asList(r1.split(com.baidu.p055ar.util.SystemInfoUtil.COMMA)).contains(r5.f55888b.getPackageName()) != false) goto L30;
     */
    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceFutureC16850n mo46735k() {
        InterfaceFutureC16850n interfaceFutureC16850nM51320c;
        String str;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43949ic)).booleanValue() && this.f55887a.mo98940q()) {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f44020mc)).booleanValue()) {
                if (this.f55892f.f56827d.zzy != C16765r.b.DISABLED.m83927a()) {
                    if (this.f55893g.clientJarVersion >= ((Integer) C19327a0.m93451c().m58502d(b40.f43913gc)).intValue()) {
                        if (Build.VERSION.SDK_INT >= ((Integer) C19327a0.m93451c().m58502d(b40.f43931hc)).intValue()) {
                            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43877ec)).booleanValue()) {
                                str = (String) C19327a0.m93451c().m58502d(b40.f43895fc);
                                if (!TextUtils.isEmpty(str)) {
                                }
                            }
                            try {
                                interfaceFutureC16850nM51320c = jf4.m51326i(this.f55891e.m47773a(false), ((Integer) C19327a0.m93451c().m58502d(b40.f43984kc)).intValue(), timeUnit, this.f55890d);
                            } catch (Exception e10) {
                                interfaceFutureC16850nM51320c = jf4.m51320c(e10);
                            }
                            tf4 tf4Var = this.f55889c;
                            return jf4.m51326i((ze4) jf4.m51325h((ze4) jf4.m51327j(ze4.m58686C(interfaceFutureC16850nM51320c), new pe4() { // from class: com.google.android.gms.internal.ads.qx2
                                @Override // com.google.android.gms.internal.ads.pe4
                                /* JADX INFO: renamed from: a */
                                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                                    C12997b c12997b = (C12997b) obj;
                                    if (c12997b == null) {
                                        return jf4.m51318a(new sx2("", 1, null));
                                    }
                                    xc5 xc5VarM58202f0 = yc5.m58202f0();
                                    for (C12998c c12998c : c12997b.m70131a()) {
                                        vc5 vc5VarM57357f0 = wc5.m57357f0();
                                        vc5VarM57357f0.m56928A(c12998c.m70134c());
                                        vc5VarM57357f0.m56929B(c12998c.m70132a());
                                        vc5VarM57357f0.m56930C(c12998c.m70133b());
                                        xc5VarM58202f0.m57815A((wc5) vc5VarM57357f0.m48133v());
                                    }
                                    return jf4.m51318a(new sx2(Base64.encodeToString(((yc5) xc5VarM58202f0.m48133v()).m51687e(), 1), 1, null));
                                }
                            }, tf4Var), Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.ox2
                                @Override // com.google.android.gms.internal.ads.pe4
                                /* JADX INFO: renamed from: a */
                                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                                    return this.f54106a.m55334a((Throwable) obj);
                                }
                            }, tf4Var), ((Integer) C19327a0.m93451c().m58502d(b40.f43984kc)).intValue(), timeUnit, this.f55890d);
                        }
                    }
                }
            } else {
                if (this.f55893g.clientJarVersion >= ((Integer) C19327a0.m93451c().m58502d(b40.f43913gc)).intValue()) {
                    if (Build.VERSION.SDK_INT >= ((Integer) C19327a0.m93451c().m58502d(b40.f43931hc)).intValue()) {
                        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43877ec)).booleanValue()) {
                            str = (String) C19327a0.m93451c().m58502d(b40.f43895fc);
                            if (!TextUtils.isEmpty(str)) {
                            }
                        }
                        interfaceFutureC16850nM51320c = jf4.m51326i(this.f55891e.m47773a(false), ((Integer) C19327a0.m93451c().m58502d(b40.f43984kc)).intValue(), timeUnit, this.f55890d);
                        tf4 tf4Var2 = this.f55889c;
                        return jf4.m51326i((ze4) jf4.m51325h((ze4) jf4.m51327j(ze4.m58686C(interfaceFutureC16850nM51320c), new pe4() { // from class: com.google.android.gms.internal.ads.qx2
                            @Override // com.google.android.gms.internal.ads.pe4
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                                C12997b c12997b = (C12997b) obj;
                                if (c12997b == null) {
                                    return jf4.m51318a(new sx2("", 1, null));
                                }
                                xc5 xc5VarM58202f0 = yc5.m58202f0();
                                for (C12998c c12998c : c12997b.m70131a()) {
                                    vc5 vc5VarM57357f0 = wc5.m57357f0();
                                    vc5VarM57357f0.m56928A(c12998c.m70134c());
                                    vc5VarM57357f0.m56929B(c12998c.m70132a());
                                    vc5VarM57357f0.m56930C(c12998c.m70133b());
                                    xc5VarM58202f0.m57815A((wc5) vc5VarM57357f0.m48133v());
                                }
                                return jf4.m51318a(new sx2(Base64.encodeToString(((yc5) xc5VarM58202f0.m48133v()).m51687e(), 1), 1, null));
                            }
                        }, tf4Var2), Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.ox2
                            @Override // com.google.android.gms.internal.ads.pe4
                            /* JADX INFO: renamed from: a */
                            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                                return this.f54106a.m55334a((Throwable) obj);
                            }
                        }, tf4Var2), ((Integer) C19327a0.m93451c().m58502d(b40.f43984kc)).intValue(), timeUnit, this.f55890d);
                    }
                }
            }
        }
        return jf4.m51318a(new sx2("", -1, null));
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 56;
    }
}
