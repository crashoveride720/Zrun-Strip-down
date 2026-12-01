package com.baidu.platform.comapi.wnplatform.p223p;

import com.baidu.mapapi.CoordType;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;
import com.baidu.platform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7855f {
    /* JADX INFO: renamed from: a */
    public static LatLng m42315a(GeoPoint geoPoint) {
        LatLng latLngCoordinate_encryptEx = CoordUtil.Coordinate_encryptEx(((float) geoPoint.getLongitudeE6()) / 100000.0f, ((float) geoPoint.getLatitudeE6()) / 100000.0f, "gcj02");
        return SDKInitializer.getCoordType() == CoordType.GCJ02 ? CoordTrans.baiduToGcj(latLngCoordinate_encryptEx) : latLngCoordinate_encryptEx;
    }

    /* JADX INFO: renamed from: a */
    public static MapStatusUpdate m42314a(MapStatus mapStatus) {
        return MapStatusUpdateFactory.newMapStatus(mapStatus);
    }
}
