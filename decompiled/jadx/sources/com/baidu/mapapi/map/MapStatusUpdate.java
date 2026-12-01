package com.baidu.mapapi.map;

import android.graphics.Point;
import android.util.Log;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.C4083b;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public final class MapStatusUpdate {

    /* JADX INFO: renamed from: a */
    private static final String f18563a = "MapStatusUpdate";

    /* JADX INFO: renamed from: b */
    private int f18564b;

    /* JADX INFO: renamed from: c */
    MapStatus f18565c;

    /* JADX INFO: renamed from: d */
    LatLng f18566d;

    /* JADX INFO: renamed from: e */
    LatLngBounds f18567e;

    /* JADX INFO: renamed from: f */
    int f18568f;

    /* JADX INFO: renamed from: g */
    int f18569g;

    /* JADX INFO: renamed from: h */
    float f18570h;

    /* JADX INFO: renamed from: i */
    int f18571i;

    /* JADX INFO: renamed from: j */
    int f18572j;

    /* JADX INFO: renamed from: k */
    float f18573k;

    /* JADX INFO: renamed from: l */
    Point f18574l;

    /* JADX INFO: renamed from: m */
    int f18575m = 0;

    /* JADX INFO: renamed from: n */
    int f18576n = 0;

    /* JADX INFO: renamed from: o */
    int f18577o = 0;

    /* JADX INFO: renamed from: p */
    int f18578p = 0;

    public MapStatusUpdate(int i10) {
        this.f18564b = i10;
    }

    /* JADX INFO: renamed from: a */
    public MapStatus m16814a(C4083b c4083b, MapStatus mapStatus) {
        Point point;
        if (c4083b == null || mapStatus == null) {
            return null;
        }
        Point point2 = mapStatus.targetScreen;
        Point point3 = c4083b.f20397X;
        if (point3 != null) {
            if (point2 != null && (point = c4083b.f20396W) != null && (point.x != point3.x || point.y != point3.y)) {
                point2 = point;
            }
            c4083b.f20397X = null;
        } else {
            c4083b.f20396W = point2;
        }
        Point point4 = point2;
        switch (this.f18564b) {
            case 1:
                MapStatus mapStatus2 = this.f18565c;
                if (mapStatus2.targetScreen != null) {
                    return mapStatus2;
                }
                MapStatus mapStatus3 = this.f18565c;
                return new MapStatus(mapStatus3.rotate, mapStatus3.target, mapStatus3.overlook, mapStatus3.zoom, point4, mapStatus3.bound);
            case 2:
                return new MapStatus(mapStatus.rotate, this.f18566d, mapStatus.overlook, mapStatus.zoom, point4, null);
            case 3:
                LatLngBounds latLngBounds = this.f18567e;
                if (latLngBounds == null) {
                    return null;
                }
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f18567e.northeast);
                double longitudeE6 = geoPointLl2mc.getLongitudeE6();
                double latitudeE6 = geoPointLl2mc2.getLatitudeE6();
                double longitudeE7 = geoPointLl2mc2.getLongitudeE6();
                int latitudeE7 = (int) geoPointLl2mc.getLatitudeE6();
                WinRound winRound = mapStatus.f18553c.f20505j;
                return new MapStatus(mapStatus.rotate, this.f18567e.getCenter(), mapStatus.overlook, c4083b.m17608a((int) longitudeE6, (int) latitudeE6, (int) longitudeE7, latitudeE7, winRound.right - winRound.left, winRound.bottom - winRound.top), point4, null);
            case 4:
                return new MapStatus(mapStatus.rotate, this.f18566d, mapStatus.overlook, this.f18570h, point4, null);
            case 5:
                GeoPoint geoPointM17611a = c4083b.m17611a((c4083b.m17581D() / 2) + this.f18571i, (c4083b.m17691q() / 2) + this.f18572j);
                return new MapStatus(mapStatus.rotate, CoordUtil.mc2ll(geoPointM17611a), mapStatus.overlook, mapStatus.zoom, point4, geoPointM17611a.getLongitudeE6(), geoPointM17611a.getLatitudeE6(), null);
            case 6:
                return new MapStatus(mapStatus.rotate, mapStatus.target, mapStatus.overlook, mapStatus.zoom + this.f18573k, point4, mapStatus.m16802b(), mapStatus.m16804c(), null);
            case 7:
                Point point5 = this.f18574l;
                return new MapStatus(mapStatus.rotate, CoordUtil.mc2ll(c4083b.m17611a(point5.x, point5.y)), mapStatus.overlook, this.f18573k + mapStatus.zoom, this.f18574l, null);
            case 8:
                return new MapStatus(mapStatus.rotate, mapStatus.target, mapStatus.overlook, this.f18570h, point4, mapStatus.m16802b(), mapStatus.m16804c(), null);
            case 9:
                LatLngBounds latLngBounds2 = this.f18567e;
                if (latLngBounds2 == null) {
                    return null;
                }
                GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(latLngBounds2.southwest);
                GeoPoint geoPointLl2mc4 = CoordUtil.ll2mc(this.f18567e.northeast);
                return new MapStatus(mapStatus.rotate, this.f18567e.getCenter(), mapStatus.overlook, c4083b.m17608a((int) geoPointLl2mc3.getLongitudeE6(), (int) geoPointLl2mc4.getLatitudeE6(), (int) geoPointLl2mc4.getLongitudeE6(), (int) geoPointLl2mc3.getLatitudeE6(), this.f18568f, this.f18569g), point4, null);
            case 10:
                if (this.f18567e == null) {
                    return null;
                }
                int iM17581D = (c4083b.m17581D() - this.f18575m) - this.f18577o;
                if (iM17581D < 0) {
                    iM17581D = c4083b.m17581D();
                    Log.e(f18563a, "Bound paddingLeft or paddingRight too larger, please check");
                }
                int iM17691q = (c4083b.m17691q() - this.f18576n) - this.f18578p;
                if (iM17691q < 0) {
                    iM17691q = c4083b.m17691q();
                    Log.e(f18563a, "Bound paddingTop or paddingBottom too larger, please check");
                }
                float fM16809a = m16809a(this.f18567e, c4083b, iM17581D, iM17691q);
                LatLng latLngM16811a = m16811a(this.f18567e, c4083b, m16808a(fM16809a));
                if (latLngM16811a == null) {
                    Log.e(f18563a, "Bound center error");
                    return null;
                }
                c4083b.f20397X = new Point(this.f18575m + (iM17581D / 2), this.f18576n + (iM17691q / 2));
                boolean zM16813a = m16813a(this.f18567e, c4083b);
                boolean zM16812a = m16812a(this.f18575m, this.f18576n, this.f18577o, this.f18578p, c4083b);
                if (zM16813a || zM16812a) {
                    MapStatus mapStatus4 = new MapStatus(LlmConfig.TEMPERATURE_MIN, latLngM16811a, mapStatus.overlook, fM16809a, c4083b.f20397X, null);
                    c4083b.m17621a(m16810a(mapStatus4));
                    return mapStatus4;
                }
                if (c4083b.m17693r() != null) {
                    return c4083b.m17693r().f18565c;
                }
                return null;
            case 11:
                if (this.f18567e == null) {
                    return null;
                }
                int iM17581D2 = (c4083b.m17581D() - this.f18575m) - this.f18577o;
                if (iM17581D2 < 0) {
                    iM17581D2 = c4083b.m17581D();
                    Log.e(f18563a, "Bound paddingLeft or paddingRight too larger, please check");
                }
                int i10 = iM17581D2;
                int iM17691q2 = (c4083b.m17691q() - this.f18576n) - this.f18578p;
                if (iM17691q2 < 0) {
                    iM17691q2 = c4083b.m17691q();
                    Log.e(f18563a, "Bound paddingTop or paddingBottom too larger, please check");
                }
                int i11 = iM17691q2;
                GeoPoint geoPointLl2mc5 = CoordUtil.ll2mc(this.f18567e.southwest);
                GeoPoint geoPointLl2mc6 = CoordUtil.ll2mc(this.f18567e.northeast);
                float fM17608a = c4083b.m17608a((int) geoPointLl2mc5.getLongitudeE6(), (int) geoPointLl2mc6.getLatitudeE6(), (int) geoPointLl2mc6.getLongitudeE6(), (int) geoPointLl2mc5.getLatitudeE6(), i10, i11);
                c4083b.f20397X = new Point(this.f18575m + (i10 / 2), this.f18576n + (i11 / 2));
                return new MapStatus(LlmConfig.TEMPERATURE_MIN, this.f18567e.getCenter(), mapStatus.overlook, fM17608a, c4083b.f20397X, null);
            default:
                return null;
        }
    }

    private MapStatusUpdate() {
    }

    /* JADX INFO: renamed from: a */
    private float m16809a(LatLngBounds latLngBounds, C4083b c4083b, int i10, int i11) {
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.southwest);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngBounds.northeast);
        int longitudeE6 = (int) geoPointLl2mc.getLongitudeE6();
        int latitudeE6 = (int) geoPointLl2mc.getLatitudeE6();
        return c4083b.m17608a(longitudeE6, (int) geoPointLl2mc2.getLatitudeE6(), (int) geoPointLl2mc2.getLongitudeE6(), latitudeE6, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    private boolean m16813a(LatLngBounds latLngBounds, C4083b c4083b) {
        MapStatusUpdate mapStatusUpdateM17693r = c4083b.m17693r();
        if (mapStatusUpdateM17693r == null) {
            return true;
        }
        LatLng latLng = latLngBounds.southwest;
        double d10 = latLng.latitude;
        double d11 = latLng.longitude;
        LatLng latLng2 = latLngBounds.northeast;
        double d12 = latLng2.latitude;
        double d13 = latLng2.longitude;
        LatLngBounds latLngBounds2 = mapStatusUpdateM17693r.f18567e;
        LatLng latLng3 = latLngBounds2.southwest;
        double d14 = latLng3.latitude;
        double d15 = latLng3.longitude;
        LatLng latLng4 = latLngBounds2.northeast;
        return (d10 == d14 && d11 == d15 && d12 == latLng4.latitude && d13 == latLng4.longitude) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m16812a(int i10, int i11, int i12, int i13, C4083b c4083b) {
        MapStatusUpdate mapStatusUpdateM17693r = c4083b.m17693r();
        return (mapStatusUpdateM17693r != null && i10 == mapStatusUpdateM17693r.f18575m && i11 == mapStatusUpdateM17693r.f18576n && i12 == mapStatusUpdateM17693r.f18577o && i13 == mapStatusUpdateM17693r.f18578p) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private LatLng m16811a(LatLngBounds latLngBounds, C4083b c4083b, float f10) {
        double longitudeE6;
        double latitudeE6;
        double latitudeE7;
        if (latLngBounds == null || c4083b == null) {
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.getCenter());
        int i10 = this.f18575m;
        double d10 = i10 * f10;
        int i11 = this.f18577o;
        double d11 = i11 * f10;
        double d12 = this.f18576n * f10;
        double d13 = this.f18578p * f10;
        if (i10 > i11) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() - ((d10 - d11) / 2.0d);
        } else if (i10 < i11) {
            longitudeE6 = geoPointLl2mc.getLongitudeE6() + ((d11 - d10) / 2.0d);
        } else {
            longitudeE6 = geoPointLl2mc.getLongitudeE6();
        }
        int i12 = this.f18576n;
        int i13 = this.f18578p;
        if (i12 < i13) {
            latitudeE7 = geoPointLl2mc.getLatitudeE6() - ((d13 - d12) / 2.0d);
        } else {
            if (i12 > i13) {
                latitudeE7 = geoPointLl2mc.getLatitudeE6();
                d12 -= d13;
            } else {
                latitudeE6 = geoPointLl2mc.getLatitudeE6();
            }
            return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
        }
        latitudeE6 = latitudeE7 + (d12 / 2.0d);
        return CoordUtil.mc2ll(new GeoPoint(latitudeE6, longitudeE6));
    }

    /* JADX INFO: renamed from: a */
    private MapStatusUpdate m16810a(MapStatus mapStatus) {
        MapStatusUpdate mapStatusUpdate = new MapStatusUpdate();
        synchronized (this) {
            mapStatusUpdate.f18565c = mapStatus;
            mapStatusUpdate.f18567e = this.f18567e;
            mapStatusUpdate.f18575m = this.f18575m;
            mapStatusUpdate.f18576n = this.f18576n;
            mapStatusUpdate.f18577o = this.f18577o;
            mapStatusUpdate.f18578p = this.f18578p;
        }
        return mapStatusUpdate;
    }

    /* JADX INFO: renamed from: a */
    private float m16808a(float f10) {
        return (float) (Math.pow(2.0d, 18.0f - f10) / ((double) SysOSUtil.getDensityDpi()));
    }
}
