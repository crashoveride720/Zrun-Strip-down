package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class WeightedLatLng extends C3839e.a {
    public static final double DEFAULT_INTENSITY = 1.0d;

    /* JADX INFO: renamed from: a */
    private Point f19161a;
    public final double intensity;
    public final LatLng mLatLng;

    public WeightedLatLng(LatLng latLng, double d10) {
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: latLng can not be null");
            throw null;
        }
        this.mLatLng = latLng;
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        this.f19161a = new Point((int) geoPointLl2mc.getLongitudeE6(), (int) geoPointLl2mc.getLatitudeE6());
        if (d10 > 0.0d) {
            this.intensity = d10;
        } else {
            this.intensity = 1.0d;
        }
    }

    public double getIntensity() {
        return this.intensity;
    }

    @Override // com.baidu.mapapi.map.C3839e.a
    public Point getPoint() {
        return this.f19161a;
    }

    public WeightedLatLng(LatLng latLng) {
        this(latLng, 1.0d);
    }
}
