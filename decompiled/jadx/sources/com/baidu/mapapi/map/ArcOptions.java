package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class ArcOptions extends OverlayOptions {

    /* JADX INFO: renamed from: d */
    private LatLng f18087d;

    /* JADX INFO: renamed from: e */
    private LatLng f18088e;

    /* JADX INFO: renamed from: f */
    private LatLng f18089f;

    /* JADX INFO: renamed from: g */
    int f18090g;

    /* JADX INFO: renamed from: i */
    Bundle f18092i;

    /* JADX INFO: renamed from: a */
    private int f18084a = -16777216;

    /* JADX INFO: renamed from: b */
    private int f18085b = 5;

    /* JADX INFO: renamed from: c */
    private boolean f18086c = false;

    /* JADX INFO: renamed from: h */
    boolean f18091h = true;

    public ArcOptions color(int i10) {
        this.f18084a = i10;
        return this;
    }

    public ArcOptions extraInfo(Bundle bundle) {
        this.f18092i = bundle;
        return this;
    }

    public int getColor() {
        return this.f18084a;
    }

    public LatLng getEndPoint() {
        return this.f18089f;
    }

    public Bundle getExtraInfo() {
        return this.f18092i;
    }

    public LatLng getMiddlePoint() {
        return this.f18088e;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Arc arc = new Arc();
        arc.f18758d = this.f18091h;
        arc.f18757c = this.f18090g;
        arc.f18759e = this.f18092i;
        arc.f18070g = this.f18084a;
        arc.f18071h = this.f18085b;
        arc.f18072i = this.f18087d;
        arc.f18073j = this.f18088e;
        arc.f18074k = this.f18089f;
        arc.f18075l = this.f18086c;
        return arc;
    }

    public LatLng getStartPoint() {
        return this.f18087d;
    }

    public int getWidth() {
        return this.f18085b;
    }

    public int getZIndex() {
        return this.f18090g;
    }

    public boolean isVisible() {
        return this.f18091h;
    }

    public ArcOptions points(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        if (latLng == null || latLng2 == null || latLng3 == null) {
            C16412h0.m82600a("BDMapSDKException: start and middle and end points can not be null");
            return null;
        }
        if (latLng == latLng2 || latLng == latLng3 || latLng2 == latLng3) {
            C16412h0.m82600a("BDMapSDKException: start and middle and end points can not be same");
            return null;
        }
        this.f18087d = latLng;
        this.f18088e = latLng2;
        this.f18089f = latLng3;
        return this;
    }

    public ArcOptions setClickable(boolean z10) {
        this.f18086c = z10;
        return this;
    }

    public ArcOptions visible(boolean z10) {
        this.f18091h = z10;
        return this;
    }

    public ArcOptions width(int i10) {
        if (i10 > 0) {
            this.f18085b = i10;
        }
        return this;
    }

    public ArcOptions zIndex(int i10) {
        this.f18090g = i10;
        return this;
    }
}
