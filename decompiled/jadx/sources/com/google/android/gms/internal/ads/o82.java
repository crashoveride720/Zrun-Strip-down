package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.InputStreamReader;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class o82 implements x92 {

    /* JADX INFO: renamed from: h */
    public static final Pattern f53719h = Pattern.compile("Received error HTTP response code: (.*)");

    /* JADX INFO: renamed from: a */
    public final o72 f53720a;

    /* JADX INFO: renamed from: b */
    public final tf4 f53721b;

    /* JADX INFO: renamed from: c */
    public final t53 f53722c;

    /* JADX INFO: renamed from: d */
    public final ScheduledExecutorService f53723d;

    /* JADX INFO: renamed from: e */
    public final mc2 f53724e;

    /* JADX INFO: renamed from: f */
    public final hb3 f53725f;

    /* JADX INFO: renamed from: g */
    public final Context f53726g;

    public o82(Context context, t53 t53Var, o72 o72Var, tf4 tf4Var, ScheduledExecutorService scheduledExecutorService, mc2 mc2Var, hb3 hb3Var) {
        this.f53726g = context;
        this.f53722c = t53Var;
        this.f53720a = o72Var;
        this.f53721b = tf4Var;
        this.f53723d = scheduledExecutorService;
        this.f53724e = mc2Var;
        this.f53725f = hb3Var;
    }

    @Override // com.google.android.gms.internal.ads.x92
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo53755a(zzcch zzcchVar) {
        Context context = this.f53726g;
        InterfaceFutureC16850n interfaceFutureC16850nM53751a = this.f53720a.m53751a(zzcchVar);
        xa3 xa3VarM57782f = xa3.m57782f(context, 11);
        gb3.m49673b(interfaceFutureC16850nM53751a, xa3VarM57782f);
        InterfaceFutureC16850n interfaceFutureC16850nM51327j = jf4.m51327j(interfaceFutureC16850nM53751a, new pe4() { // from class: com.google.android.gms.internal.ads.n82
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f53186a.m53756b((z92) obj);
            }
        }, this.f53721b);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43612P6)).booleanValue()) {
            interfaceFutureC16850nM51327j = jf4.m51325h(jf4.m51326i(interfaceFutureC16850nM51327j, ((Integer) C19327a0.m93451c().m58502d(b40.f43629Q6)).intValue(), TimeUnit.SECONDS, this.f53723d), TimeoutException.class, new pe4() { // from class: com.google.android.gms.internal.ads.m82
                @Override // com.google.android.gms.internal.ads.pe4
                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                    return jf4.m51320c(new g72(5));
                }
            }, kq0.f51524h);
        }
        gb3.m49675d(interfaceFutureC16850nM51327j, this.f53725f, xa3VarM57782f);
        jf4.m51336s(interfaceFutureC16850nM51327j, new l82(this), kq0.f51524h);
        return interfaceFutureC16850nM51327j;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceFutureC16850n m53756b(z92 z92Var) {
        return jf4.m51318a(new l53(new h53(this.f53722c), k53.m51662a(new InputStreamReader(z92Var.m58563a()), z92Var.m58564b().zzm)));
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ mc2 m53757c() {
        return this.f53724e;
    }
}
