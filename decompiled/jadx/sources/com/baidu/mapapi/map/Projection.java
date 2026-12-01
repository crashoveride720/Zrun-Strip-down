package com.baidu.mapapi.map;

import android.graphics.Point;
import android.graphics.PointF;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4083b;
import com.baidu.mapsdkplatform.comapi.map.C4100s;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class Projection {

    /* JADX INFO: renamed from: a */
    private C4083b f18912a;

    public Projection(C4083b c4083b) {
        this.f18912a = c4083b;
    }

    public LatLng fromScreenLocation(Point point) {
        C4083b c4083b;
        if (point == null || (c4083b = this.f18912a) == null) {
            return null;
        }
        return CoordUtil.mc2ll(c4083b.m17611a(point.x, point.y));
    }

    public Point geoPoint3toScreenLocation(LatLng latLng, int i10) {
        if (latLng == null || this.f18912a == null || i10 < 0) {
            return null;
        }
        return this.f18912a.m17610a(CoordUtil.ll2mc(latLng), i10);
    }

    public float metersToEquatorPixels(float f10) {
        return f10 <= LlmConfig.TEMPERATURE_MIN ? LlmConfig.TEMPERATURE_MIN : (float) (((double) f10) / this.f18912a.m17583E());
    }

    public PointF toOpenGLLocation(LatLng latLng, MapStatus mapStatus) {
        if (latLng == null || mapStatus == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        C4100s c4100s = mapStatus.f18553c;
        return new PointF((float) (geoPointLl2mc.getLongitudeE6() - c4100s.f20499d), (float) (geoPointLl2mc.getLatitudeE6() - c4100s.f20500e));
    }

    public PointF toOpenGLNormalization(LatLng latLng, MapStatus mapStatus) {
        if (latLng == null || mapStatus == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLng);
        C4100s.a aVar = mapStatus.f18553c.f20506k;
        return new PointF((float) ((((geoPointLl2mc.getLongitudeE6() - aVar.f20515a) * 2.0d) / Math.abs(aVar.f20516b - aVar.f20515a)) - 1.0d), (float) ((((geoPointLl2mc.getLatitudeE6() - aVar.f20518d) * 2.0d) / Math.abs(aVar.f20517c - aVar.f20518d)) - 1.0d));
    }

    public Point toScreenLocation(LatLng latLng) {
        if (latLng == null || this.f18912a == null) {
            return null;
        }
        return this.f18912a.m17609a(CoordUtil.ll2mc(latLng));
    }
}
