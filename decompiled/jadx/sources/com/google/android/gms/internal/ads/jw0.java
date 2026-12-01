package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.TrafficStats;
import android.os.StrictMode;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import p518og.InterfaceFutureC16850n;
import p657ud.C19052a;
import p657ud.C19070s;
import p657ud.InterfaceC19064m;

/* JADX INFO: loaded from: classes4.dex */
public final class jw0 {
    /* JADX INFO: renamed from: a */
    public static final sv0 m51503a(final Context context, final gy0 gy0Var, final String str, final boolean z10, final boolean z11, final C9017gs c9017gs, final j50 j50Var, final VersionInfoParcel versionInfoParcel, r40 r40Var, final InterfaceC19064m interfaceC19064m, final C19052a c19052a, final C9396qz c9396qz, final z43 z43Var, final c53 c53Var, final ce2 ce2Var, final x53 x53Var, final j22 j22Var) throws iw0 {
        b40.m46816a(context);
        try {
            final r40 r40Var2 = null;
            z64 z64Var = new z64(context, gy0Var, str, z10, z11, c9017gs, j50Var, versionInfoParcel, r40Var2, interfaceC19064m, c19052a, c9396qz, z43Var, c53Var, x53Var, j22Var, ce2Var) { // from class: com.google.android.gms.internal.ads.fw0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ Context f47757a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ gy0 f47758b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f47759c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f47760d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f47761e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ C9017gs f47762f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ j50 f47763g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ VersionInfoParcel f47764h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterfaceC19064m f47765i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ C19052a f47766j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ C9396qz f47767k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ z43 f47768l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ c53 f47769m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ x53 f47770n;

                /* JADX INFO: renamed from: o */
                public final /* synthetic */ j22 f47771o;

                /* JADX INFO: renamed from: p */
                public final /* synthetic */ ce2 f47772p;

                {
                    this.f47765i = interfaceC19064m;
                    this.f47766j = c19052a;
                    this.f47767k = c9396qz;
                    this.f47768l = z43Var;
                    this.f47769m = c53Var;
                    this.f47770n = x53Var;
                    this.f47771o = j22Var;
                    this.f47772p = ce2Var;
                }

                @Override // com.google.android.gms.internal.ads.z64
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Object mo46013k() {
                    gy0 gy0Var2 = this.f47758b;
                    String str2 = this.f47759c;
                    boolean z12 = this.f47760d;
                    boolean z13 = this.f47761e;
                    ce2 ce2Var2 = this.f47772p;
                    j22 j22Var2 = this.f47771o;
                    InterfaceC19064m interfaceC19064m2 = this.f47765i;
                    C19052a c19052a2 = this.f47766j;
                    C9396qz c9396qz2 = this.f47767k;
                    z43 z43Var2 = this.f47768l;
                    c53 c53Var2 = this.f47769m;
                    x53 x53Var2 = this.f47770n;
                    C9017gs c9017gs2 = this.f47762f;
                    j50 j50Var2 = this.f47763g;
                    VersionInfoParcel versionInfoParcel2 = this.f47764h;
                    Context context2 = this.f47757a;
                    try {
                        TrafficStats.setThreadStatsTag(BNMapObserver.EventMapView.EVENT_CLICKED_BASE_POI_LAYER);
                        int i10 = yw0.f60528d0;
                        pw0 pw0Var = new pw0(new yw0(new yx0(context2), gy0Var2, str2, z12, z13, c9017gs2, j50Var2, versionInfoParcel2, null, interfaceC19064m2, c19052a2, c9396qz2, z43Var2, c53Var2, x53Var2), j22Var2);
                        pw0Var.setWebViewClient(C19070s.m92444j().mo98872b(pw0Var, c9396qz2, z13, ce2Var2));
                        pw0Var.setWebChromeClient(new rv0(pw0Var));
                        return pw0Var;
                    } finally {
                        TrafficStats.clearThreadStatsTag();
                    }
                }
            };
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return (sv0) z64Var.mo46013k();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th2) {
            throw new iw0("Webview initialization failed.", th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceFutureC16850n m51504b(final Context context, final VersionInfoParcel versionInfoParcel, final String str, final C9017gs c9017gs, final C19052a c19052a, final ce2 ce2Var, final x53 x53Var, final j22 j22Var) {
        return jf4.m51323f(new oe4() { // from class: com.google.android.gms.internal.ads.hw0
            @Override // com.google.android.gms.internal.ads.oe4
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceFutureC16850n mo46656k() throws iw0 {
                C19070s.m92442h();
                Context context2 = context;
                gy0 gy0VarM50092b = gy0.m50092b();
                C19052a c19052a2 = c19052a;
                C9396qz c9396qzM54890a = C9396qz.m54890a();
                ce2 ce2Var2 = ce2Var;
                x53 x53Var2 = x53Var;
                j22 j22Var2 = j22Var;
                sv0 sv0VarM51503a = jw0.m51503a(context2, gy0VarM50092b, "", false, false, c9017gs, null, versionInfoParcel, null, null, c19052a2, c9396qzM54890a, null, null, ce2Var2, x53Var2, j22Var2);
                final oq0 oq0VarM53973f = oq0.m53973f(sv0VarM51503a);
                sv0VarM51503a.mo54418b0().mo48907R(new rx0() { // from class: com.google.android.gms.internal.ads.gw0
                    @Override // com.google.android.gms.internal.ads.rx0
                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ void mo46580a(boolean z10, int i10, String str2, String str3) {
                        oq0VarM53973f.m53974g();
                    }
                });
                sv0VarM51503a.loadUrl(str);
                return oq0VarM53973f;
            }
        }, kq0.f51522f);
    }
}
