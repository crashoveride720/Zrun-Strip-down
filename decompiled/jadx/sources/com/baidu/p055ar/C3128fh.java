package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.fh */
/* JADX INFO: loaded from: classes.dex */
public class C3128fh {

    /* JADX INFO: renamed from: ku */
    private float[] f14871ku;

    /* JADX INFO: renamed from: sQ */
    private int f14872sQ;

    /* JADX INFO: renamed from: sR */
    private float f14873sR;

    /* JADX INFO: renamed from: sS */
    private float[] f14874sS;

    /* JADX INFO: renamed from: B */
    public void m13701B(int i10) {
        this.f14872sQ = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m13702a(float f10) {
        this.f14873sR = f10;
    }

    /* JADX INFO: renamed from: dU */
    public int m13704dU() {
        return this.f14872sQ;
    }

    /* JADX INFO: renamed from: dV */
    public float[] m13705dV() {
        return this.f14874sS;
    }

    public float getAngle() {
        return this.f14873sR;
    }

    public float[] getMatrix() {
        return this.f14871ku;
    }

    public void setMatrix(float[] fArr) {
        this.f14871ku = fArr;
    }

    /* JADX INFO: renamed from: a */
    public void m13703a(float[] fArr) {
        this.f14874sS = fArr;
    }
}
