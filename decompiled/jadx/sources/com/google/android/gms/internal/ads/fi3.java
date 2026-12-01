package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class fi3 {

    /* JADX INFO: renamed from: a */
    public final String f47590a;

    /* JADX INFO: renamed from: b */
    public lj3 f47591b;

    /* JADX INFO: renamed from: c */
    public long f47592c;

    /* JADX INFO: renamed from: d */
    public int f47593d;

    public fi3(String str) {
        m49284p();
        this.f47590a = str;
        this.f47591b = new lj3(null);
    }

    /* JADX INFO: renamed from: a */
    public void mo49269a() {
    }

    /* JADX INFO: renamed from: b */
    public void mo49270b() {
        this.f47591b.clear();
    }

    /* JADX INFO: renamed from: c */
    public final void m49271c(WebView webView) {
        this.f47591b = new lj3(webView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final WebView m49272d() {
        return (WebView) this.f47591b.get();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m49273e() {
        return this.f47591b.get() != 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m49274f(boolean z10) {
        if (m49273e()) {
            sh3.m55669a().m55675f(m49272d(), this.f47590a, true != z10 ? "backgrounded" : "foregrounded");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m49275g(boolean z10) {
        if (m49273e()) {
            sh3.m55669a().m55676g(m49272d(), this.f47590a, true != z10 ? "unlocked" : "locked");
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m49276h(String str, long j10) {
        if (j10 >= this.f47592c) {
            this.f47593d = 2;
            sh3.m55669a().m55674e(m49272d(), this.f47590a, str);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m49277i(String str, long j10) {
        if (j10 < this.f47592c || this.f47593d == 3) {
            return;
        }
        this.f47593d = 3;
        sh3.m55669a().m55674e(m49272d(), this.f47590a, str);
    }

    /* JADX INFO: renamed from: j */
    public final void m49278j(ag3 ag3Var) {
        sh3.m55669a().m55671b(m49272d(), this.f47590a, ag3Var.m46225b());
    }

    /* JADX INFO: renamed from: k */
    public void mo49279k(dg3 dg3Var, bg3 bg3Var) {
        m49280l(dg3Var, bg3Var, null);
    }

    /* JADX INFO: renamed from: l */
    public final void m49280l(dg3 dg3Var, bg3 bg3Var, JSONObject jSONObject) {
        String strM48209h = dg3Var.m48209h();
        JSONObject jSONObject2 = new JSONObject();
        oi3.m53893c(jSONObject2, "environment", "app");
        oi3.m53893c(jSONObject2, "adSessionType", bg3Var.m46969i());
        JSONObject jSONObject3 = new JSONObject();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length());
        sb2.append(str);
        sb2.append("; ");
        sb2.append(str2);
        oi3.m53893c(jSONObject3, "deviceType", sb2.toString());
        oi3.m53893c(jSONObject3, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        oi3.m53893c(jSONObject3, C11807bt.f67116x, AnalyticsConstants.SDK_TYPE);
        oi3.m53893c(jSONObject2, "deviceInfo", jSONObject3);
        oi3.m53893c(jSONObject2, "deviceCategory", li3.m52298b().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        oi3.m53893c(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        oi3.m53893c(jSONObject4, "partnerName", bg3Var.m46963c().m54261b());
        oi3.m53893c(jSONObject4, "partnerVersion", bg3Var.m46963c().m54262c());
        oi3.m53893c(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        oi3.m53893c(jSONObject5, "libraryVersion", "1.6.9-google_20260729");
        oi3.m53893c(jSONObject5, "appId", qh3.m54701a().m54702b().getApplicationContext().getPackageName());
        oi3.m53893c(jSONObject2, "app", jSONObject5);
        if (bg3Var.m46967g() != null) {
            oi3.m53893c(jSONObject2, "contentUrl", bg3Var.m46967g());
        }
        if (bg3Var.m46968h() != null) {
            oi3.m53893c(jSONObject2, "customReferenceData", bg3Var.m46968h());
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = bg3Var.m46964d().iterator();
        if (it.hasNext()) {
            throw null;
        }
        sh3.m55669a().m55672c(m49272d(), strM48209h, jSONObject2, jSONObject6, jSONObject);
    }

    /* JADX INFO: renamed from: m */
    public final void m49281m() {
        sh3.m55669a().m55673d(m49272d(), this.f47590a);
    }

    /* JADX INFO: renamed from: n */
    public final void m49282n(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        oi3.m53893c(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        sh3.m55669a().m55678i(m49272d(), jSONObject);
    }

    /* JADX INFO: renamed from: o */
    public final void m49283o(float f10) {
        sh3.m55669a().m55677h(m49272d(), this.f47590a, f10);
    }

    /* JADX INFO: renamed from: p */
    public final void m49284p() {
        this.f47592c = System.nanoTime();
        this.f47593d = 1;
    }
}
