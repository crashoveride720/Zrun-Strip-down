package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class wu2 implements ww2 {

    /* JADX INFO: renamed from: c */
    public static String f59371c;

    /* JADX INFO: renamed from: a */
    public final tf4 f59372a;

    /* JADX INFO: renamed from: b */
    public final Context f59373b;

    public wu2(tf4 tf4Var, Context context) {
        this.f59372a = tf4Var;
        this.f59373b = context;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yu2 m57606a() {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44212x6)).booleanValue()) {
            return new yu2(null);
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43459G6)).booleanValue()) {
            return new yu2(C19070s.m92459y().mo55637h(this.f59373b));
        }
        if (f59371c == null) {
            f59371c = C19070s.m92459y().mo55637h(this.f59373b);
        }
        return new yu2(f59371c);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        return this.f59372a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.vu2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f58765a.m57606a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 27;
    }
}
