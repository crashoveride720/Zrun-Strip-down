package com.baidu.mapapi.walknavi.model;

/* JADX INFO: loaded from: classes2.dex */
public class WalkNaviLocationResult {
    private int curRouteShapeIdx;
    private float gpsDirection;
    private double gpsLatitude;
    private double gpsLongitude;
    private float gpsSpeed;
    private float postDirection;
    private double postLatitude;
    private double postLongitude;
    private float postSpeed;

    public int getCurRouteShapeIdx() {
        return this.curRouteShapeIdx;
    }

    public float getGpsDirection() {
        return this.gpsDirection;
    }

    public double getGpsLatitude() {
        return this.gpsLatitude;
    }

    public double getGpsLongitude() {
        return this.gpsLongitude;
    }

    public float getGpsSpeed() {
        return this.gpsSpeed;
    }

    public float getPostDirection() {
        return this.postDirection;
    }

    public double getPostLatitude() {
        return this.postLatitude;
    }

    public double getPostLongitude() {
        return this.postLongitude;
    }

    public float getPostSpeed() {
        return this.postSpeed;
    }

    public void setCurRouteShapeIdx(int i10) {
        this.curRouteShapeIdx = i10;
    }

    public void setGpsDirection(float f10) {
        this.gpsDirection = f10;
    }

    public void setGpsLatitude(double d10) {
        this.gpsLatitude = d10;
    }

    public void setGpsLongitude(double d10) {
        this.gpsLongitude = d10;
    }

    public void setGpsSpeed(float f10) {
        this.gpsSpeed = f10;
    }

    public void setPostDirection(float f10) {
        this.postDirection = f10;
    }

    public void setPostLatitude(double d10) {
        this.postLatitude = d10;
    }

    public void setPostLongitude(double d10) {
        this.postLongitude = d10;
    }

    public void setPostSpeed(float f10) {
        this.postSpeed = f10;
    }

    public String toString() {
        return "WalkNaviLocationResult{curRouteShapeIdx=" + this.curRouteShapeIdx + ", gpsDirection=" + this.gpsDirection + ", gpsSpeed=" + this.gpsSpeed + ", gpsLongitude=" + this.gpsLongitude + ", gpsLatitude=" + this.gpsLatitude + ", postDirection=" + this.postDirection + ", postSpeed=" + this.postSpeed + ", postLongitude=" + this.postLongitude + ", postLatitude=" + this.postLatitude + '}';
    }
}
