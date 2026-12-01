package com.baidu.p055ar.marker;

/* JADX INFO: loaded from: classes.dex */
public class MarkerFrameInfo {
    private byte[] image;

    /* JADX INFO: renamed from: tS */
    private int f15687tS;

    /* JADX INFO: renamed from: tT */
    private int f15688tT;

    /* JADX INFO: renamed from: tU */
    private double[] f15689tU;

    /* JADX INFO: renamed from: tV */
    private float[] f15690tV;

    /* JADX INFO: renamed from: tW */
    private float[] f15691tW;

    /* JADX INFO: renamed from: tX */
    private int f15692tX;

    /* JADX INFO: renamed from: tY */
    private int f15693tY;

    /* JADX INFO: renamed from: tZ */
    private float[] f15694tZ;

    /* JADX INFO: renamed from: ua */
    private float f15695ua;

    /* JADX INFO: renamed from: ub */
    private float[] f15696ub;

    public float[] getDistort() {
        return this.f15691tW;
    }

    public int getFps() {
        return this.f15693tY;
    }

    public byte[] getImage() {
        return this.image;
    }

    public int getInputHeight() {
        return this.f15688tT;
    }

    public int getInputWidth() {
        return this.f15687tS;
    }

    public float[] getIntrinsics() {
        return this.f15690tV;
    }

    public double[] getMagnet() {
        return this.f15689tU;
    }

    public float[] getOrignalTransform() {
        return this.f15696ub;
    }

    public float[] getPoseMat() {
        return this.f15694tZ;
    }

    public float getScaleY() {
        return this.f15695ua;
    }

    public int getTrackingState() {
        return this.f15692tX;
    }

    public void setDistort(float[] fArr) {
        this.f15691tW = fArr;
    }

    public void setFps(int i10) {
        this.f15693tY = i10;
    }

    public void setImage(byte[] bArr) {
        this.image = bArr;
    }

    public void setInputHeight(int i10) {
        this.f15688tT = i10;
    }

    public void setInputWidth(int i10) {
        this.f15687tS = i10;
    }

    public void setIntrinsics(float[] fArr) {
        this.f15690tV = fArr;
    }

    public void setMagnet(double[] dArr) {
        this.f15689tU = dArr;
    }

    public void setOrignalTransform(float[] fArr) {
        this.f15696ub = fArr;
    }

    public void setPoseMat(float[] fArr) {
        this.f15694tZ = fArr;
    }

    public void setScaleY(float f10) {
        this.f15695ua = f10;
    }

    public void setTrackingState(int i10) {
        this.f15692tX = i10;
    }
}
