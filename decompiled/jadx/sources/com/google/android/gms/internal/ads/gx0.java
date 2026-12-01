package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class gx0 {

    /* JADX INFO: renamed from: a */
    public final fx0 f48850a;

    /* JADX INFO: renamed from: b */
    public final hx0 f48851b;

    public gx0(hx0 hx0Var, fx0 fx0Var) {
        this.f48850a = fx0Var;
        this.f48851b = hx0Var;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m50078a(String str) {
        this.f48850a.mo48950a(Uri.parse(str));
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            C21183m1.m98902k("Click string is empty, not proceeding.");
            return "";
        }
        hx0 hx0Var = this.f48851b;
        C9017gs c9017gsMo54039i0 = ((ox0) hx0Var).mo54039i0();
        if (c9017gsMo54039i0 == null) {
            C21183m1.m98902k("Signal utils is empty, ignoring.");
            return "";
        }
        InterfaceC8831bs interfaceC8831bsM49852b = c9017gsMo54039i0.m49852b();
        if (interfaceC8831bsM49852b == null) {
            C21183m1.m98902k("Signals object is empty, ignoring.");
            return "";
        }
        if (hx0Var.getContext() != null) {
            return interfaceC8831bsM49852b.mo47246f(hx0Var.getContext(), str, ((qx0) hx0Var).mo54455y(), hx0Var.mo50473I0());
        }
        C21183m1.m98902k("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignals() {
        hx0 hx0Var = this.f48851b;
        C9017gs c9017gsMo54039i0 = ((ox0) hx0Var).mo54039i0();
        if (c9017gsMo54039i0 == null) {
            C21183m1.m98902k("Signal utils is empty, ignoring.");
            return "";
        }
        InterfaceC8831bs interfaceC8831bsM49852b = c9017gsMo54039i0.m49852b();
        if (interfaceC8831bsM49852b == null) {
            C21183m1.m98902k("Signals object is empty, ignoring.");
            return "";
        }
        if (hx0Var.getContext() != null) {
            return interfaceC8831bsM49852b.mo47249i(hx0Var.getContext(), ((qx0) hx0Var).mo54455y(), hx0Var.mo50473I0());
        }
        C21183m1.m98902k("Context is null, ignoring.");
        return "";
    }

    @JavascriptInterface
    public String getViewSignalsJson() {
        hx0 hx0Var = this.f48851b;
        b40.m46816a(hx0Var.getContext());
        String viewSignals = getViewSignals();
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43604Of)).booleanValue()) {
            return viewSignals;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ms", viewSignals);
            tx0 tx0VarMo54418b0 = ((sv0) hx0Var).mo54418b0();
            kd1 kd1VarMo48932r = tx0VarMo54418b0 != null ? tx0VarMo54418b0.mo48932r() : null;
            if (kd1VarMo48932r != null) {
                long jM51777a = kd1VarMo48932r.m51777a();
                if (jM51777a > 0) {
                    jSONObject.put("plcmtid", jM51777a);
                }
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            C21183m1.m98903l("Error constructing JSON.", e10);
            return "";
        }
    }

    @JavascriptInterface
    public void notify(final String str) {
        if (!TextUtils.isEmpty(str)) {
            C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.dx0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f46250a.m50078a(str);
                }
            });
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("URL is empty, ignoring message");
        }
    }
}
