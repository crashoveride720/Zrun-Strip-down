package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.umeng.analytics.pro.C11807bt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;

/* JADX INFO: loaded from: classes4.dex */
public final class e40 {

    /* JADX INFO: renamed from: a */
    public final String f46716a = (String) y50.f60097a.m53280e();

    /* JADX INFO: renamed from: b */
    public final Map f46717b;

    /* JADX INFO: renamed from: c */
    public final Context f46718c;

    /* JADX INFO: renamed from: d */
    public final String f46719d;

    public e40(Context context, String str) {
        this.f46718c = context;
        this.f46719d = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f46717b = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        linkedHashMap.put(C11807bt.f67027aK, "3");
        linkedHashMap.put(C11807bt.f67116x, Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        C19070s.m92441g();
        linkedHashMap.put("device", C21148d2.m98821e0());
        linkedHashMap.put("app", context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        C19070s.m92441g();
        linkedHashMap.put("is_lite_sdk", true != C21148d2.m98826h(context) ? "0" : "1");
        Future futureM50388a = C19070s.m92454t().m50388a(context);
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((em0) futureM50388a.get()).f47019j));
            linkedHashMap.put("network_fine", Integer.toString(((em0) futureM50388a.get()).f47020k));
        } catch (Exception e10) {
            C19070s.m92446l().m57511l(e10, "CsiConfiguration.CsiConfiguration");
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43932hd)).booleanValue()) {
            Map map = this.f46717b;
            C19070s.m92441g();
            map.put("is_bstar", true != C21148d2.m98820e(context) ? "0" : "1");
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43876eb)).booleanValue()) {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f44047o3)).booleanValue() || y64.m58147c(C19070s.m92446l().m57525z())) {
                return;
            }
            this.f46717b.put("plugin", C19070s.m92446l().m57525z());
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m48510a() {
        return this.f46716a;
    }

    /* JADX INFO: renamed from: b */
    public final Context m48511b() {
        return this.f46718c;
    }

    /* JADX INFO: renamed from: c */
    public final String m48512c() {
        return this.f46719d;
    }

    /* JADX INFO: renamed from: d */
    public final Map m48513d() {
        return this.f46717b;
    }
}
