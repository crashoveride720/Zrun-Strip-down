package com.baidu.mapapi.walknavi.params;

import android.text.TextUtils;
import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.wnplatform.p210e.p211f.C7805a;

/* JADX INFO: renamed from: com.baidu.mapapi.walknavi.params.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3927a {

    /* JADX INFO: renamed from: b */
    protected String f19900b;

    /* JADX INFO: renamed from: c */
    protected LatLng f19901c;

    /* JADX INFO: renamed from: g */
    protected String f19905g;

    /* JADX INFO: renamed from: a */
    protected RouteNodeType f19899a = RouteNodeType.LOCATION;

    /* JADX INFO: renamed from: d */
    protected int f19902d = -1;

    /* JADX INFO: renamed from: e */
    protected String f19903e = "";

    /* JADX INFO: renamed from: f */
    protected String f19904f = "";

    public String getBuildingID() {
        return this.f19904f;
    }

    public int getCitycode() {
        return this.f19902d;
    }

    public String getFloorID() {
        return this.f19903e;
    }

    public String getKeyword() {
        return this.f19900b;
    }

    public LatLng getLocation() {
        return this.f19901c;
    }

    public RouteNodeType getType() {
        return this.f19899a;
    }

    public String getUid() {
        return this.f19905g;
    }

    public abstract void setBuildingID(String str);

    public void setCitycode(int i10) {
        this.f19902d = i10;
    }

    public abstract void setFloorID(String str);

    public abstract void setKeyword(String str);

    public abstract void setLocation(LatLng latLng);

    public abstract void setType(RouteNodeType routeNodeType);

    public void setUid(String str) {
        this.f19905g = str;
    }

    public String toQuery() {
        C7805a c7805a = new C7805a();
        c7805a.m42047f();
        c7805a.m42042a("type").m42039a(this.f19899a.getNativeType());
        c7805a.m42042a("uid").m42044b(this.f19905g);
        if (this.f19900b != null) {
            c7805a.m42042a("keyword").m42044b(this.f19900b);
        } else {
            c7805a.m42042a("keyword").m42044b("");
        }
        c7805a.m42042a("keyword2").m42044b("");
        LatLng latLng = this.f19901c;
        if (latLng == null || latLng.longitude == 0.0d || latLng.latitude == 0.0d) {
            c7805a.m42042a("xy").m42044b("");
        } else {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
            c7805a.m42042a("xy").m42044b(String.format("%d,%d", Integer.valueOf((int) geoPointLl2mc.getLongitudeE6()), Integer.valueOf((int) geoPointLl2mc.getLatitudeE6())));
        }
        RouteNodeType routeNodeType = this.f19899a;
        if (routeNodeType == RouteNodeType.KEYWORD || (routeNodeType == RouteNodeType.LOCATION && PermissionUtils.getInstance().isIndoorNaviAuthorized())) {
            if (!TextUtils.isEmpty(this.f19903e)) {
                c7805a.m42042a("floor").m42044b(this.f19903e);
            }
            if (!TextUtils.isEmpty(this.f19904f)) {
                c7805a.m42042a("building").m42044b(this.f19904f);
            }
            if (this.f19902d != -1) {
                c7805a.m42042a("city").m42039a(this.f19902d);
            }
        }
        c7805a.m42045d();
        return c7805a.toString();
    }
}
