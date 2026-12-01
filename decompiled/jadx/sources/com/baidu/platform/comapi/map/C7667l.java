package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import com.baidu.platform.comapi.location.CoordinateUtil;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.l */
/* JADX INFO: loaded from: classes3.dex */
public class C7667l {
    /* JADX INFO: renamed from: a */
    public static GeoPoint m40910a(GeoPoint geoPoint) {
        Point pointBd09llTobd09mc = CoordinateUtil.bd09llTobd09mc(geoPoint.getLongitude(), geoPoint.getLatitude());
        if (pointBd09llTobd09mc != null) {
            return new GeoPoint(pointBd09llTobd09mc.getDoubleY(), pointBd09llTobd09mc.getDoubleX());
        }
        return null;
    }
}
