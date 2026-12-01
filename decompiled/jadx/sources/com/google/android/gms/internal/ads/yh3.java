package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import p695w5.C19665f;
import p695w5.C19666g;

/* JADX INFO: loaded from: classes4.dex */
public final class yh3 {

    /* JADX INFO: renamed from: a */
    public final WebView f60258a;

    /* JADX INFO: renamed from: b */
    public final zh3 f60259b;

    public yh3(WebView webView, zh3 zh3Var) {
        si3.m55719b(webView, "WebView is null");
        this.f60258a = webView;
        this.f60259b = zh3Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m58234a() {
        try {
            if (!C19666g.m94096a("WEB_MESSAGE_LISTENER")) {
                this.f60259b.mo53469i();
                return;
            }
            try {
                m58235b();
                C19665f.m94086b(this.f60258a, this.f60259b.mo53466e(), new HashSet(Arrays.asList("*")), new xh3(this));
            } catch (Exception e10) {
                pi3.m54286a("Error adding WebView listener", e10);
                this.f60259b.mo53469i();
            }
        } catch (NoClassDefFoundError unused) {
            this.f60259b.mo53469i();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m58235b() {
        C19665f.m94093i(this.f60258a, this.f60259b.mo53466e());
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m58236c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f60259b.mo53463a(jSONObject.getString("method"), jSONObject.getJSONObject("data"));
        } catch (JSONException e10) {
            pi3.m54286a("Error parsing JS message", e10);
        }
    }
}
