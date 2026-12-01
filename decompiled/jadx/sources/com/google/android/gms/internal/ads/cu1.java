package com.google.android.gms.internal.ads;

import ae.C0186f;
import ae.C0195o;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.baidu.tts.client.SpeechSynthesizer;
import com.google.android.gms.ads.internal.client.zzr;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21183m1;
import p781zd.C21204t0;

/* JADX INFO: loaded from: classes4.dex */
public final class cu1 {

    /* JADX INFO: renamed from: a */
    public final bz1 f45537a;

    /* JADX INFO: renamed from: b */
    public final px1 f45538b;

    /* JADX INFO: renamed from: c */
    public ViewTreeObserver.OnScrollChangedListener f45539c = null;

    public cu1(bz1 bz1Var, px1 px1Var) {
        this.f45537a = bz1Var;
        this.f45538b = px1Var;
    }

    /* JADX INFO: renamed from: f */
    public static final int m47943f(Context context, String str, int i10) {
        try {
            i10 = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        C19466x.m93622a();
        return C0186f.m854e(context, i10);
    }

    /* JADX INFO: renamed from: a */
    public final View m47944a(final View view, final WindowManager windowManager) throws iw0 {
        sv0 sv0VarM47411a = this.f45537a.m47411a(zzr.zzb(), null, null);
        sv0VarM47411a.mo54455y().setVisibility(4);
        sv0VarM47411a.mo54455y().setContentDescription("policy_validator");
        sv0VarM47411a.mo54429h1("/sendMessageToSdk", new eb0() { // from class: com.google.android.gms.internal.ads.bu1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f44733a.m47945b((sv0) obj, map);
            }
        });
        sv0VarM47411a.mo54429h1("/hideValidatorOverlay", new eb0() { // from class: com.google.android.gms.internal.ads.wt1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f59318a.m47946c(windowManager, view, (sv0) obj, map);
            }
        });
        sv0VarM47411a.mo54429h1("/open", new tb0(null, null, null, null, null, null, null));
        WeakReference weakReference = new WeakReference(sv0VarM47411a);
        eb0 eb0Var = new eb0() { // from class: com.google.android.gms.internal.ads.xt1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                this.f59882a.m47947d(view, windowManager, (sv0) obj, map);
            }
        };
        px1 px1Var = this.f45538b;
        px1Var.m54466h(weakReference, "/loadNativeAdPolicyViolations", eb0Var);
        px1Var.m54466h(new WeakReference(sv0VarM47411a), "/showValidatorOverlay", new eb0() { // from class: com.google.android.gms.internal.ads.yt1
            @Override // com.google.android.gms.internal.ads.eb0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46122a(Object obj, Map map) {
                int i10 = C21183m1.f102850b;
                C0195o.m902a("Show native ad policy validator overlay.");
                ((sv0) obj).mo54455y().setVisibility(0);
            }
        });
        return sv0VarM47411a.mo54455y();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m47945b(sv0 sv0Var, Map map) {
        this.f45538b.m54464f("sendMessageToNativeJs", map);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m47946c(WindowManager windowManager, View view, sv0 sv0Var, Map map) {
        int i10 = C21183m1.f102850b;
        C0195o.m902a("Hide native ad policy validator overlay.");
        sv0Var.mo54455y().setVisibility(8);
        if (sv0Var.mo54455y().getWindowToken() != null) {
            windowManager.removeView(sv0Var.mo54455y());
        }
        sv0Var.destroy();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (this.f45539c == null || viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnScrollChangedListener(this.f45539c);
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m47947d(final View view, final WindowManager windowManager, sv0 sv0Var, final Map map) {
        final sv0 sv0Var2;
        sv0Var.mo54418b0().mo48907R(new rx0() { // from class: com.google.android.gms.internal.ads.au1
            @Override // com.google.android.gms.internal.ads.rx0
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ void mo46580a(boolean z10, int i10, String str, String str2) {
                this.f43029a.m47948e(map, z10, i10, str, str2);
            }
        });
        if (map == null) {
            return;
        }
        Context context = view.getContext();
        int iM47943f = m47943f(context, (String) map.get("validator_width"), ((Integer) C19327a0.m93451c().m58502d(b40.f43428E9)).intValue());
        int iM47943f2 = m47943f(context, (String) map.get("validator_height"), ((Integer) C19327a0.m93451c().m58502d(b40.f43445F9)).intValue());
        int iM47943f3 = m47943f(context, (String) map.get("validator_x"), 0);
        int iM47943f4 = m47943f(context, (String) map.get("validator_y"), 0);
        sv0Var.mo54456y0(gy0.m50093c(iM47943f, iM47943f2));
        try {
            sv0Var.mo54453x().getSettings().setUseWideViewPort(((Boolean) C19327a0.m93451c().m58502d(b40.f43462G9)).booleanValue());
            sv0Var.mo54453x().getSettings().setLoadWithOverviewMode(((Boolean) C19327a0.m93451c().m58502d(b40.f43479H9)).booleanValue());
        } catch (NullPointerException unused) {
        }
        final WindowManager.LayoutParams layoutParamsM98983k = C21204t0.m98983k();
        layoutParamsM98983k.x = iM47943f3;
        layoutParamsM98983k.y = iM47943f4;
        windowManager.updateViewLayout(sv0Var.mo54455y(), layoutParamsM98983k);
        final String str = (String) map.get("orientation");
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            final int i10 = (("1".equals(str) || SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(str)) ? rect.bottom : rect.top) - iM47943f4;
            sv0Var2 = sv0Var;
            this.f45539c = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.gms.internal.ads.zt1
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final /* synthetic */ void onScrollChanged() {
                    Rect rect2 = new Rect();
                    if (view.getGlobalVisibleRect(rect2)) {
                        sv0 sv0Var3 = sv0Var2;
                        if (sv0Var3.mo54455y().getWindowToken() == null) {
                            return;
                        }
                        int i11 = i10;
                        WindowManager.LayoutParams layoutParams = layoutParamsM98983k;
                        String str2 = str;
                        if ("1".equals(str2) || SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(str2)) {
                            layoutParams.y = rect2.bottom - i11;
                        } else {
                            layoutParams.y = rect2.top - i11;
                        }
                        windowManager.updateViewLayout(sv0Var3.mo54455y(), layoutParams);
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnScrollChangedListener(this.f45539c);
            }
        } else {
            sv0Var2 = sv0Var;
        }
        String str2 = (String) map.get("overlay_url");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        sv0Var2.loadUrl(str2);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m47948e(Map map, boolean z10, int i10, String str, String str2) {
        HashMap map2 = new HashMap();
        map2.put("messageType", "validatorHtmlLoaded");
        map2.put("id", (String) map.get("id"));
        this.f45538b.m54464f("sendMessageToNativeJs", map2);
    }
}
