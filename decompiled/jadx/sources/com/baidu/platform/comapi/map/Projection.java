package com.baidu.platform.comapi.map;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.basestruct.Point;

/* JADX INFO: loaded from: classes3.dex */
public interface Projection {
    GeoPoint fromPixels(int i10, int i11);

    float metersToEquatorPixels(float f10);

    Point toPixels(GeoPoint geoPoint, int i10, Point point);

    Point toPixels(GeoPoint geoPoint, Point point);

    Point world2Screen(float f10, float f11, float f12);
}
