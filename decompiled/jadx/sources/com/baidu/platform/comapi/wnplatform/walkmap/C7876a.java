package com.baidu.platform.comapi.wnplatform.walkmap;

import android.graphics.Point;
import android.os.Bundle;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdate;
import com.baidu.mapapi.map.MapView;
import com.baidu.platform.comapi.wnplatform.p223p.C7855f;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.walkmap.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7876a {

    /* JADX INFO: renamed from: a */
    SoftReference<MapView> f38325a = null;

    /* JADX INFO: renamed from: b */
    private BaiduMap f38326b;

    /* JADX INFO: renamed from: c */
    private WNaviBaiduMap f38327c;

    /* JADX INFO: renamed from: d */
    private InterfaceC7880e f38328d;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.walkmap.a$a */
    public class a implements BaiduMap.OnMapStatusChangeListener {
        public a() {
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
        public void onMapStatusChange(MapStatus mapStatus) {
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
        public void onMapStatusChangeFinish(MapStatus mapStatus) {
            if (C7876a.this.f38328d == null) {
                return;
            }
            C7876a.this.f38328d.mo41178a();
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
        public void onMapStatusChangeStart(MapStatus mapStatus) {
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
        public void onMapStatusChangeStart(MapStatus mapStatus, int i10) {
        }
    }

    public C7876a(MapView mapView) {
        m42417a(mapView);
    }

    /* JADX INFO: renamed from: a */
    public void m42417a(MapView mapView) {
        SoftReference<MapView> softReference = new SoftReference<>(mapView);
        this.f38325a = softReference;
        this.f38326b = softReference.get().getMap();
        this.f38327c = WNaviBaiduMap.getInstance();
    }

    /* JADX INFO: renamed from: b */
    public MapStatus m42420b() {
        return this.f38326b.getMapStatus();
    }

    /* JADX INFO: renamed from: c */
    public float m42421c() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: d */
    public void m42422d() {
    }

    /* JADX INFO: renamed from: e */
    public void m42423e() {
        this.f38325a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m42413a() {
        this.f38325a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m42416a(MapStatusUpdate mapStatusUpdate) {
        this.f38326b.setMapStatus(mapStatusUpdate);
    }

    /* JADX INFO: renamed from: a */
    public void m42418a(InterfaceC7880e interfaceC7880e) {
        this.f38328d = interfaceC7880e;
        this.f38326b.setOnMapStatusChangeListener(new a());
    }

    /* JADX INFO: renamed from: a */
    public void m42415a(MapStatus mapStatus, int i10) {
        this.f38326b.animateMapStatus(C7855f.m42314a(mapStatus), i10);
    }

    /* JADX INFO: renamed from: a */
    public void m42414a(int i10, int i11) {
        this.f38326b.setCompassPosition(new Point(i10, i11));
    }

    /* JADX INFO: renamed from: a */
    public float m42412a(Bundle bundle, int i10, int i11) {
        return this.f38327c.getZoomToBound(bundle, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public void m42419a(boolean z10) {
        WNaviBaiduMap.showMapPoi(z10);
    }
}
