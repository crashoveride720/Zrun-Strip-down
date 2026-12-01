package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class c02 {

    /* JADX INFO: renamed from: b */
    public JSONObject f44972b;

    /* JADX INFO: renamed from: c */
    public final Executor f44973c;

    /* JADX INFO: renamed from: d */
    public boolean f44974d;

    /* JADX INFO: renamed from: e */
    public JSONObject f44975e;

    /* JADX INFO: renamed from: a */
    public final Map f44971a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f44976f = new AtomicBoolean(false);

    public c02(Executor executor) {
        this.f44973c = executor;
    }

    /* JADX INFO: renamed from: a */
    public final void m47433a() {
        m47439g();
        this.f44973c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.b02
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f43298a.m47436d();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m47434b(String str, String str2) {
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43977k5)).booleanValue() || str == null || str2 == null) {
            return null;
        }
        if (!this.f44974d) {
            m47438f();
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43995l5)).booleanValue()) {
                m47439g();
            }
        }
        Map map = (Map) this.f44971a.get(str2);
        if (map == null) {
            return null;
        }
        JSONObject jSONObject = (JSONObject) map.get(str);
        if (jSONObject != null) {
            return jSONObject;
        }
        String strM48459a = e02.m48459a(this.f44975e, str, str2);
        if (strM48459a != null) {
            return (JSONObject) map.get(strM48459a);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final JSONObject m47435c() {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44013m5)).booleanValue()) {
            return this.f44972b;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m47437e() {
        this.f44973c.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.a02
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f42474a.m47438f();
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m47439g() {
        if (this.f44976f.getAndSet(true)) {
            return;
        }
        C19070s.m92446l().m57519t().mo98905A(new Runnable() { // from class: com.google.android.gms.internal.ads.zz1
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f61623a.m47437e();
            }
        });
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final synchronized void m47438f() {
        JSONObject jSONObjectM55212g;
        Map map;
        try {
            this.f44974d = true;
            rp0 rp0VarMo98911L0 = C19070s.m92446l().m57519t().mo98911L0();
            if (rp0VarMo98911L0 != null && (jSONObjectM55212g = rp0VarMo98911L0.m55212g()) != null) {
                this.f44972b = ((Boolean) C19327a0.m93451c().m58502d(b40.f44013m5)).booleanValue() ? jSONObjectM55212g.optJSONObject("common_settings") : null;
                this.f44975e = jSONObjectM55212g.optJSONObject("ad_unit_patterns");
                JSONArray jSONArrayOptJSONArray = jSONObjectM55212g.optJSONArray("ad_unit_id_settings");
                if (jSONArrayOptJSONArray != null) {
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("ad_unit_id");
                            String strOptString2 = jSONObjectOptJSONObject.optString("format");
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("request_signals");
                            if (strOptString != null && jSONObjectOptJSONObject2 != null && strOptString2 != null) {
                                Map map2 = this.f44971a;
                                if (map2.containsKey(strOptString2)) {
                                    map = (Map) map2.get(strOptString2);
                                } else {
                                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                    map2.put(strOptString2, concurrentHashMap);
                                    map = concurrentHashMap;
                                }
                                map.put(strOptString, jSONObjectOptJSONObject2);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
