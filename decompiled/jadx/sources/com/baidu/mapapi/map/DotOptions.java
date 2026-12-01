package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class DotOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private LatLng f18379a;

    /* JADX INFO: renamed from: d */
    int f18382d;

    /* JADX INFO: renamed from: f */
    Bundle f18384f;

    /* JADX INFO: renamed from: b */
    private int f18380b = -16777216;

    /* JADX INFO: renamed from: c */
    private int f18381c = 5;

    /* JADX INFO: renamed from: e */
    boolean f18383e = true;

    public DotOptions center(LatLng latLng) {
        if (latLng != null) {
            this.f18379a = latLng;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: dot center can not be null");
        return null;
    }

    public DotOptions color(int i10) {
        this.f18380b = i10;
        return this;
    }

    public DotOptions extraInfo(Bundle bundle) {
        this.f18384f = bundle;
        return this;
    }

    public LatLng getCenter() {
        return this.f18379a;
    }

    public int getColor() {
        return this.f18380b;
    }

    public Bundle getExtraInfo() {
        return this.f18384f;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Dot dot = new Dot();
        dot.f18758d = this.f18383e;
        dot.f18757c = this.f18382d;
        dot.f18759e = this.f18384f;
        dot.f18377h = this.f18380b;
        dot.f18376g = this.f18379a;
        dot.f18378i = this.f18381c;
        return dot;
    }

    public int getRadius() {
        return this.f18381c;
    }

    public int getZIndex() {
        return this.f18382d;
    }

    public boolean isVisible() {
        return this.f18383e;
    }

    public DotOptions radius(int i10) {
        if (i10 > 0) {
            this.f18381c = i10;
        }
        return this;
    }

    public DotOptions visible(boolean z10) {
        this.f18383e = z10;
        return this;
    }

    public DotOptions zIndex(int i10) {
        this.f18382d = i10;
        return this;
    }
}
