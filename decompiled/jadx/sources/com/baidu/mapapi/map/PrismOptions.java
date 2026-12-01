package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import java.util.List;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class PrismOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private float f18904a;

    /* JADX INFO: renamed from: b */
    private List<LatLng> f18905b;

    /* JADX INFO: renamed from: e */
    private BitmapDescriptor f18908e;

    /* JADX INFO: renamed from: g */
    int f18910g;

    /* JADX INFO: renamed from: h */
    int f18911h;

    /* JADX INFO: renamed from: c */
    private int f18906c = -16777216;

    /* JADX INFO: renamed from: d */
    private int f18907d = -16777216;

    /* JADX INFO: renamed from: f */
    boolean f18909f = true;

    public PrismOptions customSideImage(BitmapDescriptor bitmapDescriptor) {
        this.f18908e = bitmapDescriptor;
        return this;
    }

    public BitmapDescriptor getCustomSideImage() {
        return this.f18908e;
    }

    public float getHeight() {
        return this.f18904a;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Prism prism = new Prism();
        prism.f18758d = this.f18909f;
        prism.f18757c = this.f18910g;
        prism.f18901n = this.f18908e;
        prism.f18894g = this.f18904a;
        List<LatLng> list = this.f18905b;
        if (list == null || list.size() <= 3) {
            C18248r0.m88772a("BDMapSDKException: when you add prism, you must at least supply 4 points");
            return null;
        }
        prism.f18897j = this.f18905b;
        prism.f18900m = this.f18907d;
        prism.f18899l = this.f18906c;
        return prism;
    }

    public List<LatLng> getPoints() {
        return this.f18905b;
    }

    public int getShowLevel() {
        return this.f18911h;
    }

    public int getSideFaceColor() {
        return this.f18907d;
    }

    public int getTopFaceColor() {
        return this.f18906c;
    }

    public int getZIndex() {
        return this.f18910g;
    }

    public boolean isVisible() {
        return this.f18909f;
    }

    public PrismOptions setHeight(float f10) {
        this.f18904a = f10;
        return this;
    }

    public PrismOptions setPoints(List<LatLng> list) {
        this.f18905b = list;
        return this;
    }

    public PrismOptions setShowLevel(int i10) {
        this.f18911h = i10;
        return this;
    }

    public PrismOptions setSideFaceColor(int i10) {
        this.f18907d = i10;
        return this;
    }

    public PrismOptions setTopFaceColor(int i10) {
        this.f18906c = i10;
        return this;
    }

    public PrismOptions visible(boolean z10) {
        this.f18909f = z10;
        return this;
    }

    public PrismOptions zIndex(int i10) {
        this.f18910g = i10;
        return this;
    }
}
