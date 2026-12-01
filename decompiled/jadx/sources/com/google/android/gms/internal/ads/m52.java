package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class m52 {

    /* JADX INFO: renamed from: a */
    public final String f52446a;

    /* JADX INFO: renamed from: b */
    public final String f52447b;

    /* JADX INFO: renamed from: c */
    public final String f52448c;

    /* JADX INFO: renamed from: d */
    public final int f52449d;

    /* JADX INFO: renamed from: e */
    public final String f52450e;

    /* JADX INFO: renamed from: f */
    public final int f52451f;

    /* JADX INFO: renamed from: g */
    public final boolean f52452g;

    public m52(String str, String str2, String str3, int i10, String str4, int i11, boolean z10) {
        this.f52446a = str;
        this.f52447b = str2;
        this.f52448c = str3;
        this.f52449d = i10;
        this.f52450e = str4;
        this.f52451f = i11;
        this.f52452g = z10;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m52653a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("adapterClassName", this.f52446a);
        jSONObject.put("version", this.f52448c);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43786Za)).booleanValue()) {
            jSONObject.put("sdkVersion", this.f52447b);
        }
        jSONObject.put("status", this.f52449d);
        jSONObject.put("description", this.f52450e);
        jSONObject.put("initializationLatencyMillis", this.f52451f);
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43804ab)).booleanValue()) {
            jSONObject.put("supportsInitialization", this.f52452g);
        }
        return jSONObject;
    }
}
