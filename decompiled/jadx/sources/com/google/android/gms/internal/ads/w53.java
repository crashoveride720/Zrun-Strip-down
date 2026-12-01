package com.google.android.gms.internal.ads;

import org.json.JSONObject;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class w53 {

    /* JADX INFO: renamed from: a */
    public final JSONObject f58932a;

    public w53(JSONObject jSONObject) {
        this.f58932a = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public final String m57250a() {
        if (m57252c() - 1 != 1) {
            return "javascript";
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m57251b() {
        return this.f58932a.optBoolean((String) C19327a0.m93451c().m58502d(b40.f43391C6), true);
    }

    /* JADX INFO: renamed from: c */
    public final int m57252c() {
        int iOptInt = this.f58932a.optInt("media_type", -1);
        if (iOptInt != 0) {
            return iOptInt != 1 ? 3 : 1;
        }
        return 2;
    }
}
