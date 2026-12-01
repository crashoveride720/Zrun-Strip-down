package com.baidu.mapapi.walknavi.model;

import com.baidu.mapapi.map.BitmapDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public class MultiRouteDisplayOption {

    /* JADX INFO: renamed from: a */
    private BitmapDescriptor f19835a;

    /* JADX INFO: renamed from: b */
    private BitmapDescriptor f19836b;

    /* JADX INFO: renamed from: c */
    private int f19837c = 0;

    /* JADX INFO: renamed from: d */
    private int f19838d = 0;

    /* JADX INFO: renamed from: e */
    private int f19839e = 0;

    /* JADX INFO: renamed from: f */
    private int f19840f = 0;

    public int getFocusColor() {
        return this.f19839e;
    }

    public BitmapDescriptor getFocusRouteBitmapDescriptor() {
        return this.f19835a;
    }

    public int getFocusRouteWidth() {
        return this.f19837c;
    }

    public int getNoFocusColor() {
        return this.f19840f;
    }

    public BitmapDescriptor getNoFocusRouteBitmapDescriptor() {
        return this.f19836b;
    }

    public int getNoFocusRouteWidth() {
        return this.f19838d;
    }

    public void setFocusColor(int i10) {
        this.f19839e = i10;
    }

    public void setFocusRouteBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        this.f19835a = bitmapDescriptor;
    }

    public void setFocusRouteWidth(int i10) {
        this.f19837c = i10;
    }

    public void setNoFocusColor(int i10) {
        this.f19840f = i10;
    }

    public void setNoFocusRouteBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        this.f19836b = bitmapDescriptor;
    }

    public void setNoFocusRouteWidth(int i10) {
        this.f19838d = i10;
    }
}
