package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11869f;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class cm0 {

    /* JADX INFO: renamed from: a */
    public final List f45406a;

    /* JADX INFO: renamed from: b */
    public final String f45407b;

    /* JADX INFO: renamed from: c */
    public final String f45408c;

    /* JADX INFO: renamed from: d */
    public final boolean f45409d;

    /* JADX INFO: renamed from: e */
    public final boolean f45410e;

    /* JADX INFO: renamed from: f */
    public final String f45411f;

    /* JADX INFO: renamed from: g */
    public final int f45412g;

    /* JADX INFO: renamed from: h */
    public final JSONObject f45413h;

    /* JADX INFO: renamed from: i */
    public final String f45414i;

    /* JADX INFO: renamed from: j */
    public final long f45415j;

    /* JADX INFO: renamed from: k */
    public final long f45416k;

    /* JADX INFO: renamed from: l */
    public final boolean f45417l;

    /* JADX INFO: renamed from: m */
    public final String f45418m;

    public cm0(JSONObject jSONObject) {
        this.f45411f = jSONObject.optString("url");
        this.f45407b = jSONObject.optString("base_uri");
        this.f45408c = jSONObject.optString("post_parameters");
        this.f45409d = m47841n(jSONObject.optString("drt_include"));
        this.f45418m = jSONObject.optString("content_type");
        this.f45417l = m47841n(jSONObject.optString("use_compression"));
        this.f45410e = m47841n(jSONObject.optString("cookies_include", SpeechSynthesizer.PARAM_OPEN_UPLOG));
        jSONObject.optString("request_id");
        jSONObject.optString("type");
        String strOptString = jSONObject.optString("errors");
        this.f45406a = strOptString == null ? null : Arrays.asList(strOptString.split(SystemInfoUtil.COMMA));
        this.f45412g = jSONObject.optInt("valid", 0) == 1 ? -2 : 1;
        jSONObject.optString("fetched_ad");
        jSONObject.optBoolean("render_test_ad_label");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preprocessor_flags");
        this.f45413h = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
        jSONObject.optString("analytics_query_ad_event_id");
        jSONObject.optBoolean("is_analytics_logging_enabled");
        this.f45414i = jSONObject.optString("pool_key");
        this.f45415j = m47842o(jSONObject.optString(C11869f.f67455p)).longValue();
        this.f45416k = m47842o(jSONObject.optString(C11869f.f67456q)).longValue();
    }

    /* JADX INFO: renamed from: n */
    public static boolean m47841n(String str) {
        if (str != null) {
            return str.equals("1") || str.equals(SpeechSynthesizer.PARAM_OPEN_UPLOG);
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static Long m47842o(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return Long.valueOf(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m47843a() {
        return this.f45412g;
    }

    /* JADX INFO: renamed from: b */
    public final List m47844b() {
        return this.f45406a;
    }

    /* JADX INFO: renamed from: c */
    public final String m47845c() {
        return this.f45407b;
    }

    /* JADX INFO: renamed from: d */
    public final String m47846d() {
        return this.f45408c;
    }

    /* JADX INFO: renamed from: e */
    public final String m47847e() {
        return this.f45411f;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m47848f() {
        return this.f45409d;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m47849g() {
        return this.f45410e;
    }

    /* JADX INFO: renamed from: h */
    public final JSONObject m47850h() {
        return this.f45413h;
    }

    /* JADX INFO: renamed from: i */
    public final String m47851i() {
        return this.f45414i;
    }

    /* JADX INFO: renamed from: j */
    public final long m47852j() {
        return this.f45415j;
    }

    /* JADX INFO: renamed from: k */
    public final long m47853k() {
        return this.f45416k;
    }

    /* JADX INFO: renamed from: l */
    public final String m47854l() {
        return this.f45418m;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m47855m() {
        return this.f45417l;
    }
}
