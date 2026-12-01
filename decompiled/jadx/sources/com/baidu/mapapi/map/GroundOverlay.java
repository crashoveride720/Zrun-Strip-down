package com.baidu.mapapi.map;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmGround;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class GroundOverlay extends Overlay {

    /* JADX INFO: renamed from: g */
    int f18406g;

    /* JADX INFO: renamed from: h */
    BitmapDescriptor f18407h;

    /* JADX INFO: renamed from: i */
    LatLng f18408i;

    /* JADX INFO: renamed from: j */
    double f18409j;

    /* JADX INFO: renamed from: k */
    double f18410k;

    /* JADX INFO: renamed from: l */
    float f18411l;

    /* JADX INFO: renamed from: m */
    float f18412m;

    /* JADX INFO: renamed from: n */
    LatLngBounds f18413n;

    /* JADX INFO: renamed from: o */
    float f18414o;

    /* JADX INFO: renamed from: p */
    private BmGround f18415p;

    /* JADX INFO: renamed from: q */
    boolean f18416q = false;

    public GroundOverlay() {
        this.type = EnumC4085d.ground;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        bundle.putBundle("image_info", this.f18407h.m16739a());
        if (this.f18406g == 1) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18413n.southwest);
            double longitudeE6 = geoPointLl2mc.getLongitudeE6();
            double latitudeE6 = geoPointLl2mc.getLatitudeE6();
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f18413n.northeast);
            double longitudeE7 = geoPointLl2mc2.getLongitudeE6();
            double latitudeE7 = geoPointLl2mc2.getLatitudeE6();
            double d10 = longitudeE7 - longitudeE6;
            this.f18409j = d10;
            double d11 = latitudeE7 - latitudeE6;
            this.f18410k = d11;
            this.f18408i = CoordUtil.mc2ll(new GeoPoint(latitudeE6 + (d11 / 2.0d), longitudeE6 + (d10 / 2.0d)));
            this.f18411l = 0.5f;
            this.f18412m = 0.5f;
        }
        double d12 = this.f18409j;
        if (d12 <= 0.0d || this.f18410k <= 0.0d) {
            C18248r0.m88772a("BDMapSDKException: when you add ground overlay, the width and height must greater than 0");
            return null;
        }
        bundle.putDouble("x_distance", d12);
        if (this.f18410k == 2.147483647E9d) {
            this.f18410k = (int) ((this.f18409j * ((double) this.f18407h.f18297a.getHeight())) / ((double) this.f18407h.f18297a.getWidth()));
        }
        bundle.putDouble("y_distance", this.f18410k);
        GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(this.f18408i);
        bundle.putDouble("location_x", geoPointLl2mc3.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc3.getLatitudeE6());
        bundle.putFloat("anchor_x", this.f18411l);
        bundle.putFloat("anchor_y", this.f18412m);
        bundle.putFloat("transparency", this.f18414o);
        bundle.putInt("isClickable", this.f18416q ? 1 : 0);
        return bundle;
    }

    public float getAnchorX() {
        return this.f18411l;
    }

    public float getAnchorY() {
        return this.f18412m;
    }

    public LatLngBounds getBounds() {
        return this.f18413n;
    }

    public double getHeight() {
        return this.f18410k;
    }

    public BitmapDescriptor getImage() {
        return this.f18407h;
    }

    public LatLng getPosition() {
        return this.f18408i;
    }

    public float getTransparency() {
        return this.f18414o;
    }

    public double getWidth() {
        return this.f18409j;
    }

    public boolean isClickable() {
        return this.f18416q;
    }

    public void setAnchor(float f10, float f11) {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f10 > 1.0f || f11 < LlmConfig.TEMPERATURE_MIN || f11 > 1.0f) {
            return;
        }
        this.f18411l = f10;
        this.f18412m = f11;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmGround bmGround = this.f18415p;
        if (bmGround == null || this.f18760f == null) {
            return;
        }
        bmGround.m40467b(this.f18411l);
        this.f18415p.m40469c(this.f18412m);
        this.f18760f.m40484b();
    }

    public void setClickable(boolean z10) {
        this.f18416q = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmGround bmGround = this.f18415p;
        if (bmGround == null || this.f18760f == null) {
            return;
        }
        bmGround.m40447a(this.f18416q);
        this.f18760f.m40484b();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    public void setDimensions(int i10) {
        Bitmap bitmap;
        int height;
        BmGround bmGround;
        if (i10 > 0) {
            double d10 = i10;
            this.f18409j = d10;
            this.f18410k = 2.147483647E9d;
            BitmapDescriptor bitmapDescriptor = this.f18407h;
            if (bitmapDescriptor != null && (bitmap = bitmapDescriptor.f18297a) != null) {
                height = (int) ((d10 * ((double) bitmap.getHeight())) / ((double) this.f18407h.f18297a.getWidth()));
            }
            if (OverlayUtil.isOverlayUpgrade()) {
                this.listener.mo16699c(this);
                return;
            }
            bmGround = this.f18415p;
            if (bmGround != null || this.f18760f == null) {
            }
            bmGround.m40463a(height);
            this.f18415p.m40466b(this.f18409j);
            this.f18760f.m40484b();
            return;
        }
        this.f18409j = 0.0d;
        this.f18410k = 0.0d;
        height = 0;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        bmGround = this.f18415p;
        if (bmGround != null) {
        }
    }

    public void setImage(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            C16412h0.m82600a("BDMapSDKException: image can not be null");
            return;
        }
        this.f18407h = bitmapDescriptor;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18415p == null || this.f18760f == null) {
            return;
        }
        Bitmap bitmap = this.f18407h.f18297a;
        this.f18415p.m40463a(bitmap != null ? (int) ((this.f18409j * ((double) bitmap.getHeight())) / ((double) this.f18407h.f18297a.getWidth())) : 0);
        this.f18415p.m40465a(new BmBitmapResource(this.f18407h.getBitmap()));
        this.f18760f.m40484b();
    }

    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: position can not be null");
            return;
        }
        this.f18406g = 2;
        this.f18408i = latLng;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            if (this.f18415p == null || this.f18760f == null) {
                return;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18408i);
            this.f18415p.m40464a(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            this.f18760f.m40484b();
        }
    }

    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds == null) {
            C16412h0.m82600a("BDMapSDKException: bounds can not be null");
            return;
        }
        this.f18406g = 1;
        this.f18413n = latLngBounds;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        if (this.f18415p == null || this.f18760f == null) {
            return;
        }
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18413n.southwest);
        double longitudeE6 = geoPointLl2mc.getLongitudeE6();
        double latitudeE6 = geoPointLl2mc.getLatitudeE6();
        GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f18413n.northeast);
        double longitudeE7 = geoPointLl2mc2.getLongitudeE6();
        double latitudeE7 = geoPointLl2mc2.getLatitudeE6();
        double d10 = longitudeE7 - longitudeE6;
        this.f18409j = d10;
        double d11 = latitudeE7 - latitudeE6;
        this.f18410k = d11;
        GeoPoint geoPoint = new GeoPoint(latitudeE6 + (d11 / 2.0d), longitudeE6 + (d10 / 2.0d));
        this.f18408i = CoordUtil.mc2ll(geoPoint);
        this.f18411l = 0.5f;
        this.f18412m = 0.5f;
        this.f18415p.m40464a(new C7591b(geoPoint.getLongitudeE6(), geoPoint.getLatitudeE6()));
        this.f18415p.m40466b(this.f18409j);
        this.f18415p.m40463a(this.f18410k);
        this.f18415p.m40467b(this.f18411l);
        this.f18415p.m40469c(this.f18412m);
    }

    public void setTransparency(float f10) {
        if (f10 > 1.0f || f10 < LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        this.f18414o = f10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
            return;
        }
        BmGround bmGround = this.f18415p;
        if (bmGround == null || this.f18760f == null) {
            return;
        }
        bmGround.m40443a(this.f18414o);
        this.f18760f.m40484b();
    }

    @Override // com.baidu.mapapi.map.Overlay
    public BmDrawItem toDrawItem() {
        Bitmap bitmap;
        BmGround bmGround = new BmGround();
        this.f18415p = bmGround;
        bmGround.m40462a(this);
        setDrawItem(this.f18415p);
        super.toDrawItem();
        if (this.f18407h == null) {
            return this.f18415p;
        }
        if (this.f18406g == 1) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18413n.southwest);
            double longitudeE6 = geoPointLl2mc.getLongitudeE6();
            double latitudeE6 = geoPointLl2mc.getLatitudeE6();
            GeoPoint geoPointLl2mc2 = CoordUtil.ll2mc(this.f18413n.northeast);
            double longitudeE7 = geoPointLl2mc2.getLongitudeE6();
            double latitudeE7 = geoPointLl2mc2.getLatitudeE6();
            double d10 = longitudeE7 - longitudeE6;
            this.f18409j = d10;
            double d11 = latitudeE7 - latitudeE6;
            this.f18410k = d11;
            this.f18408i = CoordUtil.mc2ll(new GeoPoint(latitudeE6 + (d11 / 2.0d), longitudeE6 + (d10 / 2.0d)));
            this.f18411l = 0.5f;
            this.f18412m = 0.5f;
        }
        if (this.f18410k == 2.147483647E9d && (bitmap = this.f18407h.f18297a) != null) {
            this.f18410k = (int) ((this.f18409j * ((double) bitmap.getHeight())) / ((double) this.f18407h.f18297a.getWidth()));
        }
        LatLng latLng = this.f18408i;
        if (latLng != null) {
            GeoPoint geoPointLl2mc3 = CoordUtil.ll2mc(latLng);
            this.f18415p.m40464a(new C7591b(geoPointLl2mc3.getLongitudeE6(), geoPointLl2mc3.getLatitudeE6()));
        }
        this.f18415p.m40466b(this.f18409j);
        this.f18415p.m40463a(this.f18410k);
        this.f18415p.m40467b(this.f18411l);
        this.f18415p.m40469c(this.f18412m);
        this.f18415p.m40447a(this.f18416q);
        this.f18415p.m40443a(this.f18414o);
        this.f18415p.m40465a(new BmBitmapResource(this.f18407h.getBitmap()));
        return this.f18415p;
    }

    public void setDimensions(int i10, int i11) {
        if (i10 > 0 && i11 > 0) {
            this.f18409j = i10;
            this.f18410k = i11;
        } else {
            this.f18409j = 0.0d;
            this.f18410k = 0.0d;
        }
        if (OverlayUtil.isOverlayUpgrade()) {
            BmGround bmGround = this.f18415p;
            if (bmGround == null || this.f18760f == null) {
                return;
            }
            bmGround.m40463a(this.f18410k);
            this.f18415p.m40466b(this.f18409j);
            this.f18760f.m40484b();
            return;
        }
        this.listener.mo16699c(this);
    }
}
