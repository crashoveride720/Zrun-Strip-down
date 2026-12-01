package com.baidu.mapapi.model;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapsdkplatform.comapi.util.C4115b;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.mapsdkplatform.comjni.tools.C4120a;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CoordUtil {
    public static LatLng Coordinate_encryptEx(float f10, float f11, String str) {
        return C4115b.m17840a(f10, f11, str);
    }

    public static LatLng decodeLocation(String str) {
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(C4115b.m17842a(str)) : C4115b.m17842a(str);
    }

    public static List<LatLng> decodeLocationList(String str) {
        return C4115b.m17846b(str);
    }

    public static List<List<LatLng>> decodeLocationList2D(String str) {
        return C4115b.m17847c(str);
    }

    public static LatLng decodeNodeLocation(String str) {
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(C4115b.m17848d(str)) : C4115b.m17848d(str);
    }

    public static double getDistance(Point point, Point point2) {
        return C4120a.m17910a(point, point2);
    }

    public static int getMCDistanceByOneLatLngAndRadius(LatLng latLng, int i10) {
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? C4115b.m17839a(CoordTrans.gcjToBaidu(latLng), i10) : C4115b.m17839a(latLng, i10);
    }

    public static GeoPoint ll2mc(LatLng latLng) {
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? C4115b.m17844a(CoordTrans.gcjToBaidu(latLng)) : C4115b.m17844a(latLng);
    }

    public static GeoPoint ll2mcDirect(LatLng latLng) {
        return C4115b.m17844a(latLng);
    }

    public static Point ll2point(LatLng latLng) {
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? C4115b.m17845b(CoordTrans.gcjToBaidu(latLng)) : C4115b.m17845b(latLng);
    }

    public static LatLng mc2ll(GeoPoint geoPoint) {
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(C4115b.m17841a(geoPoint)) : C4115b.m17841a(geoPoint);
    }

    public static LatLng mc2llDirect(GeoPoint geoPoint) {
        return C4115b.m17841a(geoPoint);
    }
}
