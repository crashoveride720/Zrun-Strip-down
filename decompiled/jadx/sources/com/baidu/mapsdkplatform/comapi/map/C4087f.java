package com.baidu.mapsdkplatform.comapi.map;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.mapsdkplatform.comapi.map.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4087f {
    /* JADX INFO: renamed from: a */
    private static LatLng m17739a(LatLng latLng, LatLng latLng2, double d10, double d11) {
        double d12 = latLng.latitude;
        double d13 = latLng2.latitude;
        double d14 = latLng.longitude;
        double d15 = latLng2.longitude;
        double dSin = Math.sin((1.0d - d10) * d11) / Math.sin(d11);
        double dSin2 = Math.sin(d10 * d11) / Math.sin(d11);
        double dM17740b = m17740b(d12);
        double dM17740b2 = m17740b(d13);
        double dM17740b3 = m17740b(d14);
        double dM17740b4 = m17740b(d15);
        double dCos = (Math.cos(dM17740b) * dSin * Math.cos(dM17740b3)) + (Math.cos(dM17740b2) * dSin2 * Math.cos(dM17740b4));
        double dCos2 = (Math.cos(dM17740b) * dSin * Math.sin(dM17740b3)) + (Math.cos(dM17740b2) * dSin2 * Math.sin(dM17740b4));
        return new LatLng(m17737a(Math.atan2((dSin * Math.sin(dM17740b)) + (dSin2 * Math.sin(dM17740b2)), Math.sqrt(Math.pow(dCos, 2.0d) + Math.pow(dCos2, 2.0d)))), m17737a(Math.atan2(dCos2, dCos)));
    }

    /* JADX INFO: renamed from: b */
    public static List<LatLng> m17741b(LatLng latLng, LatLng latLng2) {
        double dM17742c = m17742c(latLng, latLng2);
        ArrayList arrayList = new ArrayList();
        if (150000.0d > dM17742c || dM17742c < 250000.0d) {
            arrayList.add(latLng);
            arrayList.add(latLng2);
            return arrayList;
        }
        double dRound = Math.round(dM17742c / 150000.0d);
        double dM17738a = m17738a(latLng, latLng2);
        arrayList.add(latLng);
        double d10 = 0.0d;
        while (d10 < dRound) {
            LatLng latLng3 = latLng;
            LatLng latLng4 = latLng2;
            arrayList.add(m17739a(latLng3, latLng4, d10 / dRound, dM17738a));
            d10 += 1.0d;
            latLng = latLng3;
            latLng2 = latLng4;
        }
        arrayList.add(latLng2);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static double m17742c(LatLng latLng, LatLng latLng2) {
        if (latLng != null && latLng2 != null) {
            Point pointLl2point = CoordUtil.ll2point(latLng);
            Point pointLl2point2 = CoordUtil.ll2point(latLng2);
            if (pointLl2point != null && pointLl2point2 != null) {
                return CoordUtil.getDistance(pointLl2point, pointLl2point2);
            }
        }
        return -1.0d;
    }

    /* JADX INFO: renamed from: b */
    private static double m17740b(double d10) {
        return (d10 * 3.141592653589793d) / 180.0d;
    }

    /* JADX INFO: renamed from: a */
    private static double m17738a(LatLng latLng, LatLng latLng2) {
        double dM17740b = m17740b(latLng.latitude);
        double dM17740b2 = m17740b(latLng2.latitude);
        double dM17740b3 = m17740b(latLng.longitude);
        return Math.acos((Math.sin(dM17740b) * Math.sin(dM17740b2)) + (Math.cos(dM17740b) * Math.cos(dM17740b2) * Math.cos(Math.abs(m17740b(latLng2.longitude) - dM17740b3))));
    }

    /* JADX INFO: renamed from: a */
    private static double m17737a(double d10) {
        return (d10 / 3.141592653589793d) * 180.0d;
    }
}
