package com.efs.sdk.base.core.p239a;

import android.os.SystemClock;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p245a.C8313b;
import com.efs.sdk.base.core.util.p245a.C8315d;
import com.efs.sdk.base.http.HttpResponse;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.efs.sdk.base.core.a.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8264a {

    /* JADX INFO: renamed from: b */
    private static volatile long f40055b = -1;

    /* JADX INFO: renamed from: a */
    public boolean f40056a;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.a.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8264a f40057a = new C8264a(0);
    }

    private C8264a() {
        this.f40056a = true;
    }

    /* JADX INFO: renamed from: b */
    public static long m43912b() {
        return f40055b == -1 ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + f40055b;
    }

    /* JADX INFO: renamed from: a */
    public final HttpResponse m43914a(String str, C8266c c8266c, byte[] bArr, boolean z10) {
        String strM43922b = c8266c.m43922b();
        String strM43910a = m43910a(str, c8266c);
        if (this.f40056a) {
            Log.m44029i("efs.px.api", "upload buffer file, url is ".concat(String.valueOf(strM43910a)));
        }
        HashMap map = new HashMap(1);
        map.put("wpk-header", strM43922b);
        C8315d c8315dM44063a = new C8315d(strM43910a).m44063a(map);
        C8313b c8313b = c8315dM44063a.f40244a;
        c8313b.f40238c = bArr;
        c8313b.f40242g = true;
        C8315d c8315dM44062a = c8315dM44063a.m44062a("type", c8266c.f40066h);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c8266c.f40073o);
        return c8315dM44062a.m44062a(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, sb2.toString()).m44062a("flow_limit", Boolean.toString(z10)).m44061a(C8267d.m43923a()).m44060a().m44059b();
    }

    public /* synthetic */ C8264a(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final HttpResponse m43913a(String str, C8266c c8266c, File file, boolean z10) {
        String strM43922b = c8266c.m43922b();
        String strM43910a = m43910a(str, c8266c);
        if (this.f40056a) {
            Log.m44029i("efs.px.api", "Upload file, url is ".concat(String.valueOf(strM43910a)));
        }
        HashMap map = new HashMap(1);
        map.put("wpk-header", strM43922b);
        C8315d c8315dM44063a = new C8315d(strM43910a).m44063a(map);
        c8315dM44063a.f40244a.f40239d = file;
        C8315d c8315dM44062a = c8315dM44063a.m44062a("type", c8266c.f40066h);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c8266c.f40073o);
        return c8315dM44062a.m44062a(MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, sb2.toString()).m44062a("flow_limit", Boolean.toString(z10)).m44061a(C8267d.m43923a()).m44060a().m44059b();
    }

    /* JADX INFO: renamed from: a */
    public static C8264a m43909a() {
        return a.f40057a;
    }

    /* JADX INFO: renamed from: a */
    private static String m43910a(String str, C8266c c8266c) {
        String str2;
        byte b10 = c8266c.f40065g;
        if (b10 == 1) {
            str2 = "/apm_logs";
        } else if (b10 == 2) {
            str2 = "/perf_upload";
        } else if (b10 != 3) {
            str2 = "/api/v1/raw/upload";
        } else {
            str2 = "/api/v1/mix/upload";
        }
        return str + str2;
    }

    /* JADX INFO: renamed from: a */
    public static void m43911a(HttpResponse httpResponse) {
        if (httpResponse == null || !httpResponse.succ || TextUtils.isEmpty(httpResponse.data)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(httpResponse.data);
            String strOptString = jSONObject.optString("code", "-1");
            httpResponse.setBizCode(strOptString);
            if (!"0".equals(strOptString)) {
                httpResponse.succ = false;
            }
            if (jSONObject.has("cver")) {
                ((Map) httpResponse.extra).put("cver", jSONObject.getString("cver"));
            }
            long j10 = jSONObject.getLong("stm") * 1000;
            if (Math.abs(j10 - m43912b()) > 1500000) {
                f40055b = j10 - SystemClock.elapsedRealtime();
            }
        } catch (Throwable th2) {
            Log.m44026e("efs.px.api", "checkPxReturn error", th2);
        }
    }
}
