package com.qix.library.bean;

/* JADX INFO: loaded from: classes3.dex */
public class SportReturn {
    private int averageEveryKMTime;
    private int averageHeartRate;
    private int averagePace;
    private int averageSpeed;
    private int averageStride;
    private int calories;
    private int distance;
    private int duration;
    private long endTimestamp;
    private int maximumHeartRate;
    private int mode;
    private long startTimestamp;
    private int step;
    private int time;

    public int getAverageEveryKMTime() {
        return this.averageEveryKMTime;
    }

    public int getAverageHeartRate() {
        return this.averageHeartRate;
    }

    public int getAveragePace() {
        return this.averagePace;
    }

    public int getAverageSpeed() {
        return this.averageSpeed;
    }

    public int getAverageStride() {
        return this.averageStride;
    }

    public int getCalories() {
        return this.calories;
    }

    public int getDistance() {
        return this.distance;
    }

    public int getDuration() {
        return this.duration;
    }

    public long getEndTimestamp() {
        return this.endTimestamp;
    }

    public int getMaximumHeartRate() {
        return this.maximumHeartRate;
    }

    public int getMode() {
        return this.mode;
    }

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public int getStep() {
        return this.step;
    }

    public int getTime() {
        return this.time;
    }

    public void setAverageEveryKMTime(int i10) {
        this.averageEveryKMTime = i10;
    }

    public void setAverageHeartRate(int i10) {
        this.averageHeartRate = i10;
    }

    public void setAveragePace(int i10) {
        this.averagePace = i10;
    }

    public void setAverageSpeed(int i10) {
        this.averageSpeed = i10;
    }

    public void setAverageStride(int i10) {
        this.averageStride = i10;
    }

    public void setCalories(int i10) {
        this.calories = i10;
    }

    public void setDistance(int i10) {
        this.distance = i10;
    }

    public void setDuration(int i10) {
        this.duration = i10;
    }

    public void setEndTimestamp(long j10) {
        this.endTimestamp = j10;
    }

    public void setMaximumHeartRate(int i10) {
        this.maximumHeartRate = i10;
    }

    public void setMode(int i10) {
        this.mode = i10;
    }

    public void setStartTimestamp(long j10) {
        this.startTimestamp = j10;
    }

    public void setStep(int i10) {
        this.step = i10;
    }

    public void setTime(int i10) {
        this.time = i10;
    }

    public String toString() {
        return "SportReturn{startTimestamp=" + this.startTimestamp + ", endTimestamp=" + this.endTimestamp + ", mode=" + this.mode + ", duration=" + this.duration + ", step=" + this.step + ", distance=" + this.distance + ", calories=" + this.calories + ", time=" + this.time + ", averageSpeed=" + this.averageSpeed + ", averageEveryKMTime=" + this.averageEveryKMTime + ", averagePace=" + this.averagePace + ", averageStride=" + this.averageStride + ", averageHeartRate=" + this.averageHeartRate + ", maximumHeartRate=" + this.maximumHeartRate + '}';
    }
}
