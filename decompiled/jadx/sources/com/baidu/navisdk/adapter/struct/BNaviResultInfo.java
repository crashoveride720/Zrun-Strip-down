package com.baidu.navisdk.adapter.struct;

/* JADX INFO: loaded from: classes2.dex */
public class BNaviResultInfo {
    private float averageSpeed;
    private float maxSpeed;
    private int speedNum;
    private float totalDistance;
    private long totalTime;

    public float getAverageSpeed() {
        return this.averageSpeed;
    }

    public float getMaxSpeed() {
        return this.maxSpeed;
    }

    public int getSpeedNum() {
        return this.speedNum;
    }

    public float getTotalDistance() {
        return this.totalDistance;
    }

    public long getTotalTime() {
        return this.totalTime;
    }

    public void setAverageSpeed(float f10) {
        this.averageSpeed = f10;
    }

    public void setMaxSpeed(float f10) {
        this.maxSpeed = f10;
    }

    public void setSpeedNum(int i10) {
        this.speedNum = i10;
    }

    public void setTotalDistance(float f10) {
        this.totalDistance = f10;
    }

    public void setTotalTime(long j10) {
        this.totalTime = j10;
    }

    public String toString() {
        return "BNaviResultInfo{totalTime=" + this.totalTime + ", totalDistance=" + this.totalDistance + ", averageSpeed=" + this.averageSpeed + ", maxSpeed=" + this.maxSpeed + ", speedNum=" + this.speedNum + '}';
    }
}
