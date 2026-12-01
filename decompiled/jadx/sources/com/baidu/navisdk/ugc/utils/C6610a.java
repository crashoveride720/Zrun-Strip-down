package com.baidu.navisdk.ugc.utils;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6610a {

    /* JADX INFO: renamed from: a */
    public static final C6610a f31289a = new C6610a();

    /* JADX INFO: renamed from: b */
    private static HashMap<String, Long> f31290b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private static HashMap<String, Long> f31291c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private static final JSONArray f31292d = new JSONArray();

    private C6610a() {
    }

    /* JADX INFO: renamed from: a */
    public final void m33233a() {
        int length = f31292d.length();
        for (int i10 = 0; i10 < length; i10++) {
            f31292d.remove(i10);
        }
        f31290b.clear();
        f31291c.clear();
    }

    /* JADX INFO: renamed from: b */
    public final long m33235b(String str) {
        str.getClass();
        Long l10 = f31290b.get(str);
        if (l10 == null) {
            return 0L;
        }
        return l10.longValue();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33236c(String str) {
        str.getClass();
        return f31291c.containsKey(str);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m33237d(String str) {
        str.getClass();
        return f31290b.containsKey(str);
    }

    /* JADX INFO: renamed from: e */
    public final void m33238e(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcVerifyRecord", "eventId = " + str + " + time = " + jCurrentTimeMillis);
        }
        f31291c.put(str, Long.valueOf(jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: f */
    public final void m33239f(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcVerifyRecord", "id = " + str + " + time = " + jCurrentTimeMillis);
        }
        f31290b.put(str, Long.valueOf(jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: a */
    public final long m33232a(String str) {
        str.getClass();
        Long l10 = f31291c.get(str);
        if (l10 == null) {
            return 0L;
        }
        return l10.longValue();
    }

    /* JADX INFO: renamed from: a */
    public final void m33234a(int i10, String str) throws JSONException {
        str.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i10);
        jSONObject.put("location", str);
        f31292d.put(jSONObject);
    }
}
