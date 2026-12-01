package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.CookieManager;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class z72 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f60854a;

    /* JADX INFO: renamed from: b */
    public final bi5 f60855b;

    public z72(bi5 bi5Var, bi5 bi5Var2) {
        this.f60854a = bi5Var;
        this.f60855b = bi5Var2;
    }

    /* JADX INFO: renamed from: a */
    public static z72 m58556a(bi5 bi5Var, bi5 bi5Var2) {
        return new z72(bi5Var, bi5Var2);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        ia3 ia3Var = (ia3) this.f60854a.mo45900p();
        final CookieManager cookieManagerMo98860a = C19070s.m92444j().mo98860a((Context) this.f60855b.mo45900p());
        ca3 ca3Var = ca3.WEBVIEW_COOKIE;
        Objects.requireNonNull(ia3Var);
        return t93.m56052b(new Callable() { // from class: com.google.android.gms.internal.ads.u72
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                CookieManager cookieManager = cookieManagerMo98860a;
                if (cookieManager == null) {
                    return "";
                }
                return cookieManager.getCookie((String) C19327a0.m93451c().m58502d(b40.f43471H1));
            }
        }, ca3Var, ia3Var).m58572h(1L, TimeUnit.SECONDS).m58570f(Exception.class, new h93() { // from class: com.google.android.gms.internal.ads.q72
            @Override // com.google.android.gms.internal.ads.h93
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Object mo48183a(Object obj) {
                return "";
            }
        }).m58573i();
    }
}
