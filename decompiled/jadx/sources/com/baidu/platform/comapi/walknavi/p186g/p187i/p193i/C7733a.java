package com.baidu.platform.comapi.walknavi.p186g.p187i.p193i;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.constants.ARConfigKey;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p188e.C7721a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.AsyncTaskC7737d;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p194j.C7738e;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7740a;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7741b;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7743d;
import com.baidu.platform.comapi.walknavi.p186g.p187i.p195k.C7744e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.i.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7733a {

    /* JADX INFO: renamed from: a */
    private static C7733a f37503a;

    /* JADX INFO: renamed from: b */
    private AsyncTaskC7737d f37504b;

    /* JADX INFO: renamed from: c */
    private C7721a f37505c;

    /* JADX INFO: renamed from: d */
    private String f37506d;

    /* JADX INFO: renamed from: e */
    private Context f37507e;

    private C7733a() {
    }

    /* JADX INFO: renamed from: a */
    private void m41396a(Context context, Map<String, String> map) {
        String str = C7743d.f37517a + C7743d.f37519c + "/count_ar";
        String string = new C7744e(context).m41421a().toString();
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            C7721a c7721a = this.f37505c;
            if (c7721a != null) {
                if (!TextUtils.isEmpty(c7721a.m41322b())) {
                    jSONObject.put("ar_key", this.f37505c.m41322b());
                }
                jSONObject.put(ARConfigKey.AR_ID, this.f37505c.m41319a());
            }
            C7738e.m41414a(context, jSONObject);
            jSONObject.put("time", String.valueOf(Long.valueOf(System.currentTimeMillis())));
            jSONObject.put(HttpConstants.HTTP_OS_TYPE, HttpConstants.OS_TYPE_VALUE);
            jSONObject.put("os_version", Build.MODEL);
            jSONObject.put("device_type", Build.BRAND);
            jSONObject.put("device_id", string);
            int i10 = Build.VERSION.SDK_INT;
            jSONObject.put("os_version", i10);
            jSONObject.put("app_version", C7741b.m41417a());
            jSONObject.put(HttpConstants.HTTP_ENGINE_VERSION, C7741b.m41417a());
            if (!TextUtils.isEmpty(C7741b.m41418a(context))) {
                jSONObject.put(HttpConstants.HTTP_APP_ID, C7741b.m41418a(context));
            }
            jSONObject.put(HttpConstants.HTTP_SYSTEM_VERSION, i10);
        } catch (Exception unused) {
        }
        AsyncTaskC7737d asyncTaskC7737d = new AsyncTaskC7737d(str, null);
        this.f37504b = asyncTaskC7737d;
        asyncTaskC7737d.execute(jSONObject.toString());
    }

    /* JADX INFO: renamed from: b */
    public static C7733a m41397b() {
        if (f37503a == null) {
            synchronized (C7733a.class) {
                try {
                    if (f37503a == null) {
                        f37503a = new C7733a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f37503a;
    }

    /* JADX INFO: renamed from: a */
    public void m41399a(String str) {
        HashMap map = new HashMap();
        map.put("event_id", str);
        map.put("request_id", this.f37506d);
        C7721a c7721a = this.f37505c;
        if (c7721a != null) {
            map.put("ar_type", String.valueOf(c7721a.m41323c()));
        }
        C7740a.m41416a("params is : " + map.toString());
        Context context = this.f37507e;
        if (context != null) {
            m41396a(context, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m41398a() {
        AsyncTaskC7737d asyncTaskC7737d = this.f37504b;
        if (asyncTaskC7737d != null && !asyncTaskC7737d.isCancelled()) {
            this.f37504b.cancel(true);
            this.f37504b = null;
        }
        if (f37503a != null) {
            f37503a = null;
        }
        this.f37506d = null;
    }
}
