package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class GroundOverlayOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private BitmapDescriptor f18417a;

    /* JADX INFO: renamed from: b */
    private LatLng f18418b;

    /* JADX INFO: renamed from: c */
    private int f18419c;

    /* JADX INFO: renamed from: d */
    private int f18420d;

    /* JADX INFO: renamed from: g */
    private LatLngBounds f18423g;

    /* JADX INFO: renamed from: j */
    int f18426j;

    /* JADX INFO: renamed from: l */
    Bundle f18428l;

    /* JADX INFO: renamed from: e */
    private float f18421e = 0.5f;

    /* JADX INFO: renamed from: f */
    private float f18422f = 0.5f;

    /* JADX INFO: renamed from: h */
    private float f18424h = 1.0f;

    /* JADX INFO: renamed from: i */
    private boolean f18425i = false;

    /* JADX INFO: renamed from: k */
    boolean f18427k = true;

    public GroundOverlayOptions anchor(float f10, float f11) {
        if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= 1.0f && f11 >= LlmConfig.TEMPERATURE_MIN && f11 <= 1.0f) {
            this.f18421e = f10;
            this.f18422f = f11;
        }
        return this;
    }

    public GroundOverlayOptions dimensions(int i10) {
        if (i10 <= 0) {
            this.f18419c = 0;
            this.f18420d = 0;
            return this;
        }
        this.f18419c = i10;
        this.f18420d = Integer.MAX_VALUE;
        return this;
    }

    public GroundOverlayOptions extraInfo(Bundle bundle) {
        this.f18428l = bundle;
        return this;
    }

    public float getAnchorX() {
        return this.f18421e;
    }

    public float getAnchorY() {
        return this.f18422f;
    }

    public LatLngBounds getBounds() {
        return this.f18423g;
    }

    public Bundle getExtraInfo() {
        return this.f18428l;
    }

    public int getHeight() {
        int i10 = this.f18420d;
        return i10 == Integer.MAX_VALUE ? (int) ((this.f18419c * this.f18417a.f18297a.getHeight()) / this.f18417a.f18297a.getWidth()) : i10;
    }

    public BitmapDescriptor getImage() {
        return this.f18417a;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        LatLng latLng;
        int i10;
        GroundOverlay groundOverlay = new GroundOverlay();
        groundOverlay.f18758d = this.f18427k;
        groundOverlay.f18757c = this.f18426j;
        groundOverlay.f18759e = this.f18428l;
        BitmapDescriptor bitmapDescriptor = this.f18417a;
        if (bitmapDescriptor == null) {
            C18248r0.m88772a("BDMapSDKException: when you add ground overlay, you must set the image");
            return null;
        }
        groundOverlay.f18407h = bitmapDescriptor;
        LatLngBounds latLngBounds = this.f18423g;
        if (latLngBounds == null && (latLng = this.f18418b) != null) {
            int i11 = this.f18419c;
            if (i11 <= 0 || (i10 = this.f18420d) <= 0) {
                C16412h0.m82600a("BDMapSDKException: when you add ground overlay, the width and height must greater than 0");
                return null;
            }
            groundOverlay.f18408i = latLng;
            groundOverlay.f18411l = this.f18421e;
            groundOverlay.f18412m = this.f18422f;
            groundOverlay.f18409j = i11;
            groundOverlay.f18410k = i10;
            groundOverlay.f18406g = 2;
        } else {
            if (this.f18418b != null || latLngBounds == null) {
                C18248r0.m88772a("BDMapSDKException: when you add ground overlay, you must set one of position or bounds");
                return null;
            }
            groundOverlay.f18413n = latLngBounds;
            groundOverlay.f18406g = 1;
        }
        groundOverlay.f18414o = this.f18424h;
        groundOverlay.f18416q = this.f18425i;
        return groundOverlay;
    }

    public LatLng getPosition() {
        return this.f18418b;
    }

    public float getTransparency() {
        return this.f18424h;
    }

    public int getWidth() {
        return this.f18419c;
    }

    public int getZIndex() {
        return this.f18426j;
    }

    public GroundOverlayOptions image(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            this.f18417a = bitmapDescriptor;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: image can not be null");
        return null;
    }

    public boolean isVisible() {
        return this.f18427k;
    }

    public GroundOverlayOptions position(LatLng latLng) {
        if (latLng != null) {
            this.f18418b = latLng;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: position can not be null");
        return null;
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds latLngBounds) {
        if (latLngBounds != null) {
            this.f18423g = latLngBounds;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: bounds can not be null");
        return null;
    }

    public GroundOverlayOptions setClickable(boolean z10) {
        this.f18425i = z10;
        return this;
    }

    public GroundOverlayOptions transparency(float f10) {
        if (f10 <= 1.0f && f10 >= LlmConfig.TEMPERATURE_MIN) {
            this.f18424h = f10;
        }
        return this;
    }

    public GroundOverlayOptions visible(boolean z10) {
        this.f18427k = z10;
        return this;
    }

    public GroundOverlayOptions zIndex(int i10) {
        this.f18426j = i10;
        return this;
    }

    public GroundOverlayOptions dimensions(int i10, int i11) {
        if (i10 > 0 && i11 > 0) {
            this.f18419c = i10;
            this.f18420d = i11;
            return this;
        }
        this.f18419c = 0;
        this.f18420d = 0;
        return this;
    }
}
