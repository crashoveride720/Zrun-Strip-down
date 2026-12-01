package com.baidu.mapapi.bikenavi.model;

import com.baidu.mapapi.map.BitmapDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public class MultiRouteDisplayOption {
    private BitmapDescriptor mFocusRouteBitmapDescriptor;
    private BitmapDescriptor mNoFocusRouteBitmapDescriptor;
    private int mFocusRouteWidth = 0;
    private int mNoFocusRouteWidth = 0;
    private int mFocusColor = 0;
    private int mNoFocusColor = 0;

    public int getFocusColor() {
        return this.mFocusColor;
    }

    public BitmapDescriptor getFocusRouteBitmapDescriptor() {
        return this.mFocusRouteBitmapDescriptor;
    }

    public int getFocusRouteWidth() {
        return this.mFocusRouteWidth;
    }

    public int getNoFocusColor() {
        return this.mNoFocusColor;
    }

    public BitmapDescriptor getNoFocusRouteBitmapDescriptor() {
        return this.mNoFocusRouteBitmapDescriptor;
    }

    public int getNoFocusRouteWidth() {
        return this.mNoFocusRouteWidth;
    }

    public void setFocusColor(int i10) {
        this.mFocusColor = i10;
    }

    public void setFocusRouteBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        this.mFocusRouteBitmapDescriptor = bitmapDescriptor;
    }

    public void setFocusRouteWidth(int i10) {
        this.mFocusRouteWidth = i10;
    }

    public void setNoFocusColor(int i10) {
        this.mNoFocusColor = i10;
    }

    public void setNoFocusRouteBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        this.mNoFocusRouteBitmapDescriptor = bitmapDescriptor;
    }

    public void setNoFocusRouteWidth(int i10) {
        this.mNoFocusRouteWidth = i10;
    }
}
