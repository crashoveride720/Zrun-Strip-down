package com.baidu.mapapi.bikenavi.params;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.p196h.C7751b;
import com.baidu.platform.comapi.wnplatform.p210e.p211f.C7805a;

/* JADX INFO: loaded from: classes2.dex */
public class BikeRouteNodeInfo {

    /* JADX INFO: renamed from: b */
    protected String f18026b;

    /* JADX INFO: renamed from: d */
    private LatLng f18028d;

    /* JADX INFO: renamed from: e */
    private String f18029e;

    /* JADX INFO: renamed from: a */
    protected BikeRouteNodeType f18025a = BikeRouteNodeType.LOCATION;

    /* JADX INFO: renamed from: c */
    protected int f18027c = -1;

    public static C7751b create() {
        return new C7751b();
    }

    public int getCityCode() {
        return 0;
    }

    public String getKeyword() {
        return this.f18026b;
    }

    public LatLng getLocation() {
        return this.f18028d;
    }

    public BikeRouteNodeType getType() {
        return this.f18025a;
    }

    public String getUid() {
        return this.f18029e;
    }

    public void setCityCode(int i10) {
        this.f18027c = i10;
    }

    public void setKeyword(String str) {
        this.f18026b = str;
    }

    public void setLocation(LatLng latLng) {
        this.f18028d = latLng;
    }

    public void setType(BikeRouteNodeType bikeRouteNodeType) {
        this.f18025a = bikeRouteNodeType;
    }

    public void setUid(String str) {
        this.f18029e = str;
    }

    public String toQuery() {
        C7805a c7805a = new C7805a();
        c7805a.m42047f();
        c7805a.m42042a("type").m42039a(this.f18025a.getNativeType());
        c7805a.m42042a("uid").m42044b(this.f18029e);
        if (this.f18026b != null) {
            c7805a.m42042a("keyword").m42044b(this.f18026b);
        } else {
            c7805a.m42042a("keyword").m42044b("");
        }
        c7805a.m42042a("keyword2").m42044b("");
        LatLng latLng = this.f18028d;
        if (latLng == null || latLng.longitude == 0.0d || latLng.latitude == 0.0d) {
            c7805a.m42042a("xy").m42044b("");
        } else {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
            c7805a.m42042a("xy").m42044b(String.format("%d,%d", Integer.valueOf((int) geoPointLl2mc.getLongitudeE6()), Integer.valueOf((int) geoPointLl2mc.getLatitudeE6())));
        }
        c7805a.m42045d();
        return c7805a.toString();
    }
}
