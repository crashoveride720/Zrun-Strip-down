package com.baidu.mapapi.map.entity;

/* JADX INFO: loaded from: classes2.dex */
public class BackgroundNaviLocEntity {

    /* JADX INFO: renamed from: b */
    private float f19199b;

    /* JADX INFO: renamed from: c */
    private float f19200c;

    /* JADX INFO: renamed from: f */
    private float f19203f;

    /* JADX INFO: renamed from: g */
    private float f19204g;

    /* JADX INFO: renamed from: a */
    private int f19198a = -1;

    /* JADX INFO: renamed from: d */
    private double f19201d = -1.0d;

    /* JADX INFO: renamed from: e */
    private double f19202e = -1.0d;

    /* JADX INFO: renamed from: h */
    private double f19205h = -1.0d;

    /* JADX INFO: renamed from: i */
    private double f19206i = -1.0d;

    public int getCurRouteShapeIdx() {
        return this.f19198a;
    }

    public float getGpsDirection() {
        return this.f19199b;
    }

    public double getGpsLatitude() {
        return this.f19202e;
    }

    public double getGpsLongitude() {
        return this.f19201d;
    }

    public float getGpsSpeed() {
        return this.f19200c;
    }

    public float getPostDirection() {
        return this.f19203f;
    }

    public double getPostLatitude() {
        return this.f19206i;
    }

    public double getPostLongitude() {
        return this.f19205h;
    }

    public float getPostSpeed() {
        return this.f19204g;
    }

    public boolean isValid() {
        return (this.f19202e == -1.0d || this.f19201d == -1.0d || this.f19206i == -1.0d || this.f19205h == -1.0d) ? false : true;
    }

    public void setCurRouteShapeIdx(int i10) {
        this.f19198a = i10;
    }

    public void setGpsDirection(float f10) {
        this.f19199b = f10;
    }

    public void setGpsLatitude(double d10) {
        this.f19202e = d10;
    }

    public void setGpsLongitude(double d10) {
        this.f19201d = d10;
    }

    public void setGpsSpeed(float f10) {
        this.f19200c = f10;
    }

    public void setPostDirection(float f10) {
        this.f19203f = f10;
    }

    public void setPostLatitude(double d10) {
        this.f19206i = d10;
    }

    public void setPostLongitude(double d10) {
        this.f19205h = d10;
    }

    public void setPostSpeed(float f10) {
        this.f19204g = f10;
    }
}
