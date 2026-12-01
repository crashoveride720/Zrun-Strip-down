package com.google.android.gms.internal.ads;

import ae.C0202v;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.InputEvent;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class r41 {

    /* JADX INFO: renamed from: a */
    public final Context f55340a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21190o1 f55341b;

    /* JADX INFO: renamed from: c */
    public final ze2 f55342c;

    /* JADX INFO: renamed from: d */
    public final gz1 f55343d;

    /* JADX INFO: renamed from: e */
    public final tf4 f55344e;

    /* JADX INFO: renamed from: f */
    public final Executor f55345f;

    /* JADX INFO: renamed from: g */
    public final ScheduledExecutorService f55346g;

    /* JADX INFO: renamed from: h */
    public cl0 f55347h;

    /* JADX INFO: renamed from: i */
    public cl0 f55348i;

    public r41(Context context, InterfaceC21190o1 interfaceC21190o1, ze2 ze2Var, gz1 gz1Var, tf4 tf4Var, tf4 tf4Var2, ScheduledExecutorService scheduledExecutorService) {
        this.f55340a = context;
        this.f55341b = interfaceC21190o1;
        this.f55342c = ze2Var;
        this.f55343d = gz1Var;
        this.f55344e = tf4Var;
        this.f55345f = tf4Var2;
        this.f55346g = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m54950c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains((CharSequence) C19327a0.m93451c().m58502d(b40.f43736Wb));
    }

    /* JADX INFO: renamed from: a */
    public final void m54951a(String str, nd3 nd3Var, Random random, C0202v c0202v) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        jf4.m51336s(jf4.m51326i(m54960k(str, this.f55343d.m50113b(), random), ((Integer) C19327a0.m93451c().m58502d(b40.f43841cc)).intValue(), TimeUnit.MILLISECONDS, this.f55346g), new k41(this, nd3Var, str, c0202v), this.f55344e);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m54952b(final String str, Random random) {
        return TextUtils.isEmpty(str) ? jf4.m51318a(str) : jf4.m51325h(m54960k(str, this.f55343d.m50113b(), random), Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.q41
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f54797a.m54953d(str, (Throwable) obj);
            }
        }, this.f55344e);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceFutureC16850n m54953d(String str, final Throwable th2) {
        this.f55344e.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.p41
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f54206a.m54957h(th2);
            }
        });
        return jf4.m51318a(str);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceFutureC16850n m54954e(final Uri.Builder builder, String str, InputEvent inputEvent, Integer num) {
        if (num.intValue() != 1) {
            builder.appendQueryParameter((String) C19327a0.m93451c().m58502d(b40.f43770Yb), "10");
            return jf4.m51318a(builder.toString());
        }
        Uri.Builder builderBuildUpon = builder.build().buildUpon();
        builderBuildUpon.appendQueryParameter((String) C19327a0.m93451c().m58502d(b40.f43787Zb), "1");
        builderBuildUpon.appendQueryParameter((String) C19327a0.m93451c().m58502d(b40.f43770Yb), "12");
        if (str.contains((CharSequence) C19327a0.m93451c().m58502d(b40.f43805ac))) {
            builderBuildUpon.authority((String) C19327a0.m93451c().m58502d(b40.f43823bc));
        }
        return (ze4) jf4.m51327j(ze4.m58686C(this.f55342c.m58679b(builderBuildUpon.build(), inputEvent)), new pe4() { // from class: com.google.android.gms.internal.ads.n41
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                String str2 = (String) C19327a0.m93451c().m58502d(b40.f43770Yb);
                Uri.Builder builder2 = builder;
                builder2.appendQueryParameter(str2, "12");
                return jf4.m51318a(builder2.toString());
            }
        }, this.f55345f);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceFutureC16850n m54955f(Uri.Builder builder, final Throwable th2) {
        this.f55344e.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.o41
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f53660a.m54956g(th2);
            }
        });
        builder.appendQueryParameter((String) C19327a0.m93451c().m58502d(b40.f43770Yb), "9");
        return jf4.m51318a(builder.toString());
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m54956g(Throwable th2) {
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43859dc)).booleanValue();
        Context context = this.f55340a;
        if (zBooleanValue) {
            cl0 cl0VarM46325e = al0.m46325e(context);
            this.f55348i = cl0VarM46325e;
            cl0VarM46325e.mo46331b(th2, "AttributionReporting");
        } else {
            cl0 cl0VarM46323c = al0.m46323c(context);
            this.f55347h = cl0VarM46323c;
            cl0VarM46323c.mo46331b(th2, "AttributionReportingSampled");
        }
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ void m54957h(Throwable th2) {
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43859dc)).booleanValue();
        Context context = this.f55340a;
        if (zBooleanValue) {
            cl0 cl0VarM46325e = al0.m46325e(context);
            this.f55348i = cl0VarM46325e;
            cl0VarM46325e.mo46331b(th2, "AttributionReporting.getUpdatedUrlAndRegisterSource");
        } else {
            cl0 cl0VarM46323c = al0.m46323c(context);
            this.f55347h = cl0VarM46323c;
            cl0VarM46323c.mo46331b(th2, "AttributionReportingSampled.getUpdatedUrlAndRegisterSource");
        }
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Context m54958i() {
        return this.f55340a;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ tf4 m54959j() {
        return this.f55344e;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n m54960k(final String str, final InputEvent inputEvent, Random random) {
        try {
            if (!str.contains((CharSequence) C19327a0.m93451c().m58502d(b40.f43736Wb)) || this.f55341b.mo98918R0()) {
                return jf4.m51318a(str);
            }
            final Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter((String) C19327a0.m93451c().m58502d(b40.f43753Xb), String.valueOf(random.nextInt(Integer.MAX_VALUE)));
            if (inputEvent != null) {
                return (ze4) jf4.m51325h((ze4) jf4.m51327j(ze4.m58686C(this.f55342c.m58678a()), new pe4() { // from class: com.google.android.gms.internal.ads.l41
                    @Override // com.google.android.gms.internal.ads.pe4
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                        return this.f51819a.m54954e(builderBuildUpon, str, inputEvent, (Integer) obj);
                    }
                }, this.f55345f), Throwable.class, new pe4() { // from class: com.google.android.gms.internal.ads.m41
                    @Override // com.google.android.gms.internal.ads.pe4
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                        return this.f52419a.m54955f(builderBuildUpon, (Throwable) obj);
                    }
                }, this.f55344e);
            }
            builderBuildUpon.appendQueryParameter((String) C19327a0.m93451c().m58502d(b40.f43770Yb), "11");
            return jf4.m51318a(builderBuildUpon.toString());
        } catch (Exception e10) {
            return jf4.m51320c(e10);
        }
    }
}
