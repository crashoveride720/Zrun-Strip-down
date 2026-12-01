package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class TileOverlayOptions {

    /* JADX INFO: renamed from: a */
    private static Bundle f19068a = null;

    /* JADX INFO: renamed from: b */
    private static final String f19069b = "TileOverlayOptions";

    /* JADX INFO: renamed from: d */
    private TileProvider f19071d;
    public int datasource;
    public String urlString;

    /* JADX INFO: renamed from: c */
    private int f19070c = 209715200;

    /* JADX INFO: renamed from: e */
    private int f19072e = 20;

    /* JADX INFO: renamed from: f */
    private int f19073f = 3;

    /* JADX INFO: renamed from: g */
    private int f19074g = 15786414;

    /* JADX INFO: renamed from: h */
    private int f19075h = -20037726;

    /* JADX INFO: renamed from: i */
    private int f19076i = -15786414;

    /* JADX INFO: renamed from: j */
    private int f19077j = 20037726;

    public TileOverlayOptions() {
        Bundle bundle = new Bundle();
        f19068a = bundle;
        bundle.putInt("rectr", this.f19074g);
        f19068a.putInt("rectb", this.f19075h);
        f19068a.putInt("rectl", this.f19076i);
        f19068a.putInt("rectt", this.f19077j);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m16913a() {
        f19068a.putString("url", this.urlString);
        f19068a.putInt("datasource", this.datasource);
        f19068a.putInt("maxDisplay", this.f19072e);
        f19068a.putInt("minDisplay", this.f19073f);
        f19068a.putInt("sdktiletmpmax", this.f19070c);
        return f19068a;
    }

    public TileOverlayOptions setMaxTileTmp(int i10) {
        this.f19070c = i10;
        return this;
    }

    public TileOverlayOptions setPositionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            C16412h0.m82600a("BDMapSDKException: bound can not be null");
            return null;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(latLngBounds.northeast);
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(latLngBounds.southwest);
        double latitudeE6 = geoPointLl2mc.getLatitudeE6();
        double longitudeE6 = geoPointLl2mc2.getLongitudeE6();
        double latitudeE7 = geoPointLl2mc2.getLatitudeE6();
        double longitudeE7 = geoPointLl2mc.getLongitudeE6();
        if (latitudeE6 <= latitudeE7 || longitudeE7 <= longitudeE6) {
            Log.e(f19069b, "BDMapSDKException: bounds is illegal, use default bounds");
            return this;
        }
        f19068a.putInt("rectr", (int) longitudeE7);
        f19068a.putInt("rectb", (int) latitudeE7);
        f19068a.putInt("rectl", (int) longitudeE6);
        f19068a.putInt("rectt", (int) latitudeE6);
        return this;
    }

    public TileOverlayOptions tileProvider(TileProvider tileProvider) {
        if (tileProvider == null) {
            return null;
        }
        if (tileProvider instanceof UrlTileProvider) {
            this.datasource = 1;
            String tileUrl = ((UrlTileProvider) tileProvider).getTileUrl();
            if (tileUrl == null || "".equals(tileUrl) || !tileUrl.contains("{x}") || !tileUrl.contains("{y}") || !tileUrl.contains("{z}")) {
                Log.e(f19069b, "tile url template is illegal, must contains {x}、{y}、{z}");
                return null;
            }
            this.urlString = tileUrl;
        } else {
            if (!(tileProvider instanceof FileTileProvider)) {
                Log.e(f19069b, "tileProvider must be UrlTileProvider or FileTileProvider");
                return null;
            }
            this.datasource = 0;
        }
        this.f19071d = tileProvider;
        int maxDisLevel = tileProvider.getMaxDisLevel();
        int minDisLevel = tileProvider.getMinDisLevel();
        if (maxDisLevel > 21 || minDisLevel < 3) {
            Log.e(f19069b, "display level is illegal");
            return this;
        }
        m16912a(maxDisLevel, minDisLevel);
        return this;
    }

    /* JADX INFO: renamed from: a */
    public TileOverlay m16914a(BaiduMap baiduMap) {
        return new TileOverlay(baiduMap, this.f19071d);
    }

    /* JADX INFO: renamed from: a */
    private TileOverlayOptions m16912a(int i10, int i11) {
        this.f19072e = i10;
        this.f19073f = i11;
        return this;
    }
}
