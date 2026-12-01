package com.baidu.navisdk.module.asr.model;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.tts.C4623e;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.init.C5098a;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.model.C6927a0;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11791bd;
import com.umeng.analytics.pro.C11869f;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4982a {
    /* JADX INFO: renamed from: a */
    public static JSONArray m22802a(boolean z10) {
        JSONArray jSONArray = new JSONArray();
        try {
            C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
            RoutePlanNode routePlanNodeM22523o = c4927f.m22523o();
            RoutePlanNode routePlanNodeM22508g = c4927f.m22508g();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", routePlanNodeM22523o.getName());
            jSONObject.put("uid", routePlanNodeM22523o.getUID());
            jSONObject.put("point_x", ((double) routePlanNodeM22523o.getLongitudeE6()) / 100000.0d);
            jSONObject.put("point_y", ((double) routePlanNodeM22523o.getLatitudeE6()) / 100000.0d);
            jSONArray.put(jSONObject);
            ArrayList<C5119a> arrayListM23671b = z10 ? EnumC5120b.INSTANCE.m23671b() : EnumC5120b.INSTANCE.m23679e();
            if (arrayListM23671b != null) {
                for (C5119a c5119a : arrayListM23671b) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("name", c5119a.getName());
                    jSONObject2.put("uid", c5119a.getUID());
                    jSONObject2.put("point_x", ((double) c5119a.getLongitudeE6()) / 100000.0d);
                    jSONObject2.put("point_y", ((double) c5119a.getLatitudeE6()) / 100000.0d);
                    jSONArray.put(jSONObject2);
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("name", routePlanNodeM22508g.getName());
            jSONObject3.put("uid", routePlanNodeM22508g.getUID());
            jSONObject3.put("point_x", ((double) routePlanNodeM22508g.getLongitudeE6()) / 100000.0d);
            jSONObject3.put("point_y", ((double) routePlanNodeM22508g.getLatitudeE6()) / 100000.0d);
            jSONArray.put(jSONObject3);
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    private static int m22806b() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(10, bundle);
        return bundle.getInt("linkidx", 0);
    }

    /* JADX INFO: renamed from: c */
    public static JSONArray m22807c() {
        return m22802a(true);
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m22808d() {
        JSONObject jSONObject = new JSONObject();
        if (!C5098a.m23421a()) {
            return jSONObject;
        }
        C6569a c6569aM22809e = m22809e();
        try {
            jSONObject.put("mrsl", c6569aM22809e.f30958u);
            jSONObject.put("session_id", c6569aM22809e.f30957t);
            jSONObject.put("guid", c6569aM22809e.f30944g);
            jSONObject.put("linkidx", c6569aM22809e.f30925Q);
            jSONObject.put("from_point", c6569aM22809e.f30960w);
            jSONObject.put("from_uid", c6569aM22809e.f30962y);
            jSONObject.put("from_name", c6569aM22809e.f30959v);
            jSONObject.put("to_point", c6569aM22809e.f30961x);
            jSONObject.put("to_name", c6569aM22809e.f30911C);
            jSONObject.put("to_uid", c6569aM22809e.f30910B);
            jSONObject.put("car_type", C5369b.m25766i().mo21370c());
            jSONObject.put("isOffline", BNRoutePlaner.getInstance().m20332B());
            jSONObject.put("is_new_hand", BNSettingManager.isNoviceMode() && C5369b.m25766i().mo21373f());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        m22805a(jSONObject);
        return jSONObject;
    }

    /* JADX INFO: renamed from: e */
    private static C6569a m22809e() {
        C6569a c6569a = new C6569a();
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20357d(bundle);
        c6569a.f30957t = bundle.getString(C11869f.f67403aC);
        c6569a.f30958u = bundle.getString("mrsl");
        c6569a.f30944g = JNITrajectoryControl.sInstance.getCurrentUUID();
        c6569a.f30925Q = m22806b() + "";
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f != null) {
            if (c4927f.m22523o() != null) {
                GeoPoint geoPoint = c4927f.m22523o().getGeoPoint();
                if (geoPoint != null) {
                    Bundle bundleM38262c = C7286r.m38262c(geoPoint.getLongitudeE6(), geoPoint.getLatitudeE6());
                    c6569a.f30960w = bundleM38262c.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38262c.getInt("MCy");
                }
                c6569a.f30962y = c4927f.m22523o().getUID() + "";
                String description = c4927f.m22523o().getDescription();
                if (description == null || description.trim().equals("")) {
                    description = c4927f.m22523o().getName() + "";
                }
                c6569a.f30959v = description;
            }
            if (c4927f.m22508g() != null) {
                GeoPoint geoPoint2 = c4927f.m22508g().getGeoPoint();
                if (geoPoint2 != null) {
                    Bundle bundleM38262c2 = C7286r.m38262c(geoPoint2.getLongitudeE6(), geoPoint2.getLatitudeE6());
                    c6569a.f30961x = bundleM38262c2.getInt("MCx") + SystemInfoUtil.COMMA + bundleM38262c2.getInt("MCy");
                }
                String uid = c4927f.m22508g().getUID();
                if (uid == null || uid.trim().equals("null")) {
                    uid = "";
                }
                c6569a.f30910B = uid;
                String description2 = c4927f.m22508g().getDescription();
                if (description2 == null || description2.trim().equals("")) {
                    description2 = c4927f.m22508g().getName() + "";
                }
                c6569a.f30911C = description2;
            }
        }
        return c6569a;
    }

    /* JADX INFO: renamed from: f */
    public static JSONArray m22810f() {
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(18, bundle);
        C6927a0.m36391c().m36392a(bundle);
        C6927a0.a[] aVarArrM36393a = C6927a0.m36391c().m36393a();
        JSONArray jSONArray = new JSONArray();
        try {
            for (C6927a0.a aVar : aVarArrM36393a) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("distance", aVar.f33522d);
                jSONObject.put("duration", aVar.f33523e);
                jSONObject.put("traffic_light", aVar.f33524f);
                jSONObject.put("mrsl", aVar.f33519a);
                JSONArray jSONArray2 = new JSONArray();
                if (!TextUtils.isEmpty(aVar.f33520b)) {
                    for (String str : aVar.f33520b.split("\\$")) {
                        jSONArray2.put(str);
                    }
                }
                if (!TextUtils.isEmpty(aVar.f33521c)) {
                    jSONArray2.put(aVar.f33521c);
                }
                if (jSONArray2.length() == 0) {
                    jSONArray2.put("");
                }
                jSONObject.put("route_label_name", jSONArray2);
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    private static void m22805a(JSONObject jSONObject) {
        if (jSONObject != null && C5098a.m23422b()) {
            try {
                JSONObject jSONObject2 = new JSONObject(JNIGuidanceControl.getInstance().getXDRoadInfo());
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m22804a(C4354a c4354a) {
        if (c4354a == null || TextUtils.isEmpty(c4354a.m19343b()) || !c4354a.m19343b().startsWith(C11791bd.f66937j)) {
            return;
        }
        c4354a.m19348d(C11791bd.f66937j);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m22803a() {
        int iMo21370c = C5369b.m25766i().mo21370c();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("nickename", BNSettingManager.getJCall());
            jSONObject.put("character", BNSettingManager.getJStyle());
            jSONObject.put("j_mode", iMo21370c != 3);
            jSONObject.put("support_j", C4623e.f22099f.m20753a().m20751a());
            jSONObject.put("j_navi", C4678c.m21147p().m21157g().mo21246A0() ? 1 : 0);
            return jSONObject;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return jSONObject;
        }
    }
}
