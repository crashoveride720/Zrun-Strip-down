package com.baidu.navisdk.util.logic;

import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.h */
/* JADX INFO: loaded from: classes3.dex */
public class C7366h {
    /* JADX INFO: renamed from: a */
    public static GeoPoint m38715a() {
        GeoPoint geoPoint = new GeoPoint();
        int[] iArr = {0};
        int[] iArr2 = {0};
        if (!BNRouteGuider.getInstance().getCarPoint(iArr, iArr2) || iArr[0] == 0 || iArr2[0] == 0) {
            LogUtil.m37974e("BNLocationPointUtil", "getCarGeoPoint. Engine(guidance_control) value is valid, set LastValidLocation as car point.");
            geoPoint = C7365g.m38703j().m38710e();
        } else {
            LogUtil.m37974e("BNLocationPointUtil", "getCarGeoPoint. Engine(guidance_control) value is valid");
            geoPoint.setLongitudeE6(iArr[0]);
            geoPoint.setLatitudeE6(iArr2[0]);
        }
        if (geoPoint == null || !geoPoint.isValid()) {
            geoPoint = C7365g.m38703j().m38708c();
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNLocationPointUtil", "getCarGeoPoint --> carGeoPt = " + geoPoint);
        }
        return geoPoint;
    }

    /* JADX INFO: renamed from: b */
    public static GeoPoint m38716b() {
        new GeoPoint();
        GeoPoint geoPointM38710e = C7365g.m38703j().m38710e();
        if (geoPointM38710e == null || !geoPointM38710e.isValid()) {
            geoPointM38710e = C7365g.m38703j().m38708c();
        }
        if (geoPointM38710e == null || !geoPointM38710e.isValid()) {
            int[] iArr = {0};
            int[] iArr2 = {0};
            if (BNRouteGuider.getInstance().getCarPoint(iArr, iArr2) && iArr[0] != 0 && iArr2[0] != 0) {
                LogUtil.m37974e("BNLocationPointUtil", "getCarGeoPoint. Engine(guidance_control) value is valid");
                if (geoPointM38710e == null) {
                    geoPointM38710e = new GeoPoint();
                }
                geoPointM38710e.setLongitudeE6(iArr[0]);
                geoPointM38710e.setLatitudeE6(iArr2[0]);
            }
        }
        return geoPointM38710e;
    }
}
