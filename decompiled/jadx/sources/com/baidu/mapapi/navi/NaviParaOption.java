package com.baidu.mapapi.navi;

import android.text.TextUtils;
import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.umeng.analytics.pro.C11869f;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NaviParaOption {

    /* JADX INFO: renamed from: a */
    LatLng f19276a;

    /* JADX INFO: renamed from: b */
    String f19277b;

    /* JADX INFO: renamed from: c */
    String f19278c;

    /* JADX INFO: renamed from: d */
    LatLng f19279d;

    /* JADX INFO: renamed from: e */
    String f19280e;

    /* JADX INFO: renamed from: f */
    String f19281f;

    /* JADX INFO: renamed from: g */
    WayPoint f19282g;

    /* JADX INFO: renamed from: h */
    NaviRoutePolicy f19283h = NaviRoutePolicy.DEFAULT;

    public enum NaviRoutePolicy {
        BLK,
        TIME,
        DIS,
        FEE,
        HIGHWAY,
        DEFAULT
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.navi.NaviParaOption$a */
    public static /* synthetic */ class C3844a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f19285a;

        static {
            int[] iArr = new int[NaviRoutePolicy.values().length];
            f19285a = iArr;
            try {
                iArr[NaviRoutePolicy.BLK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19285a[NaviRoutePolicy.TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19285a[NaviRoutePolicy.DIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19285a[NaviRoutePolicy.FEE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19285a[NaviRoutePolicy.HIGHWAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19285a[NaviRoutePolicy.DEFAULT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public NaviParaOption endName(String str) {
        this.f19280e = str;
        return this;
    }

    public NaviParaOption endPoint(LatLng latLng) {
        this.f19279d = latLng;
        return this;
    }

    public NaviParaOption endUid(String str) {
        this.f19281f = str;
        return this;
    }

    public String getEndName() {
        return this.f19280e;
    }

    public LatLng getEndPoint() {
        return this.f19279d;
    }

    public String getEndUid() {
        return this.f19281f;
    }

    public String getNaviRoutePolicy() {
        int i10 = C3844a.f19285a[this.f19283h.ordinal()];
        if (i10 == 1) {
            return "BLK";
        }
        if (i10 == 2) {
            return "TIME";
        }
        if (i10 == 3) {
            return "DIS";
        }
        if (i10 != 4) {
            return i10 != 5 ? "DEFAULT" : "HIGHWAY";
        }
        return "FEE";
    }

    public String getStartName() {
        return this.f19277b;
    }

    public LatLng getStartPoint() {
        return this.f19276a;
    }

    public String getStartUid() {
        return this.f19278c;
    }

    public JSONArray getWayPoint() {
        WayPoint wayPoint = this.f19282g;
        JSONArray jSONArray = null;
        if (wayPoint == null) {
            return null;
        }
        List<WayPointInfo> viaPoints = wayPoint.getViaPoints();
        if (viaPoints != null && viaPoints.size() != 0) {
            jSONArray = new JSONArray();
            for (int i10 = 0; i10 < viaPoints.size(); i10++) {
                JSONObject jSONObject = new JSONObject();
                WayPointInfo wayPointInfo = viaPoints.get(i10);
                if (wayPointInfo != null) {
                    try {
                        if (!TextUtils.isEmpty(wayPointInfo.getWayPointName())) {
                            jSONObject.put("name", wayPointInfo.getWayPointName());
                        }
                        LatLng latLng = wayPointInfo.getLatLng();
                        if (latLng != null) {
                            if (SDKInitializer.getCoordType() == CoordType.GCJ02) {
                                latLng = CoordTrans.gcjToBaidu(latLng);
                            }
                            jSONObject.put(C11869f.f67377D, latLng.longitude);
                            jSONObject.put("lat", latLng.latitude);
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return jSONArray;
    }

    public NaviParaOption setNaviRoutePolicy(NaviRoutePolicy naviRoutePolicy) {
        this.f19283h = naviRoutePolicy;
        return this;
    }

    public NaviParaOption setWayPoint(WayPoint wayPoint) {
        if (wayPoint == null) {
            return null;
        }
        this.f19282g = wayPoint;
        return this;
    }

    public NaviParaOption startName(String str) {
        this.f19277b = str;
        return this;
    }

    public NaviParaOption startPoint(LatLng latLng) {
        this.f19276a = latLng;
        return this;
    }

    public NaviParaOption startUid(String str) {
        this.f19278c = str;
        return this;
    }
}
