package com.baidu.navisdk.module.ace;

import com.baidu.mapframework.common.mapview.MapViewFactory;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.BmMCPoint;
import com.baidu.platform.comapi.bmsdk.BmPolygon;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import com.baidu.platform.comapi.map.BaiduMapSurfaceView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.ace.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4947a {

    /* JADX INFO: renamed from: b */
    private BmLayer f23718b;

    /* JADX INFO: renamed from: a */
    private final List<BmPolygon> f23717a = new ArrayList();

    /* JADX INFO: renamed from: c */
    private int f23719c = 605585143;

    public C4947a() {
        if (C4820j.m21710e()) {
            this.f23718b = new BmLayer(true);
        }
    }

    /* JADX INFO: renamed from: a */
    private BmPolygon m22655a(C4948b c4948b) {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ACEAoiDrawer", "createPolygone(), model = " + c4948b);
        }
        BmLayer bmLayer = new BmLayer(true);
        BaiduMapSurfaceView mapView = MapViewFactory.getInstance().getMapView();
        if (!mapView.getBmlayers().contains(bmLayer)) {
            mapView.addBmLayerBelow(MapViewFactory.getInstance().getMapView().getDefaultLocationLay(), bmLayer);
        }
        BmPolygon bmPolygon = new BmPolygon();
        BmGeoElement bmGeoElement = new BmGeoElement(0);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < c4948b.f23720a.size(); i10++) {
            arrayList.add(new BmMCPoint(c4948b.f23720a.get(i10).m39793a(), c4948b.f23720a.get(i10).m39798b()));
        }
        bmGeoElement.setPoints(arrayList);
        BmLineStyle bmLineStyle = new BmLineStyle();
        bmLineStyle.setWidth(2);
        bmLineStyle.setColor(-16739841);
        bmLineStyle.setLineType(1);
        bmGeoElement.setStyle(bmLineStyle);
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        bmSurfaceStyle.setColor(this.f23719c);
        bmPolygon.addGeoElement(bmGeoElement);
        bmPolygon.setSurfaceStyle(bmSurfaceStyle);
        return bmPolygon;
    }

    /* JADX INFO: renamed from: b */
    private void m22656b(List<C4948b> list) {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ACEAoiDrawer", "drawAll(), modelList = " + list);
        }
        if (C4820j.m21710e() && list != null) {
            BmLayer bmLayer = new BmLayer(true);
            BaiduMapSurfaceView mapView = MapViewFactory.getInstance().getMapView();
            if (!mapView.getBmlayers().contains(bmLayer)) {
                mapView.addBmLayerBelow(MapViewFactory.getInstance().getMapView().getDefaultLocationLay(), bmLayer);
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                BmPolygon bmPolygonM22655a = m22655a(list.get(i10));
                this.f23717a.add(bmPolygonM22655a);
                bmLayer.addDrawItem(bmPolygonM22655a);
            }
            bmLayer.setClickable(false);
            bmLayer.commitUpdate();
            this.f23718b = bmLayer;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m22659b() {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ACEAoiDrawer", "hide(), mPolygonList = " + this.f23717a);
        }
        Iterator<BmPolygon> it = this.f23717a.iterator();
        while (it.hasNext()) {
            it.next().setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22658a(List<C4948b> list) {
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ACEAoiDrawer", "showAll(), modelList = " + list);
        }
        if (list == null) {
            return;
        }
        m22657a();
        try {
            m22656b(list);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22657a() {
        if (C4820j.m21709d()) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.ACE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ACEAoiDrawer", "clear(), mPolygonList = " + this.f23717a + " mLayer = " + this.f23718b);
        }
        m22659b();
        BmLayer bmLayer = this.f23718b;
        if (bmLayer != null) {
            bmLayer.clearDrawItems();
            this.f23718b.commitUpdate();
            try {
                MapViewFactory.getInstance().getMapView().removeBmLayer(this.f23718b);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            this.f23718b = null;
        }
        this.f23717a.clear();
    }
}
