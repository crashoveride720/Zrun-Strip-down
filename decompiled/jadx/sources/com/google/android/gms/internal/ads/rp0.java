package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.text.TextUtils;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class rp0 {

    /* JADX INFO: renamed from: d */
    public String f55732d;

    /* JADX INFO: renamed from: e */
    public String f55733e;

    /* JADX INFO: renamed from: f */
    public long f55734f;

    /* JADX INFO: renamed from: g */
    public JSONObject f55735g;

    /* JADX INFO: renamed from: h */
    public boolean f55736h;

    /* JADX INFO: renamed from: j */
    public boolean f55738j;

    /* JADX INFO: renamed from: a */
    public final List f55729a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List f55730b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final Map f55731c = new HashMap();

    /* JADX INFO: renamed from: i */
    public final List f55737i = new ArrayList();

    public rp0(String str, long j10) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject3;
        this.f55732d = "";
        this.f55736h = false;
        this.f55738j = false;
        this.f55733e = str;
        this.f55734f = j10;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f55735g = new JSONObject(str);
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43362Ad)).booleanValue() && m55215j()) {
                return;
            }
            if (this.f55735g.optInt("status", -1) != 1) {
                this.f55736h = false;
                int i10 = C21183m1.f102850b;
                C0195o.m907f("App settings could not be fetched successfully.");
                return;
            }
            this.f55736h = true;
            this.f55732d = this.f55735g.optString(HttpConstants.HTTP_APP_ID);
            JSONArray jSONArrayOptJSONArray2 = this.f55735g.optJSONArray("ad_unit_id_settings");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                    JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i11);
                    String strOptString = jSONObject.optString("format");
                    String strOptString2 = jSONObject.optString("ad_unit_id");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        if ("interstitial".equalsIgnoreCase(strOptString)) {
                            this.f55730b.add(strOptString2);
                        } else if (("rewarded".equalsIgnoreCase(strOptString) || "rewarded_interstitial".equals(strOptString)) && (jSONObjectOptJSONObject3 = jSONObject.optJSONObject("mediation_config")) != null) {
                            this.f55731c.put(strOptString2, new fg0(jSONObjectOptJSONObject3));
                        }
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray3 = this.f55735g.optJSONArray("persistable_banner_ad_unit_ids");
            if (jSONArrayOptJSONArray3 != null) {
                for (int i12 = 0; i12 < jSONArrayOptJSONArray3.length(); i12++) {
                    this.f55729a.add(jSONArrayOptJSONArray3.optString(i12));
                }
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43837c8)).booleanValue() && (jSONObjectOptJSONObject2 = this.f55735g.optJSONObject("common_settings")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("loeid")) != null) {
                for (int i13 = 0; i13 < jSONArrayOptJSONArray.length(); i13++) {
                    this.f55737i.add(jSONArrayOptJSONArray.get(i13).toString());
                }
            }
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44213x7)).booleanValue() || (jSONObjectOptJSONObject = this.f55735g.optJSONObject("common_settings")) == null) {
                return;
            }
            this.f55738j = jSONObjectOptJSONObject.optBoolean("is_prefetching_enabled", false);
        } catch (JSONException e10) {
            int i14 = C21183m1.f102850b;
            C0195o.m908g("Exception occurred while processing app setting json", e10);
            C19070s.m92446l().m57511l(e10, "AppSettings.parseAppSettingsJson");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m55206a(long j10) {
        this.f55734f = j10;
    }

    /* JADX INFO: renamed from: b */
    public final long m55207b() {
        return this.f55734f;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m55208c() {
        return this.f55736h;
    }

    /* JADX INFO: renamed from: d */
    public final String m55209d() {
        return this.f55733e;
    }

    /* JADX INFO: renamed from: e */
    public final String m55210e() {
        return this.f55732d;
    }

    /* JADX INFO: renamed from: f */
    public final Map m55211f() {
        return this.f55731c;
    }

    /* JADX INFO: renamed from: g */
    public final JSONObject m55212g() {
        return this.f55735g;
    }

    /* JADX INFO: renamed from: h */
    public final List m55213h() {
        return this.f55737i;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m55214i() {
        return this.f55738j;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m55215j() {
        j22 j22VarM57496A;
        if (m55217l()) {
            return false;
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44103r5)).booleanValue() && (j22VarM57496A = C19070s.m92446l().m57496A()) != null) {
            i22 i22VarM51083a = j22VarM57496A.m51083a();
            i22VarM51083a.m50570c(C11902a.f67838w, "cld_reset");
            i22VarM51083a.m50570c("cld_lut_ms", String.valueOf(this.f55734f));
            i22VarM51083a.m50570c("event_timestamp", String.valueOf(C19070s.m92449o().mo89628b()));
            i22VarM51083a.m50570c("cld_ttl_sec", String.valueOf(m55218m()));
            i22VarM51083a.m50571d();
        }
        this.f55729a.clear();
        this.f55730b.clear();
        this.f55731c.clear();
        this.f55732d = "";
        this.f55733e = "";
        this.f55735g = null;
        this.f55736h = false;
        this.f55737i.clear();
        this.f55738j = false;
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final int m55216k() {
        if (TextUtils.isEmpty(this.f55733e) || this.f55735g == null) {
            return 3;
        }
        return m55217l() ? 1 : 2;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m55217l() {
        if (!TextUtils.isEmpty(this.f55733e) && this.f55735g != null) {
            long jM55218m = m55218m();
            long jMo89628b = C19070s.m92449o().mo89628b();
            if (jM55218m >= 0) {
                long j10 = this.f55734f;
                if (j10 > jMo89628b || (jMo89628b - j10) / 1000 > jM55218m) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final long m55218m() {
        s30 s30Var = b40.f43415Dd;
        return (!((Boolean) C19327a0.m93451c().m58502d(b40.f43398Cd)).booleanValue() || TextUtils.isEmpty(this.f55733e)) ? ((Long) C19327a0.m93451c().m58502d(s30Var)).longValue() : this.f55735g.optLong("cache_ttl_sec", ((Long) C19327a0.m93451c().m58502d(s30Var)).longValue());
    }
}
