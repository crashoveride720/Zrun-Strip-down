package com.baidu.platform.comapi.wnplatform.p223p;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7851b {
    /* JADX INFO: renamed from: a */
    public static GeoPoint m42309a(double d10, double d11) {
        LatLng latLngM42308a = m42308a(new LatLng(d11, d10), "wgs84");
        return new GeoPoint((int) (latLngM42308a.latitude * 100000.0d), (int) (latLngM42308a.longitude * 100000.0d));
    }

    /* JADX INFO: renamed from: a */
    private static LatLng m42308a(LatLng latLng, String str) {
        if (latLng == null) {
            return null;
        }
        return CoordUtil.Coordinate_encryptEx((float) latLng.longitude, (float) latLng.latitude, str);
    }
}
