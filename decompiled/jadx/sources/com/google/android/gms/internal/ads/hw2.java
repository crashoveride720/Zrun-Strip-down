package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class hw2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final to0 f49519a;

    /* JADX INFO: renamed from: b */
    public final tf4 f49520b;

    /* JADX INFO: renamed from: c */
    public final Context f49521c;

    public hw2(to0 to0Var, tf4 tf4Var, Context context) {
        this.f49519a = to0Var;
        this.f49520b = tf4Var;
        this.f49521c = context;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ iw2 m50465a() {
        to0 to0Var = this.f49519a;
        Context context = this.f49521c;
        if (!to0Var.m56283b(context)) {
            return new iw2(null, null, null, null, null);
        }
        String strM56290i = to0Var.m56290i(context);
        String str = strM56290i == null ? "" : strM56290i;
        String strM56291j = to0Var.m56291j(context);
        String str2 = strM56291j == null ? "" : strM56291j;
        String strM56292k = to0Var.m56292k(context);
        String str3 = strM56292k == null ? "" : strM56292k;
        boolean zM56283b = to0Var.m56283b(context);
        Long l10 = null;
        String str4 = true != zM56283b ? null : "fa";
        if ("TIME_OUT".equals(str2)) {
            l10 = (Long) C19327a0.m93451c().m58502d(b40.f43830c1);
        }
        return new iw2(str, str2, str3, str4 == null ? "" : str4, l10);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f49520b.submit(new Callable() { // from class: com.google.android.gms.internal.ads.gw2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f48831a.m50465a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 34;
    }
}
