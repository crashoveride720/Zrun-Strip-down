package com.baidu.navisdk.p159ui.routeguide.model;

import android.os.Handler;
import com.baidu.navisdk.model.datastruct.C4917w;
import com.baidu.navisdk.p159ui.routeguide.control.C6807h;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6926a {

    /* JADX INFO: renamed from: g */
    private static volatile C6926a f33509g;

    /* JADX INFO: renamed from: c */
    public boolean f33512c;

    /* JADX INFO: renamed from: a */
    public ArrayList<C4917w> f33510a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public int f33511b = 0;

    /* JADX INFO: renamed from: d */
    public boolean f33513d = false;

    /* JADX INFO: renamed from: e */
    private Handler f33514e = new HandlerC7426a(RGFSMTable.FsmState.ArriveDest);

    /* JADX INFO: renamed from: f */
    private Runnable f33515f = new a();

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6926a c6926a = C6926a.this;
            c6926a.f33512c = true;
            c6926a.m36384a(-2, "请求超时10s");
        }
    }

    private C6926a() {
    }

    /* JADX INFO: renamed from: a */
    private boolean m36386a(String str) throws JSONException {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveDestParkModel", "parseParkData() --> jsData = " + str);
        }
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.optInt("errno") > 0) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        int iMin = Math.min(jSONArrayOptJSONArray.length(), 3);
        int i10 = 0;
        while (true) {
            boolean z10 = true;
            if (i10 >= iMin) {
                break;
            }
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            C4917w c4917w = new C4917w();
            c4917w.f23472m = jSONObjectOptJSONObject.optString("poi_uid", "");
            c4917w.f23469j = jSONObjectOptJSONObject.optString("name", "");
            c4917w.f23462c = C7286r.m38256a(Double.valueOf(jSONObjectOptJSONObject.optString(C11869f.f67377D, "0")).doubleValue(), Double.valueOf(jSONObjectOptJSONObject.optString("lat", "0")).doubleValue());
            c4917w.f23466g = jSONObjectOptJSONObject.optInt("distance", -1);
            c4917w.f23464e = jSONObjectOptJSONObject.optInt("parktotal", -1);
            c4917w.f23468i = jSONObjectOptJSONObject.optString("busine_hours", null);
            c4917w.f23473n = jSONObjectOptJSONObject.optString("price", "");
            c4917w.f23465f = jSONObjectOptJSONObject.optInt("parkleft", -1);
            c4917w.f23475p = jSONObjectOptJSONObject.optInt("parktype", -1);
            c4917w.f23474o = jSONObjectOptJSONObject.optInt("score", 1);
            c4917w.f23476q = jSONObjectOptJSONObject.optString("park_des", "");
            if (jSONObjectOptJSONObject.optInt("is_reservable", 0) != 1) {
                z10 = false;
            }
            c4917w.f23477r = z10;
            this.f33510a.add(c4917w);
            i10++;
        }
        if (EnumC7268i.PRO_NAV.m38120d()) {
            LogUtil.printList("RGArriveDestParkModel", "parseParkData", "mDestParkPoiList", this.f33510a);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static C6926a m36387c() {
        if (f33509g == null) {
            synchronized (C6926a.class) {
                try {
                    if (f33509g == null) {
                        f33509g = new C6926a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f33509g;
    }

    /* JADX INFO: renamed from: b */
    public void m36390b() {
        this.f33511b = -1;
        this.f33513d = false;
        this.f33510a.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m36389a(int i10) {
        this.f33511b = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m36388a() {
        this.f33510a.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m36384a(int i10, String str) {
        this.f33514e.removeCallbacks(this.f33515f);
        if (i10 == 200) {
            try {
                if (m36386a(str)) {
                    C6807h.m34492i().m34503f();
                    return;
                } else {
                    C6807h.m34492i().m34499b(-3);
                    return;
                }
            } catch (Exception e10) {
                LogUtil.printException("handleParkResponse exception", e10);
                C6807h.m34492i().m34503f();
                return;
            }
        }
        C6807h.m34492i().m34499b(i10);
    }
}
