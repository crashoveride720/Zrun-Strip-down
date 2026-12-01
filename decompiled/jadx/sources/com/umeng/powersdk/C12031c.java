package com.umeng.powersdk;

import android.app.Activity;
import android.os.BatteryManager;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.powersdk.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C12031c {

    /* JADX INFO: renamed from: a */
    int f68739a;

    /* JADX INFO: renamed from: b */
    int f68740b;

    /* JADX INFO: renamed from: c */
    int f68741c;

    /* JADX INFO: renamed from: d */
    WeakReference<Activity> f68742d;

    /* JADX INFO: renamed from: e */
    boolean f68743e;

    /* JADX INFO: renamed from: f */
    int f68744f;

    /* JADX INFO: renamed from: g */
    boolean f68745g;

    /* JADX INFO: renamed from: com.umeng.powersdk.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C12031c f68755a = new C12031c(0);
    }

    private C12031c() {
        this.f68739a = 1;
        this.f68740b = 0;
        this.f68741c = 0;
        this.f68743e = true;
    }

    /* JADX INFO: renamed from: a */
    public final JSONObject m66055a() {
        JSONObject jSONObject = new JSONObject();
        try {
            BatteryManager batteryManager = (BatteryManager) PowerManager.getApplicationContext().getSystemService("batterymanager");
            if (batteryManager != null) {
                float longProperty = batteryManager.getLongProperty(2);
                if (longProperty >= 10000.0f || longProperty <= -10000.0f) {
                    longProperty /= 1000.0f;
                }
                jSONObject.put("ci", Math.abs(longProperty));
            }
        } catch (Throwable unused) {
        }
        try {
            C12029a c12029aM66053a = C12030b.m66052a(PowerManager.getApplicationContext()).m66053a();
            jSONObject.put("le", c12029aM66053a.f68731a);
            jSONObject.put("vo", c12029aM66053a.f68732b);
            jSONObject.put("te", c12029aM66053a.f68733c);
            jSONObject.put("st", c12029aM66053a.f68734d);
            jSONObject.put("ch", c12029aM66053a.f68735e);
            jSONObject.put("ts", c12029aM66053a.f68736f);
            try {
                long jLongValue = ((Long) GlobalInfoManager.getInstance().getGlobalInfo().getGlobalInfoMap().get("stime")).longValue();
                if (jLongValue > 0) {
                    jSONObject.put("ptime", System.currentTimeMillis() - jLongValue);
                }
            } catch (Throwable unused2) {
            }
            WeakReference<Activity> weakReference = this.f68742d;
            if (weakReference != null) {
                jSONObject.put("c_act", weakReference.get().getClass().getName());
            }
        } catch (Throwable unused3) {
        }
        return jSONObject;
    }

    public /* synthetic */ C12031c(byte b10) {
        this();
    }
}
