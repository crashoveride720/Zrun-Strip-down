package com.baidu.mapapi.map;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.map.MapBundleKey;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class MapPoi {

    /* JADX INFO: renamed from: a */
    String f18546a;

    /* JADX INFO: renamed from: b */
    LatLng f18547b;

    /* JADX INFO: renamed from: c */
    String f18548c;

    /* JADX INFO: renamed from: d */
    TrafficUGCType f18549d = TrafficUGCType.NoTrafficUGC;

    public enum TrafficUGCType {
        NoTrafficUGC,
        TrafficConstruction,
        TrafficJam,
        TrafficBlocking,
        TrafficEmergency
    }

    /* JADX INFO: renamed from: a */
    public void m16799a(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("tx");
        this.f18546a = strOptString;
        if (strOptString != null && !strOptString.equals("")) {
            this.f18546a = this.f18546a.replaceAll("\\\\", "").replaceAll("/?[a-zA-Z]{1,10};", "").replaceAll("<[^>]*>", "").replaceAll("[(/>)<]", "");
        }
        this.f18547b = CoordUtil.decodeNodeLocation(jSONObject.optString("geo"));
        this.f18548c = jSONObject.optString("ud");
        int i10 = jSONObject.getInt(MapBundleKey.MapObjKey.OBJ_STATISTIC_VALUE);
        if (i10 == 0) {
            this.f18549d = TrafficUGCType.TrafficConstruction;
            return;
        }
        if (i10 == 2040) {
            this.f18549d = TrafficUGCType.TrafficJam;
            return;
        }
        if (i10 == 2041) {
            this.f18549d = TrafficUGCType.TrafficBlocking;
        } else if (i10 == 2042) {
            this.f18549d = TrafficUGCType.TrafficEmergency;
        } else {
            this.f18549d = TrafficUGCType.NoTrafficUGC;
        }
    }

    public String getName() {
        return this.f18546a;
    }

    public LatLng getPosition() {
        return this.f18547b;
    }

    public TrafficUGCType getTrafficUGCType() {
        return this.f18549d;
    }

    public String getUid() {
        return this.f18548c;
    }
}
