package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmMultiPoint;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiPoint extends Overlay {

    /* JADX INFO: renamed from: g */
    List<MultiPointItem> f18715g;

    /* JADX INFO: renamed from: h */
    BitmapDescriptor f18716h;

    /* JADX INFO: renamed from: i */
    int f18717i;

    /* JADX INFO: renamed from: j */
    int f18718j;

    /* JADX INFO: renamed from: k */
    float f18719k;

    /* JADX INFO: renamed from: l */
    float f18720l;

    /* JADX INFO: renamed from: m */
    boolean f18721m = true;

    /* JADX INFO: renamed from: n */
    private BmMultiPoint f18722n;

    public MultiPoint() {
        this.type = EnumC4085d.multiPoint;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        List<MultiPointItem> list = this.f18715g;
        if (list != null && list.size() > 0) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18715g.get(0).getPoint());
            bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f18715g.size(); i10++) {
                MultiPointItem multiPointItem = this.f18715g.get(i10);
                if (multiPointItem != null) {
                    arrayList.add(multiPointItem.getPoint());
                }
            }
            Overlay.m16853c(arrayList, bundle);
        }
        BitmapDescriptor bitmapDescriptor = this.f18716h;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.m16739a());
        }
        bundle.putInt("isClickable", this.f18721m ? 1 : 0);
        bundle.putFloat("anchor_x", this.f18719k);
        bundle.putFloat("anchor_y", this.f18720l);
        bundle.putFloat("pointsize_x", this.f18717i);
        bundle.putFloat("pointsize_y", this.f18718j);
        return bundle;
    }

    public void anchor(float f10, float f11) {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f || f11 < LlmConfig.TEMPERATURE_MIN || f11 > 1.0f) {
            return;
        }
        this.f18719k = f10;
        this.f18720l = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmMultiPoint bmMultiPoint = this.f18722n;
        if (bmMultiPoint == null || this.f18760f == null) {
            return;
        }
        bmMultiPoint.m40492b(this.f18719k);
        this.f18722n.m40494c(this.f18720l);
        this.f18760f.m40484b();
    }

    public float getAnchorX() {
        return this.f18719k;
    }

    public float getAnchorY() {
        return this.f18720l;
    }

    public BitmapDescriptor getIcon() {
        return this.f18716h;
    }

    public MultiPointItem getMultiPointItem(int i10) {
        List<MultiPointItem> list = this.f18715g;
        if (list == null || i10 >= list.size()) {
            return null;
        }
        return this.f18715g.get(i10);
    }

    public List<MultiPointItem> getMultiPointItems() {
        return this.f18715g;
    }

    public int getPointSizeHeight() {
        return this.f18718j;
    }

    public int getPointSizeWidth() {
        return this.f18717i;
    }

    public boolean isClickable() {
        return this.f18721m;
    }

    public void setClickable(boolean z10) {
        this.f18721m = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmMultiPoint bmMultiPoint = this.f18722n;
        if (bmMultiPoint == null || this.f18760f == null) {
            return;
        }
        bmMultiPoint.m40447a(z10);
        this.f18760f.m40484b();
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            C16412h0.m82600a("BDMapSDKException: marker's icon can not be null");
            return;
        }
        this.f18716h = bitmapDescriptor;
        if (this.f18717i == 0) {
            this.f18717i = bitmapDescriptor.getBitmap().getWidth();
        }
        if (this.f18718j == 0) {
            this.f18718j = bitmapDescriptor.getBitmap().getHeight();
        }
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            if (this.f18722n == null || this.f18760f == null) {
                return;
            }
            this.f18722n.m40490a(new BmBitmapResource(this.f18716h.getBitmap()));
            this.f18760f.m40484b();
        }
    }

    public void setMultiPointItems(List<MultiPointItem> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: multiPointItems list can not be null");
            return;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: multiPointItems list can not contains null");
            return;
        }
        this.f18715g = list;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmMultiPoint bmMultiPoint = this.f18722n;
        if (bmMultiPoint == null || this.f18760f == null) {
            return;
        }
        bmMultiPoint.m40493c();
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18715g.get(0).getPoint());
        this.f18722n.m40489a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        BmGeoElement bmGeoElement = new BmGeoElement();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f18715g.size(); i10++) {
            MultiPointItem multiPointItem = this.f18715g.get(i10);
            if (multiPointItem != null) {
                GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(multiPointItem.getPoint());
                arrayList.add(new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
            }
        }
        bmGeoElement.m40460a(arrayList);
        this.f18722n.m40488a(bmGeoElement);
        this.f18760f.m40484b();
    }

    public void setPointSize(int i10, int i11) {
        if (this.f18717i <= 0 || this.f18718j <= 0) {
            C16412h0.m82600a("BDMapSDKException: MultiPoint setPointSize can not be 0 Or can't less than 0");
            return;
        }
        this.f18717i = i10;
        this.f18718j = i11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmMultiPoint bmMultiPoint = this.f18722n;
        if (bmMultiPoint == null || this.f18760f == null) {
            return;
        }
        bmMultiPoint.m40491b(this.f18717i);
        this.f18722n.m40487a(this.f18718j);
        this.f18760f.m40484b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        BmMultiPoint bmMultiPoint = new BmMultiPoint();
        this.f18722n = bmMultiPoint;
        bmMultiPoint.m40486a(this);
        setDrawItem(this.f18722n);
        super.getDrawItem();
        this.f18722n.m40492b(this.f18719k);
        this.f18722n.m40494c(this.f18720l);
        this.f18722n.m40491b(this.f18717i);
        this.f18722n.m40487a(this.f18718j);
        this.f18722n.m40447a(this.f18721m);
        List<MultiPointItem> list = this.f18715g;
        if (list != null && list.size() > 0) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18715g.get(0).getPoint());
            this.f18722n.m40489a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            BmGeoElement bmGeoElement = new BmGeoElement();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f18715g.size(); i10++) {
                MultiPointItem multiPointItem = this.f18715g.get(i10);
                if (multiPointItem != null) {
                    GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(multiPointItem.getPoint());
                    arrayList.add(new C7591b(geoPointLl2mc2.getLongitudeE6(), geoPointLl2mc2.getLatitudeE6()));
                }
            }
            bmGeoElement.m40460a(arrayList);
            this.f18722n.m40488a(bmGeoElement);
        }
        if (this.f18716h != null) {
            this.f18722n.m40490a(new BmBitmapResource(this.f18716h.getBitmap()));
        }
        return this.f18722n;
    }
}
