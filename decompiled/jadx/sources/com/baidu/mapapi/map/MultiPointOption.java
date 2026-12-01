package com.baidu.mapapi.map;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public final class MultiPointOption extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private List<MultiPointItem> f18725a;

    /* JADX INFO: renamed from: b */
    private BitmapDescriptor f18726b;

    /* JADX INFO: renamed from: c */
    private int f18727c;

    /* JADX INFO: renamed from: d */
    private int f18728d;

    /* JADX INFO: renamed from: e */
    private float f18729e = 0.5f;

    /* JADX INFO: renamed from: f */
    private float f18730f = 0.5f;

    /* JADX INFO: renamed from: g */
    private boolean f18731g = true;

    /* JADX INFO: renamed from: h */
    private boolean f18732h = true;

    public float getAnchorX() {
        return this.f18729e;
    }

    public float getAnchorY() {
        return this.f18730f;
    }

    public BitmapDescriptor getIcon() {
        return this.f18726b;
    }

    public List<MultiPointItem> getMultiPointItems() {
        return this.f18725a;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        MultiPoint multiPoint = new MultiPoint();
        multiPoint.f18716h = this.f18726b;
        List<MultiPointItem> list = this.f18725a;
        if (list == null) {
            C18248r0.m88772a("BDMapSDKException: when you add mMultiPointItems, you must set the mMultiPointItems");
            return null;
        }
        multiPoint.f18715g = list;
        multiPoint.f18718j = this.f18728d;
        multiPoint.f18717i = this.f18727c;
        multiPoint.f18719k = this.f18729e;
        multiPoint.f18720l = this.f18730f;
        multiPoint.f18758d = this.f18731g;
        multiPoint.f18721m = this.f18732h;
        return multiPoint;
    }

    public int getPointSizeHeight() {
        return this.f18728d;
    }

    public int getPointSizeWidth() {
        return this.f18727c;
    }

    public boolean isVisible() {
        return this.f18731g;
    }

    public MultiPointOption setAnchor(float f10, float f11) {
        if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= 1.0f && f11 >= LlmConfig.TEMPERATURE_MIN && f11 <= 1.0f) {
            this.f18729e = f10;
            this.f18730f = f11;
        }
        return this;
    }

    public MultiPointOption setClickable(boolean z10) {
        this.f18732h = z10;
        return this;
    }

    public MultiPointOption setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            C16412h0.m82600a("BDMapSDKException: MultiPoint icon can not be null");
            return null;
        }
        if (this.f18727c == 0) {
            this.f18727c = bitmapDescriptor.getBitmap().getWidth();
        }
        if (this.f18728d == 0) {
            this.f18728d = bitmapDescriptor.getBitmap().getHeight();
        }
        this.f18726b = bitmapDescriptor;
        return this;
    }

    public MultiPointOption setMultiPointItems(List<MultiPointItem> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: multiPointItems list can not be null");
            return null;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: multiPointItems list can not contains null");
            return null;
        }
        this.f18725a = list;
        return this;
    }

    public MultiPointOption setPointSize(int i10, int i11) {
        if (this.f18727c <= 0 || this.f18728d <= 0) {
            C16412h0.m82600a("BDMapSDKException: MultiPoint setPointSize can not be 0 Or can't less than 0");
            return null;
        }
        this.f18727c = i10;
        this.f18728d = i11;
        return this;
    }

    public MultiPointOption visible(boolean z10) {
        this.f18731g = z10;
        return this;
    }
}
