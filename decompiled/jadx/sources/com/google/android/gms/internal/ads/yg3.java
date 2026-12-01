package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class yg3 implements zh3 {

    /* JADX INFO: renamed from: a */
    public final yh3 f60244a;

    public yg3(WebView webView) {
        yh3 yh3Var = new yh3(webView, this);
        this.f60244a = yh3Var;
        yh3Var.m58234a();
    }

    /* JADX INFO: renamed from: b */
    public static yg3 m58216b(WebView webView) {
        return new yg3(webView);
    }

    @Override // com.google.android.gms.internal.ads.zh3
    /* JADX INFO: renamed from: a */
    public final void mo53463a(String str, JSONObject jSONObject) {
        if (!"attest".equals(str)) {
            vf3.f58454a.getClass();
            return;
        }
        try {
            String string = jSONObject.getString("mechanism");
            String string2 = jSONObject.getString("version");
            JSONObject jSONObject2 = jSONObject.getJSONObject("attestationArgs");
            ExecutorService executorService = oi3.f53913a;
            try {
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject2.get(next);
                    if (obj instanceof String) {
                        map.put(next, (String) obj);
                    }
                }
                map.put("version", string2);
                xg3.m57845a(qh3.m54701a().m54702b().getApplicationContext(), string, new sg3(map));
            } catch (Exception e10) {
                throw new RuntimeException("Failed to parse JSON to Map", e10);
            }
        } catch (Exception e11) {
            pi3.m54286a("Error processing attestation request", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.zh3
    /* JADX INFO: renamed from: e */
    public final String mo53466e() {
        return "omidJsAttestationListener";
    }

    @Override // com.google.android.gms.internal.ads.zh3
    /* JADX INFO: renamed from: i */
    public final void mo53469i() {
        vf3.f58454a.getClass();
    }
}
