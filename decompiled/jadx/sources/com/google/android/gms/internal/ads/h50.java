package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.umeng.analytics.pro.C11869f;
import java.util.Date;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import ke.C15330a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p370he.C14255b;
import p370he.C14272g1;
import p370he.C14304u0;
import p490n6.C16412h0;
import p501o.C16617b;
import p501o.C16618c;
import p501o.C16621f;
import p515od.C16754g;
import p515od.EnumC16748c;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class h50 {

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f49094a;

    /* JADX INFO: renamed from: b */
    public final C14304u0 f49095b;

    /* JADX INFO: renamed from: c */
    public final C14255b f49096c;

    /* JADX INFO: renamed from: d */
    public final p22 f49097d;

    /* JADX INFO: renamed from: e */
    public Runnable f49098e;

    /* JADX INFO: renamed from: f */
    public e50 f49099f;

    /* JADX INFO: renamed from: g */
    public C16621f f49100g;

    /* JADX INFO: renamed from: h */
    public String f49101h;

    /* JADX INFO: renamed from: i */
    public long f49102i = 0;

    /* JADX INFO: renamed from: j */
    public long f49103j;

    /* JADX INFO: renamed from: k */
    public JSONArray f49104k;

    /* JADX INFO: renamed from: l */
    public Context f49105l;

    public h50(ScheduledExecutorService scheduledExecutorService, C14304u0 c14304u0, C14255b c14255b, p22 p22Var) {
        this.f49094a = scheduledExecutorService;
        this.f49095b = c14304u0;
        this.f49096c = c14255b;
        this.f49097d = p22Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m50167a(Context context, C16618c c16618c, String str, C16617b c16617b) {
        if (context == null) {
            C16412h0.m82600a("App Context parameter is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C16412h0.m82600a("Origin parameter is empty or null");
            return;
        }
        if (c16618c == null) {
            C16412h0.m82600a("CustomTabsClient parameter is null");
            return;
        }
        this.f49105l = context;
        this.f49101h = str;
        p22 p22Var = this.f49097d;
        e50 e50Var = new e50(this, c16617b, p22Var);
        this.f49099f = e50Var;
        C16621f c16621fM83279e = c16618c.m83279e(e50Var);
        this.f49100g = c16621fM83279e;
        if (c16621fM83279e == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("CustomTabsClient failed to create new session.");
        }
        C14272g1.m75000e(p22Var, null, "pact_action", new Pair("pe", "pact_init"));
    }

    /* JADX INFO: renamed from: b */
    public final C16621f m50168b() {
        return this.f49100g;
    }

    /* JADX INFO: renamed from: c */
    public final void m50169c() {
        this.f49102i = C19070s.m92449o().mo89627a() + ((long) ((Integer) C19327a0.m93451c().m58502d(b40.f43430Eb)).intValue());
        if (this.f49098e == null) {
            this.f49098e = new Runnable() { // from class: com.google.android.gms.internal.ads.g50
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f48140a.m50174h();
                }
            };
        }
        m50174h();
    }

    /* JADX INFO: renamed from: d */
    public final void m50170d(String str) {
        try {
            C16621f c16621f = this.f49100g;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("gsppack", true);
            jSONObject.put("fpt", new Date(this.f49103j).toString());
            m50177k(jSONObject);
            if (((Boolean) j60.f50652c.m53280e()).booleanValue()) {
                jSONObject.put("as", this.f49096c.m74978b());
            }
            c16621f.m83301g(jSONObject.toString(), null);
            f50 f50Var = new f50(this, str);
            if (((Boolean) j60.f50654e.m53280e()).booleanValue()) {
                this.f49095b.m75055b(this.f49100g, f50Var);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("query_info_type", "requester_type_6");
            C15330a.m79277a(this.f49105l, EnumC16748c.BANNER, new C16754g.a().m83858c(AdMobAdapter.class, bundle).m83885k(), f50Var);
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error creating JSON: ", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public final JSONObject m50171e(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put(C11869f.f67394U, str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) j60.f50654e.m53280e()).booleanValue() ? ((Long) j60.f50657h.m53280e()).longValue() : 0L);
        m50177k(jSONObject);
        if (((Boolean) j60.f50652c.m53280e()).booleanValue()) {
            jSONObject.put("as", this.f49096c.m74978b());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: f */
    public final JSONObject m50172f(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("paw_id", str);
        jSONObject.put("signal", str2);
        jSONObject.put("sdk_ttl_ms", ((Boolean) j60.f50654e.m53280e()).booleanValue() ? ((Long) j60.f50657h.m53280e()).longValue() : 0L);
        m50177k(jSONObject);
        if (((Boolean) j60.f50652c.m53280e()).booleanValue()) {
            jSONObject.put("as", this.f49096c.m74978b());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: g */
    public final void m50173g(long j10) {
        this.f49103j = j10;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C16621f m50175i() {
        return this.f49100g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        if (((java.lang.Boolean) p680vd.C19327a0.m93451c().m58502d(com.google.android.gms.internal.ads.b40.f43447Fb)).booleanValue() != false) goto L23;
     */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m50174h() {
        ScheduledExecutorService scheduledExecutorService;
        e50 e50Var = this.f49099f;
        if (e50Var == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("PACT callback is not present, please initialize the PawCustomTabsImpl.");
            return;
        }
        if (e50Var.m48533l().booleanValue()) {
            return;
        }
        if (this.f49101h != null && this.f49100g != null && (scheduledExecutorService = this.f49094a) != null) {
            if (this.f49102i == 0 || C19070s.m92449o().mo89627a() > this.f49102i) {
            }
            this.f49100g.m83302h(Uri.parse(this.f49101h));
            scheduledExecutorService.schedule(this.f49098e, ((Long) C19327a0.m93451c().m58502d(b40.f43464Gb)).longValue(), TimeUnit.MILLISECONDS);
            return;
        }
        C21183m1.m98902k("PACT max retry connection duration timed out");
    }

    /* JADX INFO: renamed from: k */
    public final void m50177k(JSONObject jSONObject) {
        try {
            if (this.f49104k == null) {
                this.f49104k = new JSONArray((String) C19327a0.m93451c().m58502d(b40.f43498Ib));
            }
            jSONObject.put("eids", this.f49104k);
        } catch (JSONException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Error fetching the PACT active eids JSON: ", e10);
        }
    }
}
