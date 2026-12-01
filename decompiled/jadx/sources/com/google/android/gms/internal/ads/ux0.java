package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.webkit.WebView;
import androidx.webkit.ProfileStore;
import com.umeng.ccg.C11902a;
import java.lang.reflect.InvocationTargetException;
import p657ud.C19070s;
import p680vd.C19327a0;
import p695w5.C19665f;
import p695w5.C19666g;
import p695w5.InterfaceC19661b;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class ux0 {

    /* JADX INFO: renamed from: a */
    public InterfaceC19661b f58218a = null;

    /* JADX INFO: renamed from: a */
    public final void m56795a(WebView webView) {
        if (this.f58218a != null) {
            try {
                C19665f.m94095k(webView, "GMA_WEBVIEW_PROFILE");
                C21183m1.m98902k("WebViewCompat Profile is defined");
            } catch (IllegalStateException e10) {
                String strConcat = "WebViewCompat error: ".concat(e10.toString());
                int i10 = C21183m1.f102850b;
                C0195o.m907f(strConcat);
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f43863dg)).booleanValue()) {
                    C19070s.m92446l().m57511l(e10, "WebViewCompat.setProfile");
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m56796b(zx0 zx0Var) {
        ProfileStore profileStore;
        if (!C19666g.m94096a("MULTI_PROFILE")) {
            int i10 = C21183m1.f102850b;
            C0195o.m902a("WebViewFeature.MULTI_PROFILE is not supported");
            return;
        }
        try {
            profileStore = (ProfileStore) ym3.m58283a("androidx.webkit.ProfileStore", "getInstance", new xm3[0]);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e10) {
            String strValueOf = String.valueOf(e10.getMessage());
            int i11 = C21183m1.f102850b;
            C0195o.m902a("Unable to get ProfileStore instance: ".concat(strValueOf));
            try {
                profileStore = (ProfileStore) ym3.m58283a("androidx.webkit.ProfileStore$-CC", "getInstance", new xm3[0]);
            } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | IllegalStateException | NoSuchMethodException | InvocationTargetException e11) {
                C0195o.m902a("Unable to get ProfileStore instance: ".concat(String.valueOf(e11.getMessage())));
                profileStore = null;
            }
        }
        if (profileStore != null) {
            this.f58218a = profileStore.getOrCreateProfile("GMA_WEBVIEW_PROFILE");
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43845cg)).booleanValue()) {
                long jMo89627a = C19070s.m92449o().mo89627a() - zx0Var.f61342a;
                i22 i22VarM51083a = zx0Var.f61343b.m48964d().m51083a();
                i22VarM51083a.m50570c(C11902a.f67838w, "webview_p_l");
                i22VarM51083a.m50570c("webview_p_l", Long.toString(jMo89627a));
                i22VarM51083a.m50571d();
                return;
            }
            return;
        }
        int i12 = C21183m1.f102850b;
        C0195o.m907f("WebViewCompat failure: No instance");
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43845cg)).booleanValue()) {
            i22 i22VarM51083a2 = zx0Var.f61343b.m48964d().m51083a();
            i22VarM51083a2.m50570c(C11902a.f67838w, "webview_p_f");
            i22VarM51083a2.m50570c("webview_p_f", "No instance");
            i22VarM51083a2.m50571d();
        }
    }
}
