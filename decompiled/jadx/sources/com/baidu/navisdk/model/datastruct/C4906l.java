package com.baidu.navisdk.model.datastruct;

import android.os.Bundle;
import com.baidu.location.LocationConst;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapBundleKey;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.l */
/* JADX INFO: loaded from: classes2.dex */
public class C4906l implements Cloneable {

    /* JADX INFO: renamed from: c */
    public float f23360c;

    /* JADX INFO: renamed from: e */
    public float f23362e;

    /* JADX INFO: renamed from: f */
    public float f23363f;

    /* JADX INFO: renamed from: g */
    public int f23364g;

    /* JADX INFO: renamed from: h */
    public double f23365h;

    /* JADX INFO: renamed from: i */
    @Deprecated
    public int f23366i;

    /* JADX INFO: renamed from: j */
    public long f23367j;

    /* JADX INFO: renamed from: k */
    public int f23368k;

    /* JADX INFO: renamed from: m */
    public String f23370m;

    /* JADX INFO: renamed from: n */
    public String f23371n;

    /* JADX INFO: renamed from: o */
    public int f23372o;

    /* JADX INFO: renamed from: p */
    public String f23373p;

    /* JADX INFO: renamed from: q */
    public String f23374q;

    /* JADX INFO: renamed from: r */
    public Bundle f23375r;

    /* JADX INFO: renamed from: a */
    public double f23358a = -1.0d;

    /* JADX INFO: renamed from: b */
    public double f23359b = -1.0d;

    /* JADX INFO: renamed from: d */
    public float f23361d = -1.0f;

    /* JADX INFO: renamed from: l */
    public int f23369l = -1;

    /* JADX INFO: renamed from: a */
    public String m22379a() {
        if (this.f23375r == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (this.f23375r.containsKey(LocationConst.NaviConst.KEY_NAVI_LANE_INFO)) {
            try {
                jSONObject.put(LocationConst.NaviConst.KEY_NAVI_LANE_INFO, new JSONObject(this.f23375r.getString(LocationConst.NaviConst.KEY_NAVI_LANE_INFO, "")));
            } catch (JSONException e10) {
                EnumC7268i enumC7268i = EnumC7268i.GPS;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("LocData", "getJsonData() error = " + e10);
                }
            }
        }
        if (this.f23375r.containsKey("low_acc_lat_wgs84") && this.f23375r.containsKey("low_acc_lon_wgs84")) {
            try {
                jSONObject.put("normalGPSLongtitude", this.f23375r.getDouble("low_acc_lon_wgs84"));
                jSONObject.put("normalGPSLatitude", this.f23375r.getDouble("low_acc_lat_wgs84"));
            } catch (JSONException e11) {
                EnumC7268i enumC7268i2 = EnumC7268i.GPS;
                if (enumC7268i2.m38117c()) {
                    enumC7268i2.m38116c("LocData", "getJsonData() error = " + e11);
                }
            }
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: b */
    public boolean m22381b() {
        return (this.f23359b == -1.0d || this.f23358a == -1.0d) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public GeoPoint m22382c() {
        GeoPoint geoPoint = new GeoPoint();
        geoPoint.setLongitudeE6((int) (this.f23359b * 100000.0d));
        geoPoint.setLatitudeE6((int) (this.f23358a * 100000.0d));
        return geoPoint;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C4906l m99643clone() {
        C4906l c4906l = new C4906l();
        synchronized (this) {
            c4906l.f23363f = this.f23363f;
            c4906l.f23361d = this.f23361d;
            c4906l.f23362e = this.f23362e;
            c4906l.f23358a = this.f23358a;
            c4906l.f23359b = this.f23359b;
            c4906l.f23364g = this.f23364g;
            c4906l.f23360c = this.f23360c;
            c4906l.f23365h = this.f23365h;
            c4906l.f23366i = this.f23366i;
            c4906l.f23367j = this.f23367j;
            c4906l.f23368k = this.f23368k;
            c4906l.f23369l = this.f23369l;
            c4906l.f23370m = this.f23370m;
            c4906l.f23371n = this.f23371n;
            c4906l.f23372o = this.f23372o;
            c4906l.f23375r = this.f23375r;
        }
        return c4906l;
    }

    public String toString() {
        return "LocData{latitude=" + this.f23358a + ", longitude=" + this.f23359b + ", speed=" + this.f23360c + ", bias=" + this.f23361d + ", direction=" + this.f23362e + ", accuracy=" + this.f23363f + ", satellitesNum=" + this.f23364g + ", altitude=" + this.f23365h + ", type=" + this.f23366i + ", time=" + this.f23367j + ", locType=" + this.f23368k + ", indoorState=" + this.f23369l + ", networkLocType='" + this.f23370m + "', roadLoc='" + this.f23371n + "', gpsType=" + this.f23372o + ", floorId='" + this.f23373p + "', buildingId='" + this.f23374q + "', extraInfo=" + this.f23375r + '}';
    }

    /* JADX INFO: renamed from: a */
    public String m22380a(boolean z10) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.put("type", 0);
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, this.f23359b);
            jSONObject2.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, this.f23358a);
            jSONObject2.put("radius", this.f23363f);
            jSONObject2.put("direction", this.f23362e);
            jSONObject2.put("iconarrownor", "NormalLocArrow");
            jSONObject2.put("iconarrownorid", 28);
            jSONObject2.put("iconarrowfoc", "FocusLocArrow");
            jSONObject2.put("iconarrowfocid", 29);
            jSONArray.put(jSONObject2);
            if (z10) {
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTX, this.f23359b);
                jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SL_PTY, this.f23358a);
                jSONObject3.put("radius", 0);
                jSONObject3.put("direction", 0);
                jSONObject3.put("iconarrownor", "direction_wheel");
                jSONObject3.put("iconarrownorid", 54);
                jSONObject3.put("iconarrowfoc", "direction_wheel");
                jSONObject3.put("iconarrowfocid", 54);
                jSONArray.put(jSONObject3);
            }
            jSONObject.put("data", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }
}
