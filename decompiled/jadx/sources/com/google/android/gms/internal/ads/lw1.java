package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import p518og.InterfaceFutureC16850n;
import p657ud.C19053b;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class lw1 {

    /* JADX INFO: renamed from: a */
    public final t53 f52293a;

    /* JADX INFO: renamed from: b */
    public final Executor f52294b;

    /* JADX INFO: renamed from: c */
    public final bz1 f52295c;

    /* JADX INFO: renamed from: d */
    public final vx1 f52296d;

    /* JADX INFO: renamed from: e */
    public final Context f52297e;

    /* JADX INFO: renamed from: f */
    public final j22 f52298f;

    /* JADX INFO: renamed from: g */
    public final nd3 f52299g;

    /* JADX INFO: renamed from: h */
    public final qd2 f52300h;

    /* JADX INFO: renamed from: i */
    public final gd1 f52301i;

    /* JADX INFO: renamed from: j */
    public final e22 f52302j;

    /* JADX INFO: renamed from: k */
    public final n32 f52303k;

    public lw1(t53 t53Var, Executor executor, bz1 bz1Var, Context context, j22 j22Var, nd3 nd3Var, qd2 qd2Var, vx1 vx1Var, e22 e22Var, n32 n32Var, gd1 gd1Var) {
        this.f52293a = t53Var;
        this.f52294b = executor;
        this.f52295c = bz1Var;
        this.f52297e = context;
        this.f52298f = j22Var;
        this.f52299g = nd3Var;
        this.f52300h = qd2Var;
        this.f52296d = vx1Var;
        this.f52302j = e22Var;
        this.f52303k = n32Var;
        this.f52301i = gd1Var;
    }

    /* JADX INFO: renamed from: j */
    public static final void m52489j(sv0 sv0Var) {
        sv0Var.mo54429h1("/videoClicked", db0.f45811h);
        sv0Var.mo54418b0().mo48936u(true);
        sv0Var.mo54429h1("/getNativeAdViewSignals", db0.f45822s);
        sv0Var.mo54429h1("/getNativeClickMeta", db0.f45823t);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m52490a(final JSONObject jSONObject, final C19053b c19053b, final ho0 ho0Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue()) {
            this.f52302j.m48502f(s12.NATIVE_ASSETS_LOADING_VIDEO_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        InterfaceFutureC16850n interfaceFutureC16850nM51318a = jf4.m51318a(null);
        pe4 pe4Var = new pe4() { // from class: com.google.android.gms.internal.ads.gw1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f48828a.m52494e(c19053b, ho0Var, obj);
            }
        };
        Executor executor = this.f52294b;
        return jf4.m51327j(jf4.m51327j(interfaceFutureC16850nM51318a, pe4Var, executor), new pe4() { // from class: com.google.android.gms.internal.ads.kw1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f51701a.m52492c(jSONObject, (sv0) obj);
            }
        }, executor);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m52491b(final String str, final String str2, final z43 z43Var, final c53 c53Var, final zzr zzrVar, final C19053b c19053b, final ho0 ho0Var) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43832c3)).booleanValue()) {
            this.f52302j.m48502f(s12.NATIVE_ASSETS_LOADING_VIDEO_COMPOSITION_START.m55406a(), C19070s.m92449o().mo89628b());
        }
        return jf4.m51327j(jf4.m51318a(null), new pe4() { // from class: com.google.android.gms.internal.ads.ew1
            @Override // com.google.android.gms.internal.ads.pe4
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceFutureC16850n mo46697a(Object obj) {
                return this.f47187a.m52493d(zzrVar, z43Var, c53Var, c19053b, ho0Var, str, str2, obj);
            }
        }, this.f52294b);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceFutureC16850n m52492c(JSONObject jSONObject, final sv0 sv0Var) {
        zzbtf zzbtfVar = this.f52293a.f56825b;
        final oq0 oq0VarM53973f = oq0.m53973f(sv0Var);
        if (zzbtfVar != null) {
            sv0Var.mo54456y0(gy0.m50095e());
        } else {
            sv0Var.mo54456y0(gy0.m50094d());
        }
        sv0Var.mo54418b0().mo48907R(new rx0() { // from class: com.google.android.gms.internal.ads.jw1
            @Override // com.google.android.gms.internal.ads.rx0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46580a(boolean z10, int i10, String str, String str2) {
                this.f51006a.m52496g(sv0Var, oq0VarM53973f, z10, i10, str, str2);
            }
        });
        sv0Var.mo49204e("google.afma.nativeAds.renderVideo", jSONObject);
        return oq0VarM53973f;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceFutureC16850n m52493d(zzr zzrVar, z43 z43Var, c53 c53Var, C19053b c19053b, ho0 ho0Var, String str, String str2, Object obj) throws iw0 {
        final sv0 sv0VarM47411a = this.f52295c.m47411a(zzrVar, z43Var, c53Var);
        final oq0 oq0VarM53973f = oq0.m53973f(sv0VarM47411a);
        if (this.f52293a.f56825b != null) {
            m52498i(sv0VarM47411a, c19053b, ho0Var);
            sv0VarM47411a.mo54456y0(gy0.m50095e());
        } else {
            sx1 sx1VarM57185a = this.f52296d.m57185a();
            tx0 tx0VarMo54418b0 = sv0VarM47411a.mo54418b0();
            s30 s30Var = b40.f43553Lf;
            tx0VarMo54418b0.mo48893I(sx1VarM57185a, sx1VarM57185a, sx1VarM57185a, sx1VarM57185a, sx1VarM57185a, false, null, !((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() ? new C19053b(this.f52297e, null, null) : c19053b, null, true != ((Boolean) C19327a0.m93451c().m58502d(s30Var)).booleanValue() ? null : ho0Var, this.f52300h, this.f52299g, this.f52298f, null, sx1VarM57185a, null, null, null, null, this.f52303k, null, null, this.f52301i);
            m52489j(sv0VarM47411a);
        }
        sv0VarM47411a.mo54418b0().mo48907R(new rx0() { // from class: com.google.android.gms.internal.ads.iw1
            @Override // com.google.android.gms.internal.ads.rx0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46580a(boolean z10, int i10, String str3, String str4) {
                this.f50104a.m52495f(sv0VarM47411a, oq0VarM53973f, z10, i10, str3, str4);
            }
        });
        sv0VarM47411a.mo54431i1(str, str2, null);
        return oq0VarM53973f;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceFutureC16850n m52494e(C19053b c19053b, ho0 ho0Var, Object obj) throws iw0 {
        sv0 sv0VarM47411a = this.f52295c.m47411a(zzr.zzb(), null, null);
        final oq0 oq0VarM53973f = oq0.m53973f(sv0VarM47411a);
        m52498i(sv0VarM47411a, c19053b, ho0Var);
        sv0VarM47411a.mo54418b0().mo48898L(new sx0() { // from class: com.google.android.gms.internal.ads.hw1
            @Override // com.google.android.gms.internal.ads.sx0
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ void mo50464k() {
                oq0VarM53973f.m53974g();
            }
        });
        sv0VarM47411a.loadUrl((String) C19327a0.m93451c().m58502d(b40.f43695U4));
        return oq0VarM53973f;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m52495f(sv0 sv0Var, oq0 oq0Var, boolean z10, int i10, String str, String str2) {
        if (z10) {
            zzfw zzfwVar = this.f52293a.f56824a;
            if (zzfwVar != null && sv0Var.mo50849H0() != null) {
                sv0Var.mo50849H0().m47377b6(zzfwVar);
            }
            oq0Var.m53974g();
            return;
        }
        int length = String.valueOf(i10).length();
        StringBuilder sb2 = new StringBuilder(length + 63 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb2.append("Html video Web View failed to load. Error code: ");
        sb2.append(i10);
        sb2.append(", Description: ");
        sb2.append(str);
        sb2.append(", Failing URL: ");
        sb2.append(str2);
        oq0Var.m54792d(new wi2(1, sb2.toString()));
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ void m52496g(sv0 sv0Var, oq0 oq0Var, boolean z10, int i10, String str, String str2) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43852d5)).booleanValue()) {
            m52497h(sv0Var, oq0Var);
            return;
        }
        if (z10) {
            m52497h(sv0Var, oq0Var);
            return;
        }
        int length = String.valueOf(i10).length();
        StringBuilder sb2 = new StringBuilder(length + 64 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
        sb2.append("Native Video WebView failed to load. Error code: ");
        sb2.append(i10);
        sb2.append(", Description: ");
        sb2.append(str);
        sb2.append(", Failing URL: ");
        sb2.append(str2);
        oq0Var.m54792d(new wi2(1, sb2.toString()));
    }

    /* JADX INFO: renamed from: h */
    public final void m52497h(sv0 sv0Var, oq0 oq0Var) {
        zzfw zzfwVar = this.f52293a.f56824a;
        if (zzfwVar != null && sv0Var.mo50849H0() != null) {
            sv0Var.mo50849H0().m47377b6(zzfwVar);
        }
        oq0Var.m53974g();
    }

    /* JADX INFO: renamed from: i */
    public final void m52498i(sv0 sv0Var, C19053b c19053b, ho0 ho0Var) {
        n32 n32Var;
        m52489j(sv0Var);
        sv0Var.mo54429h1("/video", db0.f45815l);
        sv0Var.mo54429h1("/videoMeta", db0.f45816m);
        sv0Var.mo54429h1("/precache", new yt0());
        sv0Var.mo54429h1("/delayPageLoaded", db0.f45819p);
        sv0Var.mo54429h1("/instrument", db0.f45817n);
        sv0Var.mo54429h1("/log", db0.f45810g);
        sv0Var.mo54429h1("/click", db0.m48145b(null, null));
        if (this.f52293a.f56825b != null) {
            sv0Var.mo54418b0().mo48934s(true);
            sv0Var.mo54429h1("/open", new tb0(true != ((Boolean) C19327a0.m93451c().m58502d(b40.f43553Lf)).booleanValue() ? null : c19053b, null, null, null, null, null, this.f52301i));
        } else {
            sv0Var.mo54418b0().mo48934s(false);
        }
        if (C19070s.m92438d().m56283b(sv0Var.getContext())) {
            Map map = new HashMap();
            if (sv0Var.mo51491A() != null) {
                map = sv0Var.mo51491A().f60786w0;
            }
            sv0Var.mo54429h1("/logScionEvent", new kb0(sv0Var.getContext(), map));
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43553Lf)).booleanValue()) {
            sv0Var.mo54418b0().mo48933r1(c19053b);
            sv0Var.mo54418b0().mo48938w(ho0Var);
        }
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43750X8)).booleanValue() || (n32Var = this.f52303k) == null) {
            return;
        }
        sv0Var.mo54429h1("/onDeviceStorageEvent", new nb0(n32Var));
    }
}
