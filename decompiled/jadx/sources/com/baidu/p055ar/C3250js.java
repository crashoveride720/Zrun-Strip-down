package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.js */
/* JADX INFO: loaded from: classes.dex */
public class C3250js {

    /* JADX INFO: renamed from: Br */
    private boolean f15417Br;

    /* JADX INFO: renamed from: Bs */
    private boolean f15418Bs;

    /* JADX INFO: renamed from: Bt */
    private boolean f15419Bt;

    /* JADX INFO: renamed from: ku */
    private float[] f15420ku;
    private long mTimestamp;

    /* JADX INFO: renamed from: sZ */
    private float f15421sZ;

    /* JADX INFO: renamed from: vU */
    private boolean f15422vU;

    /* JADX INFO: renamed from: vW */
    private boolean f15423vW;

    /* JADX INFO: renamed from: vX */
    private long f15424vX;

    /* JADX INFO: renamed from: C */
    public void m14317C(boolean z10) {
        this.f15422vU = z10;
    }

    /* JADX INFO: renamed from: D */
    public void m14318D(boolean z10) {
        this.f15423vW = z10;
    }

    /* JADX INFO: renamed from: T */
    public void m14319T(boolean z10) {
        this.f15417Br = z10;
    }

    /* JADX INFO: renamed from: U */
    public void m14320U(boolean z10) {
        this.f15418Bs = z10;
    }

    /* JADX INFO: renamed from: V */
    public void m14321V(boolean z10) {
        this.f15419Bt = z10;
    }

    /* JADX INFO: renamed from: d */
    public void m14322d(float f10) {
        this.f15421sZ = f10;
    }

    /* JADX INFO: renamed from: f */
    public void m14323f(long j10) {
        this.f15424vX = j10;
    }

    public float getDistance() {
        return this.f15421sZ;
    }

    public float[] getMatrix() {
        return this.f15420ku;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    /* JADX INFO: renamed from: gx */
    public boolean m14324gx() {
        return this.f15418Bs;
    }

    /* JADX INFO: renamed from: gy */
    public boolean m14325gy() {
        return this.f15419Bt;
    }

    public boolean isTracked() {
        return this.f15423vW;
    }

    public void setMatrix(float[] fArr) {
        this.f15420ku = fArr;
    }

    public void setTimestamp(long j10) {
        this.mTimestamp = j10;
    }
}
