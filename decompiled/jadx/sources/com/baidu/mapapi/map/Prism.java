package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGeoElement;
import com.baidu.platform.comapi.bmsdk.BmPrism;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmSurfaceStyle;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class Prism extends Overlay {

    /* JADX INFO: renamed from: g */
    float f18894g;

    /* JADX INFO: renamed from: h */
    String f18895h;

    /* JADX INFO: renamed from: i */
    int f18896i;

    /* JADX INFO: renamed from: j */
    List<LatLng> f18897j;

    /* JADX INFO: renamed from: k */
    BmGeoElement f18898k;

    /* JADX INFO: renamed from: l */
    int f18899l = -16777216;

    /* JADX INFO: renamed from: m */
    int f18900m = -16711936;

    /* JADX INFO: renamed from: n */
    BitmapDescriptor f18901n;

    /* JADX INFO: renamed from: o */
    BmPrism f18902o;

    public enum AnimateType {
        AnimateSlow,
        AnimateNormal,
        AnimateFast
    }

    public Prism() {
        this.type = EnumC4085d.prism;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        Overlay.m16857f(this.f18899l, bundle);
        Overlay.m16856e(this.f18900m, bundle);
        BitmapDescriptor bitmapDescriptor = this.f18901n;
        if (bitmapDescriptor != null) {
            bundle.putBundle("image_info", bitmapDescriptor.m16739a());
        }
        List<LatLng> list = this.f18897j;
        if (list != null) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(0));
            bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
            bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
            Overlay.m16853c(this.f18897j, bundle);
            bundle.putDouble("m_height", this.f18894g);
        }
        return bundle;
    }

    public BitmapDescriptor getCustomSideImage() {
        return this.f18901n;
    }

    public float getHeight() {
        return this.f18894g;
    }

    public List<LatLng> getPoints() {
        return this.f18897j;
    }

    public int getSideFaceColor() {
        return this.f18900m;
    }

    public int getTopFaceColor() {
        return this.f18899l;
    }

    public void setCustomSideImage(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            return;
        }
        this.f18901n = bitmapDescriptor;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18902o == null || this.f18760f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        bmSurfaceStyle.m40556a(this.f18900m);
        bmSurfaceStyle.m40557a(new BmBitmapResource(this.f18901n.getBitmap()));
        this.f18902o.m40519c(bmSurfaceStyle);
        this.f18760f.m40484b();
    }

    public void setHeight(float f10) {
        this.f18894g = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmPrism bmPrism = this.f18902o;
        if (bmPrism == null || this.f18760f == null) {
            return;
        }
        bmPrism.m40521c(this.f18894g);
        this.f18760f.m40484b();
    }

    public void setPoints(List<LatLng> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: points list can not be null");
            return;
        }
        if (list.size() <= 3) {
            C16412h0.m82600a("BDMapSDKException: points count can not less than four");
            return;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: points list can not contains null");
            return;
        }
        int i10 = 0;
        while (i10 < list.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < list.size(); i12++) {
                if (list.get(i10) == list.get(i12)) {
                    C16412h0.m82600a("BDMapSDKException: points list can not has same points");
                    return;
                }
            }
            i10 = i11;
        }
        this.f18897j = list;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmPrism bmPrism = this.f18902o;
        if (bmPrism == null || this.f18760f == null) {
            return;
        }
        bmPrism.m40520c();
        ArrayList arrayList = new ArrayList();
        for (int i13 = 0; i13 < this.f18897j.size(); i13++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18897j.get(i13));
            arrayList.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
        }
        this.f18898k.m40460a(arrayList);
        this.f18902o.m40515a(this.f18898k);
        this.f18760f.m40484b();
    }

    public void setSideFaceColor(int i10) {
        this.f18900m = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18902o == null || this.f18760f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        bmSurfaceStyle.m40556a(this.f18900m);
        this.f18902o.m40519c(bmSurfaceStyle);
        this.f18760f.m40484b();
    }

    public void setTopFaceColor(int i10) {
        this.f18899l = i10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18902o == null || this.f18760f == null) {
            return;
        }
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        bmSurfaceStyle.m40556a(this.f18899l);
        this.f18902o.m40523d(bmSurfaceStyle);
        this.f18760f.m40484b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        if (this.f18902o == null) {
            BmPrism bmPrism = new BmPrism();
            this.f18902o = bmPrism;
            bmPrism.m40513a(this);
            setDrawItem(this.f18902o);
        }
        super.toDrawItem();
        BmSurfaceStyle bmSurfaceStyle = new BmSurfaceStyle();
        BmSurfaceStyle bmSurfaceStyle2 = new BmSurfaceStyle();
        bmSurfaceStyle.m40556a(this.f18899l);
        bmSurfaceStyle2.m40556a(this.f18900m);
        if (this.f18901n != null) {
            bmSurfaceStyle2.m40557a(new BmBitmapResource(this.f18901n.getBitmap()));
        }
        this.f18898k = new BmGeoElement();
        String str = this.f18895h;
        if (str != null && str.length() > 0) {
            this.f18898k.m40455a(this.f18895h);
            this.f18898k.m40454a(this.f18896i);
        } else if (this.f18897j != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < this.f18897j.size(); i10++) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18897j.get(i10));
                arrayList.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            }
            this.f18898k.m40460a(arrayList);
            this.f18902o.m40515a(this.f18898k);
        }
        float f10 = this.f18894g;
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            this.f18902o.m40521c(f10);
        }
        this.f18902o.m40523d(bmSurfaceStyle);
        this.f18902o.m40519c(bmSurfaceStyle2);
        return this.f18902o;
    }
}
