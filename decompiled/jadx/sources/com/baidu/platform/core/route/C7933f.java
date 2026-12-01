package com.baidu.platform.core.route;

import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.search.route.IndoorRoutePlanOption;
import com.baidu.platform.base.AbstractC7566c;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.domain.InterfaceC7957b;

/* JADX INFO: renamed from: com.baidu.platform.core.route.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7933f extends AbstractC7566c {
    public C7933f(IndoorRoutePlanOption indoorRoutePlanOption) {
        m42589a(indoorRoutePlanOption);
    }

    /* JADX INFO: renamed from: a */
    private void m42589a(IndoorRoutePlanOption indoorRoutePlanOption) {
        this.f36397d.m42675a("qt", "indoornavi");
        this.f36397d.m42675a("rp_format", BodyData.TYPE_JSON);
        this.f36397d.m42675a("version", "1");
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(indoorRoutePlanOption.mFrom.getLocation());
        if (geoPointLl2mc != null) {
            this.f36397d.m42675a("sn", (String.format("%f,%f", Double.valueOf(geoPointLl2mc.getLongitudeE6()), Double.valueOf(geoPointLl2mc.getLatitudeE6())) + "|" + indoorRoutePlanOption.mFrom.getFloor()).replaceAll(" ", ""));
        }
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(indoorRoutePlanOption.mTo.getLocation());
        if (geoPointLl2mc2 != null) {
            this.f36397d.m42675a("en", (String.format("%f,%f", Double.valueOf(geoPointLl2mc2.getLongitudeE6()), Double.valueOf(geoPointLl2mc2.getLatitudeE6())) + "|" + indoorRoutePlanOption.mTo.getFloor()).replaceAll(" ", ""));
        }
    }

    @Override // com.baidu.platform.base.AbstractC7566c
    /* JADX INFO: renamed from: a */
    public String mo40212a(InterfaceC7957b interfaceC7957b) {
        return interfaceC7957b.mo42667q();
    }
}
