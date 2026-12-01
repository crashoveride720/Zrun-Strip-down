package com.jieli.jl_rcsp.model;

/* JADX INFO: loaded from: classes4.dex */
public class RealTimeSportsData {
    private int calorie;
    private float distance;
    private int duration;
    private int exerciseStatus;
    private int heartRate;
    private float pace;
    private float speed;
    private int step;
    private int stepFreq;
    private int stride;
    private byte version;

    public int getCalorie() {
        return this.calorie;
    }

    public float getDistance() {
        return this.distance;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getExerciseStatus() {
        return this.exerciseStatus;
    }

    public int getHeartRate() {
        return this.heartRate;
    }

    public float getPace() {
        return this.pace;
    }

    public float getSpeed() {
        return this.speed;
    }

    public int getStep() {
        return this.step;
    }

    public int getStepFreq() {
        return this.stepFreq;
    }

    public int getStride() {
        return this.stride;
    }

    public byte getVersion() {
        return this.version;
    }

    public RealTimeSportsData setCalorie(int i10) {
        this.calorie = i10;
        return this;
    }

    public RealTimeSportsData setDistance(float f10) {
        this.distance = f10;
        return this;
    }

    public RealTimeSportsData setDuration(int i10) {
        this.duration = i10;
        return this;
    }

    public RealTimeSportsData setExerciseStatus(int i10) {
        this.exerciseStatus = i10;
        return this;
    }

    public RealTimeSportsData setHeartRate(int i10) {
        this.heartRate = i10;
        return this;
    }

    public RealTimeSportsData setPace(float f10) {
        this.pace = f10;
        return this;
    }

    public RealTimeSportsData setSpeed(float f10) {
        this.speed = f10;
        return this;
    }

    public RealTimeSportsData setStep(int i10) {
        this.step = i10;
        return this;
    }

    public RealTimeSportsData setStepFreq(int i10) {
        this.stepFreq = i10;
        return this;
    }

    public RealTimeSportsData setStride(int i10) {
        this.stride = i10;
        return this;
    }

    public RealTimeSportsData setVersion(byte b10) {
        this.version = b10;
        return this;
    }

    public String toString() {
        return "RealTimeSportsData{version=" + ((int) this.version) + ", step=" + this.step + ", distance=" + this.distance + ", duration=" + this.duration + ", speed=" + this.speed + ", pace=" + this.pace + ", calorie=" + this.calorie + ", stepFreq=" + this.stepFreq + ", stride=" + this.stride + ", exerciseStatus=" + this.exerciseStatus + ", heartRate=" + this.heartRate + '}';
    }
}
