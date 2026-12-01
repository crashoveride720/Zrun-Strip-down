package com.baidu.mapapi.map;

import android.graphics.Point;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C4083b;

/* JADX INFO: loaded from: classes2.dex */
public final class UiSettings {

    /* JADX INFO: renamed from: a */
    private C4083b f19114a;

    public UiSettings(C4083b c4083b) {
        this.f19114a = c4083b;
    }

    public boolean isCompassEnabled() {
        return this.f19114a.m17679k();
    }

    public boolean isOverlookingGesturesEnabled() {
        return this.f19114a.m17596N();
    }

    public boolean isRotateGesturesEnabled() {
        return this.f19114a.m17597O();
    }

    public boolean isScrollGesturesEnabled() {
        return this.f19114a.m17599Q();
    }

    public boolean isZoomGesturesEnabled() {
        return this.f19114a.m17601S();
    }

    public void setAllGesturesEnabled(boolean z10) {
        setRotateGesturesEnabled(z10);
        setScrollGesturesEnabled(z10);
        setOverlookingGesturesEnabled(z10);
        setZoomGesturesEnabled(z10);
        setDoubleClickZoomEnabled(z10);
        setTwoTouchClickZoomEnabled(z10);
        setDoubleClickMoveZoomEnable(z10);
    }

    public void setCompassEnabled(boolean z10) {
        this.f19114a.m17665f(z10);
    }

    public void setDoubleClickGesturesCenter(boolean z10) {
        this.f19114a.m17673i(z10);
    }

    public void setDoubleClickMoveZoomEnable(boolean z10) {
        this.f19114a.m17675j(z10);
    }

    public void setDoubleClickZoomEnabled(boolean z10) {
        this.f19114a.m17678k(z10);
    }

    public void setEnlargeCenterWithDoubleClickEnable(boolean z10) {
        this.f19114a.m17682l(z10);
    }

    public void setFlingEnable(boolean z10) {
        this.f19114a.m17683m(z10);
    }

    public void setInertialAnimation(boolean z10) {
        this.f19114a.m17690p(z10);
    }

    public void setLatLngGesturesCenter(LatLng latLng) {
        this.f19114a.m17624a(latLng);
    }

    public void setOverlookingGesturesEnabled(boolean z10) {
        this.f19114a.m17700u(z10);
    }

    public void setPointGesturesCenter(Point point) {
        this.f19114a.m17646b(point);
    }

    public void setRotateGesturesEnabled(boolean z10) {
        this.f19114a.m17701v(z10);
    }

    public void setScrollGesturesEnabled(boolean z10) {
        this.f19114a.m17708y(z10);
    }

    public void setTwoTouchClickZoomEnabled(boolean z10) {
        this.f19114a.m17576A(z10);
    }

    public void setZoomGesturesEnabled(boolean z10) {
        this.f19114a.m17577B(z10);
    }
}
