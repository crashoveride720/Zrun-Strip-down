package com.google.android.gms.internal.ads;

import android.view.View;
import android.webkit.WebView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Timer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ng3 implements zh3 {

    /* JADX INFO: renamed from: a */
    public final pg3 f53330a;

    /* JADX INFO: renamed from: b */
    public final WebView f53331b;

    /* JADX INFO: renamed from: c */
    public kj3 f53332c;

    /* JADX INFO: renamed from: d */
    public final HashMap f53333d;

    /* JADX INFO: renamed from: e */
    public final ph3 f53334e;

    /* JADX INFO: renamed from: f */
    public final yh3 f53335f;

    public ng3(pg3 pg3Var, WebView webView, boolean z10) {
        HashMap map = new HashMap();
        this.f53333d = map;
        this.f53334e = new ph3();
        si3.m55718a();
        this.f53330a = pg3Var;
        this.f53331b = webView;
        if (m53465d() != webView) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((zf3) it.next()).mo48204b(webView);
            }
            this.f53332c = new kj3(webView);
        }
        yh3 yh3Var = new yh3(this.f53331b, this);
        this.f53335f = yh3Var;
        yh3Var.m58234a();
    }

    /* JADX INFO: renamed from: b */
    public static ng3 m53462b(pg3 pg3Var, WebView webView, boolean z10) {
        return new ng3(pg3Var, webView, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zh3
    /* JADX INFO: renamed from: a */
    public final void mo53463a(String str, JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("adSessionId");
            if (!str.equals("startSession")) {
                if (!str.equals("finishSession")) {
                    vf3.f58454a.getClass();
                    return;
                }
                HashMap map = this.f53333d;
                zf3 zf3Var = (zf3) map.get(string);
                if (zf3Var != null) {
                    zf3Var.mo48205c();
                    map.remove(string);
                    return;
                }
                return;
            }
            hg3 hg3Var = hg3.DEFINED_BY_JAVASCRIPT;
            kg3 kg3Var = kg3.DEFINED_BY_JAVASCRIPT;
            og3 og3Var = og3.JAVASCRIPT;
            dg3 dg3Var = new dg3(ag3.m46224a(hg3Var, kg3Var, og3Var, og3Var, false), bg3.m46961a(this.f53330a, this.f53331b, null, null), string);
            this.f53333d.put(string, dg3Var);
            dg3Var.mo48204b(m53465d());
            for (oh3 oh3Var : this.f53334e.m54267a()) {
                dg3Var.mo48206d((View) oh3Var.m53882a().get(), oh3Var.m53884c(), oh3Var.m53885d());
            }
            dg3Var.mo48203a();
        } catch (JSONException e10) {
            pi3.m54286a("Error parsing JS message in JavaScriptSessionService.", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m53464c(mg3 mg3Var) {
        Iterator it = this.f53333d.values().iterator();
        while (it.hasNext()) {
            ((zf3) it.next()).mo48205c();
        }
        Timer timer = new Timer();
        timer.schedule(new lg3(this, mg3Var, timer), 1000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final View m53465d() {
        kj3 kj3Var = this.f53332c;
        if (kj3Var == null) {
            return null;
        }
        return (View) kj3Var.get();
    }

    @Override // com.google.android.gms.internal.ads.zh3
    /* JADX INFO: renamed from: e */
    public final String mo53466e() {
        return "omidJsSessionService";
    }

    /* JADX INFO: renamed from: f */
    public final void m53467f(View view, jg3 jg3Var, String str) {
        Iterator it = this.f53333d.values().iterator();
        while (it.hasNext()) {
            ((zf3) it.next()).mo48206d(view, jg3Var, "Ad overlay");
        }
        this.f53334e.m54268b(view, jg3Var, "Ad overlay");
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ yh3 m53468g() {
        return this.f53335f;
    }

    @Override // com.google.android.gms.internal.ads.zh3
    /* JADX INFO: renamed from: i */
    public final void mo53469i() {
        throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
    }
}
