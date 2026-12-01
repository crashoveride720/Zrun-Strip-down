package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ki3 extends fi3 {

    /* JADX INFO: renamed from: e */
    public WebView f51447e;

    /* JADX INFO: renamed from: f */
    public Long f51448f;

    /* JADX INFO: renamed from: g */
    public final Map f51449g;

    public ki3(String str, Map map, String str2) {
        super(str);
        this.f51448f = null;
        this.f51449g = map;
    }

    @Override // com.google.android.gms.internal.ads.fi3
    /* JADX INFO: renamed from: a */
    public final void mo49269a() {
        Context contextM54702b = qh3.m54701a().m54702b();
        WebView webView = new WebView(contextM54702b);
        this.f51447e = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f51447e.getSettings().setAllowContentAccess(false);
        this.f51447e.getSettings().setAllowFileAccess(false);
        this.f51447e.setWebViewClient((zg3.m58698a(this.f51447e) || !vg3.m56966a(contextM54702b).m56967b()) ? new ii3(this) : new hi3(this));
        m49271c(this.f51447e);
        sh3.m55670l(this.f51447e, null);
        Map map = this.f51449g;
        Iterator it = map.keySet().iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.f51448f = Long.valueOf(System.nanoTime());
    }

    @Override // com.google.android.gms.internal.ads.fi3
    /* JADX INFO: renamed from: b */
    public final void mo49270b() {
        super.mo49270b();
        new Handler().postDelayed(new ji3(this), Math.max(4000 - (this.f51448f == null ? 4000L : (System.nanoTime() - this.f51448f.longValue()) / 1000000), 2000L));
        this.f51447e = null;
    }

    @Override // com.google.android.gms.internal.ads.fi3
    /* JADX INFO: renamed from: k */
    public final void mo49279k(dg3 dg3Var, bg3 bg3Var) {
        JSONObject jSONObject = new JSONObject();
        Map mapM46965e = bg3Var.m46965e();
        Iterator it = mapM46965e.keySet().iterator();
        if (it.hasNext()) {
            throw null;
        }
        m49280l(dg3Var, bg3Var, jSONObject);
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ boolean m51822q(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String string = renderProcessGoneDetail.toString();
        String strValueOf = String.valueOf(webView);
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 37 + strValueOf.length());
        sb2.append("WebView renderer gone: ");
        sb2.append(string);
        sb2.append(" for WebView: ");
        sb2.append(strValueOf);
        Log.w("NativeBridge", sb2.toString());
        if (m49272d() == webView) {
            Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            m49271c(null);
        }
        if (webView == null) {
            return true;
        }
        webView.destroy();
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ WebView m51823r() {
        return this.f51447e;
    }
}
