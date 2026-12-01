package com.baidu.platform.comapi.wnplatform.p220m;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.m.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7831a {

    /* JADX INFO: renamed from: a */
    private static JSONObject f38168a;

    /* JADX INFO: renamed from: b */
    private static C7831a f38169b;

    private C7831a() {
    }

    /* JADX INFO: renamed from: a */
    public static C7831a m42177a() {
        if (f38169b == null) {
            f38169b = new C7831a();
        }
        if (f38168a == null) {
            f38168a = new JSONObject();
        }
        return f38169b;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42180a(String str) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m42179a(String str, String str2) {
        try {
            f38168a.put(str, str2);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m42178a(String str, int i10) {
        try {
            f38168a.put(str, Integer.toString(i10));
        } catch (JSONException unused) {
        }
    }
}
