package com.baidu.p055ar;

import com.baidu.p055ar.algo.FrameType;
import com.baidu.p055ar.marker.TrackerStatus;
import com.baidu.p055ar.marker.model.TranslationPrior;

/* JADX INFO: renamed from: com.baidu.ar.ga */
/* JADX INFO: loaded from: classes.dex */
public class C3149ga {
    private int height;
    private byte[] image;
    private float[] pose;

    /* JADX INFO: renamed from: tU */
    private double[] f14978tU;

    /* JADX INFO: renamed from: tV */
    private float[] f14979tV;

    /* JADX INFO: renamed from: tW */
    private float[] f14980tW;

    /* JADX INFO: renamed from: ui */
    private double f14981ui;

    /* JADX INFO: renamed from: uj */
    private float[] f14982uj;

    /* JADX INFO: renamed from: uk */
    private TrackerStatus f14983uk;

    /* JADX INFO: renamed from: ul */
    private int f14984ul = 2;

    /* JADX INFO: renamed from: um */
    private float[] f14985um;

    /* JADX INFO: renamed from: un */
    private FrameType f14986un;

    /* JADX INFO: renamed from: uo */
    private TranslationPrior f14987uo;
    private int width;

    /* JADX INFO: renamed from: E */
    public void m13808E(int i10) {
        this.f14984ul = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m13809a(double d10) {
        this.f14981ui = d10;
    }

    public void clear() {
        if (this.image != null) {
            this.image = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m13813e(float[] fArr) {
        this.f14985um = fArr;
    }

    /* JADX INFO: renamed from: eo */
    public TranslationPrior m13814eo() {
        return this.f14987uo;
    }

    /* JADX INFO: renamed from: ep */
    public float[] m13815ep() {
        return this.f14985um;
    }

    /* JADX INFO: renamed from: eq */
    public double m13816eq() {
        return this.f14981ui;
    }

    /* JADX INFO: renamed from: er */
    public float[] m13817er() {
        return this.f14982uj;
    }

    /* JADX INFO: renamed from: es */
    public TrackerStatus m13818es() {
        return this.f14983uk;
    }

    /* JADX INFO: renamed from: et */
    public int m13819et() {
        return this.f14984ul;
    }

    /* JADX INFO: renamed from: eu */
    public FrameType m13820eu() {
        return this.f14986un;
    }

    /* JADX INFO: renamed from: f */
    public void m13821f(float[] fArr) {
        this.f14982uj = fArr;
    }

    public float[] getDistort() {
        return this.f14980tW;
    }

    public int getHeight() {
        return this.height;
    }

    public byte[] getImage() {
        return this.image;
    }

    public float[] getIntrinsics() {
        return this.f14979tV;
    }

    public double[] getMagnet() {
        return this.f14978tU;
    }

    public float[] getPose() {
        return this.pose;
    }

    public int getWidth() {
        return this.width;
    }

    public void setDistort(float[] fArr) {
        this.f14980tW = fArr;
    }

    public void setHeight(int i10) {
        this.height = i10;
    }

    public void setImage(byte[] bArr) {
        this.image = bArr;
    }

    public void setIntrinsics(float[] fArr) {
        this.f14979tV = fArr;
    }

    public void setMagnet(double[] dArr) {
        this.f14978tU = dArr;
    }

    public void setPose(float[] fArr) {
        this.pose = fArr;
    }

    public void setWidth(int i10) {
        this.width = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m13810a(FrameType frameType) {
        this.f14986un = frameType;
    }

    /* JADX INFO: renamed from: a */
    public void m13811a(TrackerStatus trackerStatus) {
        this.f14983uk = trackerStatus;
    }

    /* JADX INFO: renamed from: a */
    public void m13812a(TranslationPrior translationPrior) {
        this.f14987uo = translationPrior;
    }
}
