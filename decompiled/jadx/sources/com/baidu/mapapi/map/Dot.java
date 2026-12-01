package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class Dot extends Overlay {

    /* JADX INFO: renamed from: g */
    LatLng f18376g;

    /* JADX INFO: renamed from: h */
    int f18377h;

    /* JADX INFO: renamed from: i */
    int f18378i;

    public Dot() {
        this.type = EnumC4085d.dot;
    }

    @Override // com.baidu.mapapi.map.Overlay
    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        super.mo16601a(bundle);
        GeoPoint geoPointLl2mc = CoordUtil.ll2mc(this.f18376g);
        bundle.putDouble("location_x", geoPointLl2mc.getLongitudeE6());
        bundle.putDouble("location_y", geoPointLl2mc.getLatitudeE6());
        bundle.putInt("radius", this.f18378i);
        Overlay.m16854d(this.f18377h, bundle);
        return bundle;
    }

    public LatLng getCenter() {
        return this.f18376g;
    }

    public int getColor() {
        return this.f18377h;
    }

    public int getRadius() {
        return this.f18378i;
    }

    public void setCenter(LatLng latLng) {
        if (latLng == null) {
            C16412h0.m82600a("BDMapSDKException: dot center can not be null");
        } else {
            this.f18376g = latLng;
            this.listener.mo16699c(this);
        }
    }

    public void setColor(int i10) {
        this.f18377h = i10;
        this.listener.mo16699c(this);
    }

    public void setRadius(int i10) {
        if (i10 > 0) {
            this.f18378i = i10;
            this.listener.mo16699c(this);
        }
    }
}
