package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.util.Collections;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public class ix0 extends ew0 {
    public ix0(sv0 sv0Var, C9396qz c9396qz, boolean z10, ce2 ce2Var) {
        super(sv0Var, c9396qz, z10, new lj0(sv0Var, sv0Var.mo54445r(), new h30(sv0Var.getContext())), null, ce2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P0 */
    public final WebResourceResponse m50935P0(WebView webView, String str, Map map) {
        String str2;
        if (!(webView instanceof sv0)) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        sv0 sv0Var = (sv0) webView;
        ho0 ho0Var = this.f47185y;
        if (ho0Var != null) {
            ho0Var.mo48293a(str, map, 1);
        }
        xl3.m57895a();
        cm3 cm3Var = cm3.f45422a;
        if (!"mraid.js".equalsIgnoreCase(Uri.parse(str).getLastPathSegment())) {
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            return super.m48922k(str, map);
        }
        if (sv0Var.mo54418b0() != null) {
            sv0Var.mo54418b0().mo48914b();
        }
        if (sv0Var.mo53638b().m50097g()) {
            str2 = (String) C19327a0.m93451c().m58502d(b40.f43487I0);
        } else if (sv0Var.mo54437m0()) {
            str2 = (String) C19327a0.m93451c().m58502d(b40.f43470H0);
        } else {
            str2 = (String) C19327a0.m93451c().m58502d(b40.f43453G0);
        }
        C19070s.m92441g();
        return C21148d2.m98833k0(sv0Var.getContext(), sv0Var.mo50860f().afmaVersion, str2);
    }
}
