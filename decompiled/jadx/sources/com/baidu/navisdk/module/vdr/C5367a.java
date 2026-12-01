package com.baidu.navisdk.module.vdr;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.baidu.navisdk.comapi.C4540a;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4710a;
import com.baidu.navisdk.framework.interfaces.opendatasturct.C4711b;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.tts.emstatistics.TtsStatsUploadBag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.vdr.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5367a {

    /* JADX INFO: renamed from: a */
    public static boolean f26239a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f26240b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f26241c = true;

    /* JADX INFO: renamed from: d */
    private static final List<b> f26242d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vdr.a$a */
    public enum a {
        NE_RouteDataForVdr_Type_Invalid(0),
        NE_RouteDataForVdr_Type_Tunnel(1),
        NE_RouteDataForVdr_Type_NormalRoad(2),
        NE_RouteDataForVdr_Type_IndoorPark(3);


        /* JADX INFO: renamed from: a */
        int f26248a;

        a(int i10) {
            this.f26248a = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m25761a() {
            return this.f26248a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vdr.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo25762a(String str, C4710a c4710a);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m25743a(Location location) {
        if (location == null) {
            EnumC7268i enumC7268i = EnumC7268i.VDR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNVdrHelper", "onLocationChange,for debug,location is null");
                return;
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            GeoPoint geoPointM38266e = C7286r.m38266e(location.getLongitude(), location.getLatitude());
            double latitudeE6 = geoPointM38266e.getLatitudeE6() / 100000.0f;
            double longitudeE6 = geoPointM38266e.getLongitudeE6() / 100000.0f;
            jSONObject.put(LocationConst.NaviVdrConst.KEY_VDR_LAT, latitudeE6);
            jSONObject.put(LocationConst.NaviVdrConst.KEY_VDR_LON, longitudeE6);
            jSONObject.put(LocationConst.NaviVdrConst.KEY_VDR_RADIUS, location.getAccuracy());
            jSONObject.put(LocationConst.NaviVdrConst.KEY_VDR_DIRECTION, location.getBearing());
            jSONObject.put(LocationConst.NaviVdrConst.KEY_VDR_SPEED, location.getSpeed());
            jSONObject.put(LocationConst.NaviVdrConst.KEY_VDR_TIME, location.getTime() / 1000);
            Bundle extras = location.getExtras();
            jSONObject.put(LocationConst.NaviVdrConst.KEY_VDR_SOURCE, m25752b(extras != null ? extras.getInt("type", -1) : -1));
            String string = extras != null ? extras.getString("floor", null) : null;
            if (!TextUtils.isEmpty(string)) {
                jSONObject.put("floor", string);
            }
            if (extras != null && extras.containsKey("subType")) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("net_indoor_park", extras.get("subType"));
                jSONObject2.put("net_lat", latitudeE6);
                jSONObject2.put("net_lon", longitudeE6);
                jSONObject2.put("net_radius", location.getAccuracy());
                jSONObject2.put("net_time", location.getTime() / 1000);
                jSONObject2.put(TtsStatsUploadBag.KEY_NET_TYPE, "wf");
                jSONObject.put("net_point", jSONObject2);
            }
            EnumC7268i enumC7268i2 = EnumC7268i.VDR;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNVdrHelper", "onLocationChangeForDebugVDR(), jsonObject = " + jSONObject);
            }
            m25746a(jSONObject.toString(), location.getTime() / 1000, 0);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m25754b() {
        boolean zIsVDREnabled = BNSettingManager.isVDREnabled();
        EnumC7268i enumC7268i = EnumC7268i.VDR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNVdrHelper", "isVDREnabled,settingRet:" + zIsVDREnabled);
        }
        return zIsVDREnabled && !m25750a() && f26241c;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m25755c() {
        if (m25754b()) {
            return JNIGuidanceControl.getInstance().setStartVDRFailed();
        }
        EnumC7268i enumC7268i = EnumC7268i.VDR;
        if (!enumC7268i.m38120d()) {
            return false;
        }
        enumC7268i.m38122e("BNVdrHelper", "setStartVDRFailed,VDR disabled");
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m25758d(int i10) {
        if (!m25754b()) {
            EnumC7268i enumC7268i = EnumC7268i.VDR;
            if (!enumC7268i.m38120d()) {
                return false;
            }
            enumC7268i.m38122e("BNVdrHelper", "updateState,VDR disabled,state:" + i10);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        String str = "{\"navi_status\":" + i10 + "}";
        arrayList.add(str);
        EnumC7268i enumC7268i2 = EnumC7268i.VDR;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNVdrHelper", "updateState,json:".concat(str));
        }
        return C4666b.m21018a((ArrayList<String>) arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static C4710a m25759e() {
        if (!f26240b) {
            return null;
        }
        Bundle bundle = new Bundle();
        int matchResultForVDR = JNIGuidanceControl.getInstance().getMatchResultForVDR(bundle, false);
        EnumC7268i enumC7268i = EnumC7268i.VDR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("Location", "getMatchResultForVDR ret:" + matchResultForVDR);
        }
        if (matchResultForVDR != 1) {
            return null;
        }
        C4710a c4710aM21245a = C4710a.m21245a(bundle);
        C4540a.m20101a(c4710aM21245a);
        return c4710aM21245a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m25756c(int i10) {
        return i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7 || i10 == 8 || i10 == 10;
    }

    /* JADX INFO: renamed from: b */
    public static int m25752b(int i10) {
        switch (i10) {
            case 4:
                return 3;
            case 5:
            case 8:
                return 0;
            case 6:
                return 1;
            case 7:
                return 2;
            case 9:
            default:
                return 5;
            case 10:
                return 4;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m25753b(b bVar) {
        f26242d.remove(bVar);
    }

    /* JADX INFO: renamed from: e */
    public static void m25760e(int i10) {
        if (f26240b) {
            C4711b c4711b = new C4711b();
            c4711b.f22386a = i10;
            C4540a.m20102a(c4711b);
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m25757d() {
        if (!m25754b()) {
            EnumC7268i enumC7268i = EnumC7268i.VDR;
            if (!enumC7268i.m38120d()) {
                return false;
            }
            enumC7268i.m38122e("BNVdrHelper", "stopVDR,VDR disabled");
            return false;
        }
        return C4666b.m21075j0();
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<String> m25742a(int i10) {
        ArrayList<String> arrayList = new ArrayList<>();
        m25748a(arrayList, i10);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static void m25748a(ArrayList<String> arrayList, int i10) {
        String str = "{\"update_navi_links\":" + BNRouteGuider.getInstance().getTunnelDataForVdr(i10) + "}";
        arrayList.add(str);
        EnumC7268i enumC7268i = EnumC7268i.VDR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNVdrHelper", "getTunnelDataForVdr,roadType:" + i10 + " result : " + str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m25750a() {
        boolean z10 = C5232a.f25532j == 2;
        EnumC7268i enumC7268i = EnumC7268i.VDR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNVdrHelper", "isSimulateNav:" + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static void m25749a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.VDR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNVdrHelper", "setVDREnableTemp(), enable = " + z10);
        }
        f26241c = z10;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m25751a(int i10, a aVar) {
        if (i10 != 2 && !m25754b()) {
            EnumC7268i enumC7268i = EnumC7268i.VDR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNVdrHelper", "updateState,VDR disabled");
            }
            return false;
        }
        ArrayList<String> arrayListM25742a = m25742a(aVar.m25761a());
        if (arrayListM25742a.isEmpty()) {
            EnumC7268i enumC7268i2 = EnumC7268i.VDR;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNVdrHelper", "updateData,data empty");
            }
            return false;
        }
        EnumC7268i enumC7268i3 = EnumC7268i.VDR;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("BNVdrHelper", "updateData,dataJson:" + Arrays.toString((String[]) arrayListM25742a.toArray(new String[arrayListM25742a.size()])));
        }
        return C4666b.m21018a(arrayListM25742a);
    }

    /* JADX INFO: renamed from: a */
    public static void m25745a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.VDR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNVdrHelper", "onLocationChange,MOCK_VDR_FUNCTION_STATE:" + f26239a);
        }
        if (f26239a) {
            return;
        }
        m25746a(str, System.currentTimeMillis() / 1000, 1);
    }

    /* JADX INFO: renamed from: a */
    private static void m25746a(String str, long j10, int i10) {
        if (!BNSettingManager.isVDREnabled()) {
            EnumC7268i enumC7268i = EnumC7268i.VDR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNVdrHelper", "onLocationChange,VDR disabled");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.VDR;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNVdrHelper", "onLocationChange dataSource: " + i10 + ", vdrJsonData:" + str);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JNIGuidanceControl.getInstance().triggerVDRDataChangeWithJson(str);
        JNITrajectoryControl.sInstance.trajectoryVdrRecodingWithJson(str);
        m25747a(str, m25759e());
    }

    /* JADX INFO: renamed from: a */
    private static void m25747a(String str, C4710a c4710a) {
        Iterator<b> it = f26242d.iterator();
        while (it.hasNext()) {
            it.next().mo25762a(str, c4710a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m25744a(b bVar) {
        List<b> list = f26242d;
        if (list.contains(bVar)) {
            return;
        }
        list.add(bVar);
    }
}
