package com.google.android.gms.internal.ads;

import ae.C0195o;
import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class x32 {

    /* JADX INFO: renamed from: a */
    public Long f59508a;

    /* JADX INFO: renamed from: b */
    public final String f59509b;

    /* JADX INFO: renamed from: c */
    public String f59510c;

    /* JADX INFO: renamed from: d */
    public Integer f59511d;

    /* JADX INFO: renamed from: e */
    public String f59512e;

    /* JADX INFO: renamed from: f */
    public Integer f59513f;

    public /* synthetic */ x32(String str, byte[] bArr) {
        this.f59509b = str;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String m57693a() {
        String str = (String) C19327a0.m93451c().m58502d(b40.f43566Mb);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("objectId", this.f59508a);
            jSONObject.put("eventCategory", this.f59509b);
            jSONObject.putOpt("event", this.f59510c);
            jSONObject.putOpt("errorCode", this.f59511d);
            jSONObject.putOpt("rewardType", this.f59512e);
            jSONObject.putOpt("rewardAmount", this.f59513f);
        } catch (JSONException unused) {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("Could not convert parameters to JSON.");
        }
        String string = jSONObject.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 14 + String.valueOf(string).length() + 2);
        sb2.append(str);
        sb2.append("(\"h5adsEvent\",");
        sb2.append(string);
        sb2.append(");");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void m57694b(Long l10) {
        this.f59508a = l10;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m57695c(String str) {
        this.f59510c = str;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m57696d(Integer num) {
        this.f59511d = num;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m57697e(String str) {
        this.f59512e = str;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ void m57698f(Integer num) {
        this.f59513f = num;
    }
}
